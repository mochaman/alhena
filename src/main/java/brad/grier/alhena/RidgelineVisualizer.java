package brad.grier.alhena;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import java.util.Arrays;

import javax.swing.Timer;
import javax.swing.UIManager;

// mostly written by claude
public class RidgelineVisualizer extends Visualizer {

    static final int N = 2048, RING = 8192, BANDS = 64, ROWS = 48, POINTS = 64;

    private final int channels;
    private final float[] ring = new float[RING], win = new float[N], re = new float[N], im = new float[N];
    private final float[] level = new float[BANDS];
    private final float[][] rows = new float[ROWS][POINTS];   // rows[0] = front (newest)
    private final int[] lo = new int[BANDS], hi = new int[BANDS];
    private volatile int head;
    private volatile boolean paused;
    private int tick;
    private final Timer timer = new Timer(33, e -> step());

    public RidgelineVisualizer() {
        this(2, 44100);
    }

    /** channels = interleaved channel count in the short[] passed to updateSamples */
    public RidgelineVisualizer(int channels, int sampleRate) {
        this.channels = Math.max(1, channels);
        setOpaque(true);
        for (int i = 0; i < N; i++) {
            win[i] = (float) (0.5 - 0.5 * Math.cos(2 * Math.PI * i / (N - 1)));
        }
        for (int b = 0; b < BANDS; b++) {                       // log-spaced, 40 Hz .. 16 kHz
            double f0 = 40 * Math.pow(400, (double) b / BANDS), f1 = 40 * Math.pow(400, (b + 1.0) / BANDS);
            lo[b] = Math.max(1, (int) (f0 * N / sampleRate));
            hi[b] = Math.max(lo[b] + 1, (int) (f1 * N / sampleRate));
        }
    }

    /** Called from the audio thread. */
    @Override
    public void updateSamples(short[] data) {
        int h = head;
        for (int i = 0; i + channels <= data.length; i += channels) {
            int sum = 0;
            for (int c = 0; c < channels; c++) {
                sum += data[i + c];
            }
            ring[h++ & (RING - 1)] = sum / (32768f * channels);
        }
        head = h;
    }

    @Override
    public void pause() {
        paused = true;
        timer.stop();
        Arrays.fill(level, 0);
        for (float[] r : rows) {
            Arrays.fill(r, 0);
        }
        repaint();
    }

    @Override
    public void resume() {
        paused = false;
        if (isDisplayable()) {
            timer.start();
        }
    }

    @Override
    public void dispose() {
        timer.stop();
    }

    @Override
    public void addNotify() {
        super.addNotify();
        if (!paused) {
            timer.start();
        }
    }

    @Override
    public void removeNotify() {
        timer.stop();
        super.removeNotify();
    }

    private void step() {
        if (!isShowing()) {
            return;
        }
        int h = head;
        for (int i = 0; i < N; i++) {
            re[i] = ring[(h - N + i) & (RING - 1)] * win[i];
            im[i] = 0;
        }
        fft(re, im);
        for (int b = 0; b < BANDS; b++) {
            float m = 0;
            for (int k = lo[b]; k < hi[b]; k++) {
                m = Math.max(m, (float) Math.hypot(re[k], im[k]));
            }
            float db = 20 * (float) Math.log10(m / (N / 4f) + 1e-9);
            float v = Math.max(0, Math.min(1, (db + 70) / 70));
            level[b] = v > level[b] ? v : level[b] * 0.85f;      // fast attack, slow decay
        }
        if ((++tick & 1) == 0) {                                  // new row every other frame (~15/s)
            pushRow();
        }
        repaint();
    }

    private void pushRow() {
        float[] r = rows[ROWS - 1];
        System.arraycopy(rows, 0, rows, 1, ROWS - 1);
        rows[0] = r;
        for (int i = 0; i < POINTS; i++) {
            float v = (level[Math.max(0, i - 1)] + 2 * level[i] + level[Math.min(POINTS - 1, i + 1)]) / 4f;
            v *= (float) Math.pow(Math.sin(Math.PI * i / (POINTS - 1)), 0.7);   // center envelope
            r[i] = Math.max(0, Math.min(1, v));
        }
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        int w = getWidth(), h = getHeight();
        Color bg = getBackground();
        Color fg = UIManager.getColor("Component.accentColor");
        if (fg == null) {
            fg = getForeground();
        }
        g.setColor(bg);
        g.fillRect(0, 0, w, h);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        float top = h * 0.20f, bottom = h * 0.90f, step = (bottom - top) / (ROWS - 1);
        float usable = w * 0.84f, amp = h * 0.30f;

        for (int r = ROWS - 1; r >= 0; r--) {                     // back to front
            float d = r / (float) (ROWS - 1);
            float s = 1f - 0.3f * d;
            float baseY = bottom - r * step, rw = usable * s;
            float x0 = (w - rw) / 2f, dx = rw / (POINTS - 1);

            float px = x0, py = baseY - rows[r][0] * amp * s;
            Path2D.Float line = new Path2D.Float();
            line.moveTo(px, py);
            for (int i = 1; i < POINTS; i++) {
                float x = x0 + i * dx, y = baseY - rows[r][i] * amp * s;
                line.quadTo(px, py, (px + x) / 2, (py + y) / 2);
                px = x;
                py = y;
            }
            line.lineTo(px, py);

            Path2D.Float fill = new Path2D.Float(line);
            fill.lineTo(px, h);
            fill.lineTo(x0, h);
            fill.closePath();
            g.setColor(bg);
            g.fill(fill);

            g.setColor(new Color(fg.getRed(), fg.getGreen(), fg.getBlue(), 90 + (int) (165 * (1 - d))));
            g.draw(line);
        }
        g.dispose();
    }

    private static void fft(float[] re, float[] im) {             // in-place radix-2
        int n = re.length;
        for (int i = 1, j = 0; i < n; i++) {
            int bit = n >> 1;
            for (; (j & bit) != 0; bit >>= 1) {
                j ^= bit;
            }
            j ^= bit;
            if (i < j) {
                float t = re[i]; re[i] = re[j]; re[j] = t;
                t = im[i]; im[i] = im[j]; im[j] = t;
            }
        }
        for (int len = 2; len <= n; len <<= 1) {
            double a = -2 * Math.PI / len;
            float wr = (float) Math.cos(a), wi = (float) Math.sin(a);
            for (int i = 0; i < n; i += len) {
                float cr = 1, ci = 0;
                for (int k = 0; k < len / 2; k++) {
                    int u = i + k, v = u + len / 2;
                    float xr = re[v] * cr - im[v] * ci, xi = re[v] * ci + im[v] * cr;
                    re[v] = re[u] - xr; im[v] = im[u] - xi;
                    re[u] += xr; im[u] += xi;
                    float t = cr * wr - ci * wi;
                    ci = cr * wi + ci * wr;
                    cr = t;
                }
            }
        }
    }
}