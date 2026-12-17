package brad.grier.alhena;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.security.cert.X509Certificate;
import java.util.function.BooleanSupplier;

import javax.net.ssl.SSLSession;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.BoundedRangeModel;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JLayer;
import javax.swing.JLayeredPane;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JViewport;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.ChangeListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.plaf.LayerUI;
import javax.swing.text.JTextComponent;

import com.formdev.flatlaf.util.SystemInfo;

import brad.grier.alhena.Alhena.CertStatus;
import brad.grier.alhena.Alhena.FavIconInfo;
import brad.grier.alhena.Alhena.Pq;
import brad.grier.alhena.Alhena.PqcInfo;
import io.vertx.core.Promise;
import net.fellbaum.jemoji.EmojiManager;

/**
 * A class that encapsulates the JTextPane and JScrollPane used in the main view
 * and tabs
 *
 * @author Brad Grier
 */
public class Page extends JPanel {

    public static final Page ROOT_PAGE = new Page();
    public GeminiTextPane textPane;
    private Page rootPage;
    private int themeId;
    private GeminiFrame frame;
    private int arrayIndex = 0; // only tracked in root pages
    private Runnable onLoading;
    private JScrollPane scrollPane;
    private Runnable onDone;
    private File dataFile; // shoehorn in titan upload data for sync
    private long start;
    private long elapsed;
    public int redirectCount;
    private boolean busy = true;
    private boolean isSpartan;
    private boolean isNex;
    private boolean isGopher;
    private boolean isGopherTLS;
    private JLabel overlayLabel;
    public static final int ICON_SIZE = 39;
    private JLayer<JComponent> layer;
    private JPanel gradientPanel;

    private Page() {

    }

    public Page(Page rootPage, GeminiFrame frame, String url, int themeId) {
        start = System.currentTimeMillis();
        fetchTime = start;
        // sometimes we know enough to make a page root at construction, sometimes not
        this.rootPage = rootPage;
        this.frame = frame;
        this.themeId = themeId;
        if (rootPage == ROOT_PAGE) {
            arrayIndex = 0;
        }
        setLayout(new BorderLayout());
        textPane = new GeminiTextPane(frame, this, url);
        init();

        if (Alhena.scrollSpeed != null) {
            int scrollSpeed = Integer.parseInt(Alhena.scrollSpeed);

            scrollPane.getVerticalScrollBar().setUnitIncrement(scrollSpeed);
        }
    }

    private GeminiFrame f() {
        GeminiFrame f = (GeminiFrame) SwingUtilities.getWindowAncestor(this);
        if (f != null) {
            frame = f;
            return f;
        }
        return frame;
    }

    public void setFrame(GeminiFrame gf) {
        frame = gf;
        textPane.setFrame(gf);
    }
    private JLayeredPane layeredPane;
    private JPanel promptDialog;

    private void init() {
        scrollPane = new JScrollPane(textPane);
        scrollPane.getViewport().setScrollMode(JViewport.SIMPLE_SCROLL_MODE);
        textPane.setOpaque(false);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getViewport().addChangeListener(e -> textPane.resetLGP());

        gradientPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                paintGradient(g, textPane, 0, 0, getWidth(), getHeight());
            }
        };
        gradientPanel.add(scrollPane, BorderLayout.CENTER);

        overlayLabel = new JLabel("");
        updateFavIconFont();
        overlayLabel.setBounds(50, 10, 50, 50);

        layer = new JLayer<>(gradientPanel, new LayerUI<>() {
            @Override
            public void paint(Graphics g, JComponent c) {
                super.paint(g, c);
                if (Alhena.favIcon && textPane.indent > ICON_SIZE + 5) {
                    overlayLabel.setForeground(textPane.pageStyle.getTextForeground());
                    int x = textPane.indent / 2 - (ICON_SIZE / 2);
                    int y = scrollPane.getViewport().getExtentSize().height / 2 - ICON_SIZE;
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.translate(x, y);
                    overlayLabel.paint(g2);
                    g2.dispose();
                }
            }
        });

        // swap dd() for a layered pane
        layeredPane = new JLayeredPane() {
            @Override
            public void doLayout() {
                layer.setBounds(0, 0, getWidth(), getHeight());
                if (promptDialog != null && promptDialog.isVisible()) {
                    Dimension d = promptDialog.getPreferredSize();
                    int x = (getWidth() - d.width) / 2;
                    int y = (getHeight() - d.height) / 3;
                    promptDialog.setBounds(x, y, d.width, d.height);
                }
            }
        };
        layeredPane.add(layer, JLayeredPane.DEFAULT_LAYER);
        add(layeredPane, BorderLayout.CENTER);
    }

    private JPanel promptContainer;

    public void showInputPrompt(String title, String msg, boolean pswd,
            String inputFieldText, JComponent addComp,
            Promise<String> result) {
        JTextArea textArea = new JTextArea(1, 35);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setToolTipText(I18n.t("inputTip"));

        JTextComponent textField = pswd ? new JPasswordField() : textArea;
        textField.addMouseListener(new ContextMenuMouseListener());
        if (inputFieldText != null) {
            textField.setText(inputFieldText);
        }

        Object[] message = {msg, textField, addComp};
        JOptionPane optionPane = new JOptionPane(
                message,
                JOptionPane.QUESTION_MESSAGE,
                JOptionPane.OK_CANCEL_OPTION,
                null, null, null
        );
        optionPane.setWantsInput(false);

        if (promptContainer == null) {
            promptContainer = new JPanel(new BorderLayout());
            promptContainer.setOpaque(true);
            promptContainer.setBackground(UIManager.getColor("Panel.background"));
            promptContainer.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.GRAY, 1),
                    BorderFactory.createEmptyBorder(8, 8, 8, 8)
            ));
            layeredPane.add(promptContainer, JLayeredPane.PALETTE_LAYER);
        }
        promptContainer.removeAll();
        if (title != null) {
            JLabel titleLabel = new JLabel(title);
            titleLabel.setBorder(BorderFactory.createEmptyBorder(6, 8, 0, 8));
            titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD));
            promptContainer.add(titleLabel, BorderLayout.NORTH);
        }
        promptContainer.add(optionPane, BorderLayout.CENTER);
        promptContainer.setVisible(true);
        resizeAndPositionPrompt();

        // was dialog.pack()
        textArea.getDocument().addDocumentListener(new DocumentListener() {
            private void updateSize() {
                EventQueue.invokeLater(SwingUtilities.getWindowAncestor(promptContainer) != null
                        ? this::doResize : this::doResize); // keep simple, see below
            }

            private void doResize() {
                resizeAndPositionPrompt();
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                updateSize();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateSize();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateSize();
            }
        });

        KeyStroke shiftEnter = KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, InputEvent.SHIFT_DOWN_MASK);
        textArea.getInputMap().put(shiftEnter, "insert-newline");
        textArea.getActionMap().put("insert-newline", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.append("\n");
                resizeAndPositionPrompt();
            }
        });

        KeyStroke enter = KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0);
        textArea.getInputMap().put(enter, "submit-dialog");
        textArea.getActionMap().put("submit-dialog", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                optionPane.setValue(JOptionPane.OK_OPTION);
            }
        });

        // was dialog.dispose()
        optionPane.addPropertyChangeListener(evt -> {
            if (!JOptionPane.VALUE_PROPERTY.equals(evt.getPropertyName())) {
                return;
            }
            Object value = optionPane.getValue();
            if (value == JOptionPane.UNINITIALIZED_VALUE) {
                return;
            }

            promptContainer.setVisible(false);
            layeredPane.revalidate();
            layeredPane.repaint();
            textPane.requestFocusInWindow();

            if (value instanceof Integer i && i == JOptionPane.OK_OPTION) {
                String val = pswd ? new String(((JPasswordField) textField).getPassword())
                        : textField.getText();
                result.complete(val);
            } else {
                result.fail("cancelled");
            }
        });

        textField.requestFocusInWindow();
    }

    private void resizeAndPositionPrompt() {
        Dimension d = promptContainer.getPreferredSize();
        int x = (layeredPane.getWidth() - d.width) / 2;
        int y = (layeredPane.getHeight() - d.height) / 3;
        promptContainer.setBounds(x, y, d.width, d.height);
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    public boolean willFitPrompt(String msg, boolean pswd) {
        JTextArea textArea = new JTextArea(1, 35);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JTextComponent textField = pswd ? new JPasswordField() : textArea;

        Object[] message = {msg, textField};
        JOptionPane testPane = new JOptionPane(
                message, JOptionPane.QUESTION_MESSAGE, JOptionPane.OK_CANCEL_OPTION);

        Dimension pref = testPane.getPreferredSize();
        Dimension avail = getSize();
        int margin = 40;
        return pref.width + margin <= avail.width && pref.height + margin <= avail.height;
    }

    public void showInputDialog2(String title, Object[] components, Object[] options,
            BooleanSupplier[] suppliers, Promise<Object> result) {
        JOptionPane optionPane = new JOptionPane(
                components, // Message
                JOptionPane.QUESTION_MESSAGE, // Message type
                JOptionPane.OK_CANCEL_OPTION, // Option type
                null, // Icon
                options, // Options
                options != null ? options[0] : null // Initial value
        );
        optionPane.setWantsInput(false);

        if (promptContainer == null) {
            promptContainer = new JPanel(new BorderLayout());
            promptContainer.setOpaque(true);
            promptContainer.setBackground(UIManager.getColor("Panel.background"));
            promptContainer.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.GRAY, 1),
                    BorderFactory.createEmptyBorder(8, 8, 8, 8)
            ));
            layeredPane.add(promptContainer, JLayeredPane.PALETTE_LAYER);
        }
        promptContainer.removeAll();
        if (title != null) {
            JLabel titleLabel = new JLabel(title);
            titleLabel.setBorder(BorderFactory.createEmptyBorder(6, 8, 0, 8));
            titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD));
            promptContainer.add(titleLabel, BorderLayout.NORTH);
        }
        promptContainer.add(optionPane, BorderLayout.CENTER);
        promptContainer.setVisible(true);
        resizeAndPositionPrompt();

        // was button -> dialog.dispose(); now -> button -> optionPane.setValue(...)
        if (suppliers != null) {
            for (int i = 0; i < suppliers.length; i++) {
                if (options[i] instanceof JButton button) {
                    int j = i; // annoying
                    button.addActionListener(al -> {
                        if (suppliers[j].getAsBoolean()) {
                            optionPane.setValue(options[j]);
                        }
                        // supplier returned false -> validation failed, leave prompt open
                    });
                }
            }
        }

        // dialog.setVisible(true) blocking + return optionPane.getValue() after dispose
        optionPane.addPropertyChangeListener(evt -> {
            if (!JOptionPane.VALUE_PROPERTY.equals(evt.getPropertyName())) {
                return;
            }
            Object value = optionPane.getValue();
            if (value == JOptionPane.UNINITIALIZED_VALUE) {
                return;
            }

            promptContainer.setVisible(false);
            optionPane.setMessage(null); // help gc
            layeredPane.revalidate();
            layeredPane.repaint();
            textPane.requestFocusInWindow();

            // return null for cancel as a shortcut
            if (options == null && value instanceof Integer val
                    && (val == JOptionPane.CANCEL_OPTION || val == JOptionPane.CLOSED_OPTION)) {
                result.complete(null);
            } else {
                result.complete(value);
            }
        });

        Util.focusText(promptContainer);
    }

    public boolean willFit(JComponent content) {
        JOptionPane testPane = new JOptionPane(
                new Object[]{content}, JOptionPane.QUESTION_MESSAGE, JOptionPane.OK_CANCEL_OPTION);
        Dimension pref = testPane.getPreferredSize();
        Dimension avail = getSize();
        int margin = 40; // room for the title label + line border + padding
        return pref.width + margin <= avail.width && pref.height + margin <= avail.height;
    }

    public static void paintGradient(Graphics g, GeminiTextPane textPane, int x, int y, int width, int height) {
        if (textPane.pageStyle != null) {
            if (textPane.pageStyle.getGradientBG()) {
                if (textPane.pageStyle.getGradient1Color() == null) {
                    boolean isLight = Util.isLight(textPane.pageStyle.getPageBackground());
                    Color c1, c2;
                    Color bg = textPane.pageStyle.getPageBackground();
                    if (isLight) {
                        //c1 = AnsiColor.blend(bg, bg.brighter(), .8);
                        //c2 = AnsiColor.blend(bg, bg.darker(), .3);
                        c1 = bg.brighter();
                        c2 = darker(bg);
                    } else {

                        //c1 = AnsiColor.blend(bg, bg.darker(), .8);
                        c1 = bg.darker();
                        //c2 = AnsiColor.blend(bg, bg.brighter(), .7);
                        c2 = bg.brighter().brighter();
                    }

                    Graphics2D g2d = (Graphics2D) g.create();
                    g2d.setPaint(new GradientPaint(
                            0, 0, c1, // top color
                            0, height, c2 // bottom color
                    ));
                    g2d.fillRect(x, y, width, height);
                    g2d.dispose();
                } else {
                    Color c1 = textPane.pageStyle.getGradient1Color();
                    Color c2 = textPane.pageStyle.getGradient2Color();
                    if (c1 == null) {
                        c1 = textPane.pageStyle.getPageBackground();
                    }
                    if (c2 == null) {
                        c2 = textPane.pageStyle.getPageBackground();
                    }
                    Graphics2D g2d = (Graphics2D) g.create();
                    g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                    g2d.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
                    g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                    g2d.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_ENABLE);
                    g2d.setPaint(new GradientPaint(
                            0, 0, c1, // top color
                            0, height, c2 // bottom color
                    ));
                    g2d.fillRect(x, y, width, height);
                    g2d.dispose();
                }
                // }
            } else {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(textPane.pageStyle.getPageBackground());
                g2d.fillRect(x, y, width, height);
                g2d.dispose();
            }
        }
    }

    private static final double FACTOR = 0.9;

    public static Color darker(Color c) {
        return new Color(Math.max((int) (c.getRed() * FACTOR), 0),
                Math.max((int) (c.getGreen() * FACTOR), 0),
                Math.max((int) (c.getBlue() * FACTOR), 0),
                c.getAlpha());
    }

    public final void updateFavIconFont() {
        if (favIconLocked) {
            return;
        }
        String fontFamily = "Noto Emoji";
        if (SystemInfo.isMacOS) {
            if (!Alhena.macUseNoto) {
                fontFamily = "SansSerif";
            }
        }
        overlayLabel.setFont(new Font(fontFamily, Font.PLAIN, ICON_SIZE));
    }

    private String favIconKey;
    private boolean favIconLocked;

    public void setFavIcon(String favIconKey, FavIconInfo favIconInfo) {
        this.favIconKey = favIconKey;
        if (favIconInfo.icon() instanceof ImageIcon imageIcon) {
            overlayLabel.setIcon(imageIcon);
            overlayLabel.setText(null);
        } else {
            if (((String) favIconInfo.icon()).length() < 5) {
                // this gets overriden in paint anyway
                overlayLabel.setForeground(UIManager.getColor("TextField.foreground"));
                String s = (String) favIconInfo.icon();
                boolean isPrintable = s.length() > 0 && overlayLabel.getFont().canDisplay(s.charAt(0));
                if (!EmojiManager.isEmoji(s) && !isPrintable) {
                    favIconLocked = true;
                    overlayLabel.setFont(new Font("SanSerif", Font.PLAIN, ICON_SIZE));
                }

                overlayLabel.setText(s);

                overlayLabel.setIcon(null);
            }
        }
    }

    public String getFavIconKey() {
        return favIconKey;
    }

    private String editedText;

    public void setEditedText(String editedText) {
        this.editedText = editedText;
    }

    public String getEditedText() {
        return editedText;
    }

    public void setSpartan(boolean isSpartan) {
        this.isSpartan = isSpartan;
    }

    public boolean isSpartan() {
        return isSpartan;
    }

    public void setNex(boolean isNex) {
        this.isNex = isNex;
    }

    public boolean isNex() {
        return isNex;
    }

    public void setGopher(boolean isGopher, boolean tls) {
        this.isGopher = isGopher;
        isGopherTLS = tls;
    }

    public boolean isGopher() {
        return isGopher;
    }

    public boolean isGopherTLS() {
        return isGopherTLS;
    }

    public void setStart() {
        start = System.currentTimeMillis();
    }

    public void ignoreStart() {
        start = 0;
    }

    public boolean busy() {
        return busy;
    }

    public void setBusy(boolean b) {

        if (isShowing()) {
            if (!b && f().getGlassPane().isShowing()) {
                f().showGlassPane(false);
            } else if (b && !f().getGlassPane().isShowing()) {
                f().showGlassPane(true);

            }
        }
        this.busy = b;
    }

    private boolean titanEdited;

    public void setTitanEdited(boolean te) {
        titanEdited = te;
    }

    public boolean getTitanEdited() {
        return titanEdited;
    }

    private String titanToken;

    public void setTitanToken(String token) {
        titanToken = token;
    }

    public String getTitanToken() {
        return titanToken;
    }

    public void setDataFile(File file) {
        dataFile = file;
    }

    public File getDataFile() {

        return dataFile;
    }

    public void setScrollIncrement(int inc) {
        scrollPane.getVerticalScrollBar().setUnitIncrement(inc);
    }

    public void resetScrollIncrement() {
        // amazing that you can't just save off the initial scroll increment and reset it
        invalidate();
        remove(layer);
        String overlayTxt = overlayLabel.getText();
        Icon overlayIcon = overlayLabel.getIcon();

        init();
        if (overlayTxt == null) {
            overlayLabel.setIcon(overlayIcon);
        } else {
            overlayLabel.setText(overlayTxt);
        }
        revalidate();
        repaint();
    }

    public void runWhenLoading(Runnable r) {
        onLoading = r;
    }

    public void loading() {
        if (onLoading != null) {
            onLoading.run();
            onLoading = null;
        }
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        JTabbedPane tabbedPane = (JTabbedPane) SwingUtilities.getAncestorOfClass(JTabbedPane.class, this);
        if (tabbedPane != null) {
            if (visible) {
                if (!busy && f().getGlassPane().isShowing()) {
                    f().showGlassPane(false);
                } else if (busy && !f().getGlassPane().isShowing()) {
                    f().showGlassPane(true);
                }
            }
        }

    }
    private boolean skipAddNotify;

    // wrapper page is just a placeholder for hidden tab components - skip extra addNotify logic
    public void skipAddNotify() {
        skipAddNotify = true;
    }

    @Override
    public void addNotify() {
        super.addNotify();
        if (!skipAddNotify) {
            textPane.resetLastClicked();
            EventQueue.invokeLater(() -> {
                GeminiFrame tgf = f();
                if (tgf != null) {
                    if (!busy && tgf.getGlassPane().isShowing()) {
                        tgf.showGlassPane(false);
                    } else if (busy && !tgf.getGlassPane().isShowing()) {
                        tgf.showGlassPane(true);
                    }
                }
            });
        }

    }

    public void runWhenDone(Runnable r) {
        onDone = r;
    }

    private String connectInfoString;
    public String getConnectInfo(){
        if(connectInfoString == null || connectInfoString.endsWith("ms")){
            return "";
        }
        return connectInfoString.substring(connectInfoString.indexOf("ms") + 2);
    }

    public void doneLoading() {
        if (start != 0) {
            elapsed = System.currentTimeMillis() - start;
            
            if (protocol != null) {
                boolean pqcKey = pqcInfo.keyExchange() == Pq.YES;
                boolean pqcCert = pqcInfo.certificate() == Pq.YES;
                String pqcString;
                if(pqcKey && pqcCert){
                    pqcString = "(PQ Key Exchange, PQ Server Certificate)";
                }else if(pqcKey){
                    pqcString = "(PQ Key Exchange)";
                }else if(pqcCert){
                    pqcString = "(PQ Server Certificate)";
                }else{
                    pqcString = "";
                }
                connectInfoString = elapsed + " ms " + protocol + " " + cipherSuite + " " + Util.getCAString(session) + " " + pqcString;
            } else if (certStatus != null) {
                connectInfoString = elapsed + " ms " + certStatus;
            } else {
                connectInfoString = elapsed + " ms";
            }
            f().setTmpStatus(connectInfoString);
        }
        session = null;
        if (onDone != null) {
            onDone.run();
            onDone = null;
        }
    }

    public boolean isRoot() {
        return rootPage == ROOT_PAGE;
    }

    public void setRootPage(Page page) {
        if (isRoot() && page != ROOT_PAGE) {
            // already a root page - once a root, always a root
            // a reminder for future me
            throw new IllegalStateException();
        }
        this.rootPage = page;

    }

    public int getArrayIndex() {
        if (isRoot()) {
            return arrayIndex;
        } else {
            return rootPage.getArrayIndex();
        }
    }

    // needed when jumping directly to a page via tab history
    public void setArrayIndex(int idx) {
        if (isRoot()) {
            arrayIndex = idx;
        } else {
            rootPage.arrayIndex = idx;
        }
    }

    public int decAndGetArrayIndex() {
        if (isRoot()) {
            // this is a root page, use it's index
            arrayIndex--;
            return arrayIndex;
        } else {
            return rootPage.decAndGetArrayIndex();
        }
    }

    public int incAndGetArrayIndex() {
        if (isRoot()) {
            // this is a root page, use it's index
            arrayIndex++;
            return arrayIndex;
        } else {
            return rootPage.incAndGetArrayIndex();
        }
    }

    public GeminiFrame frame() {
        return f();
    }

    public String getUrl() {
        return textPane.getDocURLString();
    }

    public Page getRootPage() {
        return rootPage;
    }

    public int getThemeId() {
        return themeId;
    }

    public void setThemeId(int themeId) {
        this.themeId = themeId;
    }

    public GeminiTextPane textPane() {
        return textPane;
    }

    // because Page is a key in hashmap
    @Override
    public int hashCode() {
        // Use identity hash code for JTextPane
        // because textPane is mutable
        return System.identityHashCode(textPane);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;

        }
        if (!(obj instanceof Page other)) {
            return false;
        }
        // use textPane for identity
        return this.textPane == other.textPane;
    }

    @Override
    public String toString() {
        return textPane.getDocURLString();
    }

    private X509Certificate cert;

    public void setCert(X509Certificate cert) {
        this.cert = cert;
    }

    public X509Certificate getCert() {
        return cert;
    }

    private String protocol, cipherSuite;
    private SSLSession session;
    private PqcInfo pqcInfo;

    public void setConnectInfo(SSLSession session, PqcInfo pqc) {
        protocol = session.getProtocol();
        cipherSuite = session.getCipherSuite();
        this.pqcInfo = pqc;
        this.session = session;

    }

    private CertStatus certStatus;

    public void setCertStatus(CertStatus cs) {
        certStatus = cs;
    }

    public String getProtocol() {
        return protocol;
    }

    public String getCipherSuite() {
        return cipherSuite;
    }

    public int getScrollPos() {
        return scrollPane.getVerticalScrollBar().getValue();
    }

    public void setScrollPos(int val) {
        ChangeListener[] listener = new ChangeListener[1];
        boolean[] applied = {false};
        listener[0] = e -> {
            if (applied[0]) {
                return;
            }
            BoundedRangeModel model = scrollPane.getVerticalScrollBar().getModel();
            if (model.getMaximum() > val) {
                applied[0] = true;
                model.removeChangeListener(listener[0]);
                // Defer the actual set to after layout settles
                EventQueue.invokeLater(() -> {
                    model.setValue(val);
                });
            }
        };
        scrollPane.getVerticalScrollBar().getModel().addChangeListener(listener[0]);
    }

    private long fetchTime;

    public void setFetchTime(long ts) {
        fetchTime = ts;
    }

    public long getFetchTime() {
        return fetchTime;
    }

    private Component wrappedComp;

    public void setWrappedComp(Component c) {
        wrappedComp = c;
    }

    public Component getWrappedComp() {
        return wrappedComp;
    }

}
