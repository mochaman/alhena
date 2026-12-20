package brad.grier.alhena;

import java.awt.Component;
import java.awt.Container;
import java.awt.Desktop;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.FocusTraversalPolicy;
import java.awt.Font;
import java.awt.KeyboardFocusManager;
import java.awt.MenuItem;
import java.awt.PopupMenu;
import java.awt.Rectangle;
import java.awt.SecondaryLoop;
import java.awt.Taskbar;
import java.awt.Taskbar.Feature;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.desktop.AppReopenedListener;
import java.awt.desktop.OpenFilesEvent;
import java.awt.desktop.SystemSleepEvent;
import java.awt.desktop.SystemSleepListener;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.IDN;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BooleanSupplier;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509TrustManager;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.text.StyledEditorKit;

import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.jcajce.spec.MLDSAParameterSpec;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jsse.BCSSLEngine;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;
import org.bouncycastle.openssl.PEMKeyPair;
import org.bouncycastle.openssl.PEMParser;
import org.bouncycastle.openssl.jcajce.JcaPEMKeyConverter;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
import org.bouncycastle.tls.NamedGroup;
import org.bouncycastle.tls.SecurityParameters;
import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.util.SystemInfo;

import brad.grier.alhena.DB.CertInfo;
import brad.grier.alhena.DB.ClientCertInfo;
import static brad.grier.alhena.GeminiFrame.CUSTOM_LABELS;
import brad.grier.alhena.GeminiFrame.InfoPageInfo;
import brad.grier.alhena.GeminiFrame.LastTabInfo;
import de.vandermeer.asciitable.AT_Row;
import de.vandermeer.asciitable.AsciiTable;
import de.vandermeer.skb.interfaces.transformers.textformat.TextAlignment;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.ssl.ApplicationProtocolConfig;
import io.netty.handler.ssl.IdentityCipherSuiteFilter;
import io.netty.handler.ssl.JdkSslContext;
import io.netty.handler.ssl.SslCloseCompletionEvent;
import io.netty.handler.ssl.SslHandler;
import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.core.VertxOptions;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.file.AsyncFile;
import io.vertx.core.file.OpenOptions;
import io.vertx.core.http.HttpClient;
import io.vertx.core.http.HttpClientOptions;
import io.vertx.core.http.HttpClientRequest;
import io.vertx.core.http.HttpClientResponse;
import io.vertx.core.http.HttpMethod;
import io.vertx.core.http.HttpServer;
import io.vertx.core.http.HttpServerRequest;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.core.http.impl.MimeMapping;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.core.net.JdkSSLEngineOptions;
import io.vertx.core.net.NetClient;
import io.vertx.core.net.NetClientOptions;
import io.vertx.core.net.NetSocket;
import io.vertx.core.net.ProxyOptions;
import io.vertx.core.net.ProxyType;
import io.vertx.core.net.impl.NetSocketInternal;
import io.vertx.core.spi.tls.SslContextFactory;
import io.vertx.core.streams.Pump;
import io.vertx.core.streams.ReadStream;

/**
 * Static main class to manage frame creation and connectivity
 *
 */
public class Alhena {

    private static Vertx vertx;
    private static HttpClient httpClient80, httpClient443, httpClient80Socks, httpClient443Socks;

    private final static List<GeminiFrame> frameList = new ArrayList<>();
    public final static String PROG_NAME = "Alhena";
    public static String welcomeMessage;
    public final static String VERSION = "5.7.2";
    private static final AtomicBoolean interrupted = new AtomicBoolean();
    private static final AtomicBoolean systemAsleep = new AtomicBoolean();
    // remove vlc extensions and let MimeMapper decide
    private static final List<String> fixedFileExtensions = List.of(".txt", ".gemini", ".gmi", ".log", ".html", ".pem", ".csv", ".png", ".jpg", ".jpeg", ".webp", ".xml", ".json", ".gif", ".bmp", ".md", ".tif", ".svg", ".qoi");
    public static final List<String> fileExtensions = new ArrayList<>(fixedFileExtensions);
    private static final List<String> fixedImageExtensions = List.of(".png", ".jpg", ".jpeg", ".webp", ".gif", ".bmp", ".tif", ".svg", ".qoi");
    public static final List<String> imageExtensions = new ArrayList<>(fixedImageExtensions);
    public static final List<String> magickList = new ArrayList<>();// = new ArrayList<>(List.of(".jxl", ".qoi"));
    public static final List<String> txtExtensions = List.of(".txt", ".gemini", ".gmi", ".log", ".html", ".csv", ".xml", ".json", ".md");
    public static final List<String> vlcDirectTypes = List.of("application/x-mpegURL", "application/vnd.apple.mpegurl", "application/dash+xml", "audio/x-mpegurl", "audio/x-scpls", "application/xspf+xml");
    private static final List<String> validFetchHeaders = List.of("20 text/gemini", "20 text/plain", "20 text/xml", "20 application/xml", "20 application/atom+xml");
    public static boolean browsingSupported, mailSupported;
    private static final Map<Integer, NetClient> certMap = Collections.synchronizedMap(new HashMap<>());
    private static final Map<String, Integer> certMapByDomain = Collections.synchronizedMap(new HashMap<>());
    public static String theme;
    public static String httpProxy;
    public static String gopherProxy;
    public static String geminiProxy;
    public static String playerCommand;
    public static String socksProxy;
    public static String magickPath;
    public static String magickExtensions;
    public static boolean socksFilter;
    public static String searchUrl;
    public static AtomicLong lastFeedRefresh = new AtomicLong();
    private static NetClient spartanClient, spartanClientSocks;
    private static final int MOD = SystemInfo.isMacOS ? KeyEvent.META_DOWN_MASK : KeyEvent.CTRL_DOWN_MASK;
    private static final ArrayList<String> cnConfirmedList = new ArrayList<>();
    private static final ArrayList<String> gophersList = new ArrayList<>();
    private static boolean keyDown;
    public static boolean allowVLC;
    public static boolean forceWhite;
    public static boolean compactTB;
    public static boolean streamVLC;
    public static boolean bigVis;
    public static boolean inlineImages;
    public static boolean gradientBG;
    public static boolean useBrowser;
    public static boolean favIcon;
    public static boolean dataUrl;
    public static boolean linkIcons;
    public static boolean bigScrollBar;
    public static boolean tabScrolling;
    public static String scrollSpeed; // null if not set
    public static String audioVisualizer;
    public static int scrollbarSize;
    public static boolean smoothScrolling;
    public static boolean macUseNoto;
    public static String hotFolder;
    public static int hotButtonType;
    private static final HashMap<String, FavIconInfo> favMap = new HashMap<>();
    private static final ResourceBundle bundle
            = ResourceBundle.getBundle("MessagesBundle", Locale.getDefault());
    private static final List<String> allowedSchemes = List.of(
            "gemini:/", "file:/", "spartan:/", "nex:/",
            "https:/", "http:/", "titan:/", "gopher:/", "gophers:/"
    );
    public static boolean sDown;
    private static StreamSession currentSession;
    private static String currentMime;
    private static Buffer pendingBuffer;
    private static Page currentPage;
    private static HttpServer streamServer;
    public static int streamingPort;
    public static boolean isHaiku;
    public static boolean systemFileChooser;
    public static boolean emphasisMarkers;
    public static boolean emphasisWarning;
    public static boolean restoreTabs;
    public static boolean inlinePrompts;
    public static String alhenaHome;
    public static long pageCache;
    private static boolean started;

    public static boolean stateLoaded = true;

    private static final Parser parser;
    private static final HtmlRenderer renderer;
    public static boolean desktopSupported;
    public static boolean useBcTls = true;
    private static final java.util.logging.Logger BC_LOG
            = java.util.logging.Logger.getLogger("org.bouncycastle.jsse.provider.DisabledAlgorithmConstraints");

    static {
        // just do this once
        Security.addProvider(new BouncyCastleProvider());
        BC_LOG.setLevel(java.util.logging.Level.SEVERE);
        parser = Parser.builder().build();
        renderer = HtmlRenderer.builder()
                .nodeRendererFactory(context -> new GemtextMarkerHtmlRenderer(context))
                .build();
    }

    private final static int PORT = 61965;

    private static void startIPC(String[] args) {
        vertx.createNetServer()
                .connectHandler(sock -> {
                    sock.handler(buf -> {
                        String[] furl = {buf.toString()};
                        System.out.println("open request: " + furl[0]);

                        if (allowedSchemes.stream().noneMatch(furl[0]::startsWith)) {
                            try {
                                File file = new File(furl[0]);
                                furl[0] = file.toURI().toString();
                            } catch (Exception e) {
                                //f = u; // just open the default
                            }

                        }
                        EventQueue.invokeLater(() -> {
                            if (!frameList.isEmpty()) {

                                GeminiFrame gf = frameList.getLast();
                                gf.fetchURL(furl[0], false, null);
                            } else {
                                // this should only happen on mac where app can be running without open windows
                                String[] fs = {furl[0]};
                                if (!(restoreTabs && loadState(null, fs))) {
                                    newWindow(furl[0], furl[0], null, null, null, null);
                                }
                            }
                        });

                        sock.close();
                    });
                })
                .listen(PORT, "127.0.0.1", res -> {
                    if (args == null) {
                        return;
                    }
                    if (res.succeeded()) {
                        try {
                            start(args);
                        } catch (Exception ex) {
                            ex.printStackTrace();
                            System.exit(0);
                        }
                    } else if (args.length == 1) {
                        // this only happens if another instance already has the port
                        sendArg(vertx, args[0]);
                    } else {
                        System.exit(0);
                    }
                });
    }

    private static void sendArg(Vertx vertx, String url) {

        vertx.createNetClient()
                .connect(PORT, "127.0.0.1", res -> {
                    if (res.succeeded()) {
                        res.result().write(url, eh -> {
                            res.result().close();
                            System.exit(0);
                        });

                    } else {
                        System.exit(0);
                    }
                });
    }

    public static void main(String[] args) throws Exception {
        // turn off blocked thread warnings - this is not a server
        VertxOptions options = new VertxOptions().setBlockedThreadCheckInterval(Integer.MAX_VALUE);
        vertx = Vertx.vertx(options);

        // start IPC to handle command line args from subsequent instances
        startIPC(args);

    }

    private static void start(String[] args) throws Exception {
        String alhenaLocale = System.getenv("ALHENA_LOCALE");
        alhenaHome = System.getenv("ALHENA_HOME"); // the directory to store cacerts, db, etc

        if (alhenaHome == null) {
            // use .alehnahome from here on out but preserve the the non-hidden home
            // for legacy users
            boolean legacyHomeExists = new File(System.getProperty("user.home") + "/alhena/cacerts").exists();
            String sep = legacyHomeExists ? "/" : "/.";
            alhenaHome = System.getProperty("user.home") + sep + "alhena";
        }

        isHaiku = System.getProperty("os.name").equals("Haiku");
        ExecutorService executor = Executors.newFixedThreadPool(1);

        CompletableFuture<Void> chain = CompletableFuture
                .runAsync(() -> {
                    try {
                        DB.init();
                        GeminiTextPane.setup();
                    } catch (Exception e) {
                        throw new CompletionException(e); // wrap in unchecked so it propagates properly
                    }
                }, executor);

        if (alhenaLocale != null) {
            I18n.setForcedLocale(Locale.forLanguageTag(alhenaLocale));
        }

        KeyboardFocusManager manager = KeyboardFocusManager.getCurrentKeyboardFocusManager();
        manager.addKeyEventDispatcher((KeyEvent e) -> {
            Component source = KeyboardFocusManager.getCurrentKeyboardFocusManager().getFocusOwner();
            GeminiFrame gf = (GeminiFrame) SwingUtilities.getAncestorOfClass(GeminiFrame.class, source);
            if (gf == null) {
                return false;
            }
            if (e.getID() == KeyEvent.KEY_RELEASED) {
                //lgp = null; PART OF ORIGINAL HOLD TO PEEK
                keyDown = false;
                Component c = gf.getGlassPane();
                if (c instanceof LinkGlassPane && !((LinkGlassPane) c).isFixed()) {
                    c.setVisible(false);
                }
                sDown = false;
                return false;
            } else if (e.getID() == KeyEvent.KEY_PRESSED) {

                KeyStroke ks = KeyStroke.getKeyStrokeForEvent(e);

                if (e.getKeyCode() == KeyEvent.VK_ESCAPE && !keyDown) {

                    if (gf.getGlassPane() instanceof LinkGlassPane && gf.getGlassPane().isVisible()) {
                        gf.visiblePage().textPane.resetLGP();
                        e.consume();
                        return true;

                    }
                    keyDown = true;

                    if (gf.visiblePage().busy()) {
                        for (GeminiFrame jf : frameList) {
                            jf.forEachPage(page -> {
                                page.setBusy(false);
                                page.textPane.clearLastClicked();
                            });
                        }

                        interrupted.set(true);
                        resetConnections();
                        e.consume();
                        return true; // consume
                    }
                    return false;
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_UP, (MOD | KeyEvent.SHIFT_DOWN_MASK)))) {
                    // go to root
                    URI uri = gf.visiblePage().textPane().getURI();
                    if (uri.getHost() != null && uri.getScheme() != null) {
                        URI rootURI = URI.create(uri.getScheme() + "://" + uri.getAuthority());
                        gf.fetchURL(rootURI.toString(), false, null);
                    }
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_2, (MOD | KeyEvent.SHIFT_DOWN_MASK)))) {
                    updateFeeds();
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_TAB, 0)) || ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_TAB, KeyEvent.SHIFT_DOWN_MASK))) {
                    if (gf.popupShowing()) {
                        return false;
                    }
                    KeyboardFocusManager kfm = KeyboardFocusManager.getCurrentKeyboardFocusManager();

                    Component focusOwner = kfm.getFocusOwner();

                    Container root = focusOwner.getFocusCycleRootAncestor();

                    while (root != null && !(root instanceof JFrame)) {
                        focusOwner = root;
                        root = root.getFocusCycleRootAncestor();
                    }
                    if (root != null) {
                        FocusTraversalPolicy ftp = root.getFocusTraversalPolicy();
                        Component next = e.isShiftDown()
                                ? ftp.getComponentBefore(root, focusOwner)
                                : ftp.getComponentAfter(root, focusOwner);
                        if (next != null) {
                            next.requestFocusInWindow();
                        }
                    }
                    return false;

                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, (MOD | KeyEvent.SHIFT_DOWN_MASK)))) {

                    hotButtonType++;
                    if (hotButtonType > 2) {
                        hotButtonType = 0;
                    }
                    DB.insertPref("hotbuttontype", String.valueOf(hotButtonType));
                    gf.setTmpStatus(I18n.t("hotButtonToastPrefix") + " " + gf.setHotButtonToolTip());
                    return true;
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_E, MOD))) {
                    // titan edit
                    gf.editPage();
                    e.consume();
                    return true;
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_R, MOD))) {
                    gf.refresh();
                    e.consume();
                    return true;
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_COMMA, MOD))) {
                    gf.clickHotButton();
                    e.consume();
                    return true;
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_PERIOD, MOD))) {
                    gf.clickOutlineButton();
                    e.consume();
                    return true;
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_C, MOD))) {

                    Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                    String select = gf.visiblePage().textPane.getSelectedText();
                    if (select != null) {
                        StringSelection selectedText = new StringSelection(select);
                        clipboard.setContents(selectedText, selectedText);
                        e.consume();
                        return true;
                    }
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_L, MOD))) {
                    gf.focusOnAddressBar();
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_OPEN_BRACKET, MOD))) {
                    gf.goBack();
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_CLOSE_BRACKET, MOD))) {
                    gf.goForward();
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_R, MOD)) || ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0))) {
                    gf.refresh();
                    e.consume();
                    return true;
                } else if (ks.equals(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0))) {
                    sDown = true;

                } else {
                    if (isHaiku) { // haiku jvm doesn't allow ALT key as modifier
                        if ((ks.getModifiers() & KeyEvent.META_DOWN_MASK) != 0
                                && (ks.getModifiers() & KeyEvent.SHIFT_DOWN_MASK) == 0
                                && gf.haikuMenuShortcut(ks.getKeyCode())) {
                            return true;
                        }
                    }
                    if (gf.visiblePage().textPane.hasFocus()) {

                        Runnable r = gf.actionMap.get(ks);
                        if (r != null) {
                            r.run();
                            e.consume();
                            return true;
                        }
                    }

                }
            }
            return false; // allow event to be processed
        }
        );

        Files.createDirectories(Paths.get(alhenaHome));

        if (SystemInfo.isMacOS) {
            System.setProperty("apple.awt.application.appearance", "system");
            System.setProperty("apple.awt.application.name", PROG_NAME);
            System.setProperty("apple.laf.useScreenMenuBar", "true");

        } else if (SystemInfo.isLinux || isHaiku) {
            // enable custom window decorations
            JFrame.setDefaultLookAndFeelDecorated(true);
            JDialog.setDefaultLookAndFeelDecorated(true);
        }
        Taskbar taskbar = getTaskbar();
        if (taskbar != null) {

            if (taskbar.isSupported(Feature.ICON_IMAGE)) {
                URL iconUrl = Alhena.class.getClassLoader().getResource("alhena_256x256.png");
                taskbar.setIconImage(new ImageIcon(iconUrl).getImage());
            }
            if (taskbar.isSupported(Feature.MENU)) {

                taskbar.setMenu(createPopupMenu());
            }

        }
        String[] pendingFile = {null};
        if (Desktop.isDesktopSupported()) {
            desktopSupported = true;
            Desktop desktop = Desktop.getDesktop();
            if (desktop.isSupported(Desktop.Action.APP_ABOUT)) {
                desktop.setAboutHandler(e -> {
                    Component c = frameList.size() == 1 ? frameList.get(0) : null;
                    Util.showAbout(c);
                });
            }
            if (desktop.isSupported(Desktop.Action.BROWSE)) {
                browsingSupported = true;
            }

            if (desktop.isSupported(Desktop.Action.MAIL)) {
                mailSupported = true;
            }

            // not all systems fire this - works on macbook pro
            desktop.addAppEventListener(new SystemSleepListener() {
                @Override
                public void systemAboutToSleep(SystemSleepEvent e) {
                    systemAsleep.set(true);
                }

                @Override
                public void systemAwoke(SystemSleepEvent e) {
                    systemAsleep.set(false);
                }

            });

            if (SystemInfo.isMacOS) {

                if (desktop.isSupported(Desktop.Action.APP_MENU_BAR)) {
                    JMenuBar menuBar = new JMenuBar();
                    JMenu fileMenu = new JMenu(I18n.t("fileMenu"));

                    JMenuItem menuItem = new JMenuItem(I18n.t("newWindowItem"));

                    menuItem.addActionListener(al -> {

                        String home = Util.getHome();
                        Alhena.newWindow(home, home, null, null, null, null);
                    });

                    menuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, MOD));
                    fileMenu.add(menuItem);
                    menuBar.add(fileMenu);
                    desktop.setDefaultMenuBar(menuBar);
                }

                if (desktop.isSupported(Desktop.Action.APP_QUIT_HANDLER)) {
                    desktop.setQuitHandler((e, response) -> {
                        exit(null);
                    });
                }

                desktop.addAppEventListener(
                        (AppReopenedListener) e -> {
                            if (frameList.isEmpty()) {
                                if (!(restoreTabs && loadState(null, null))) {
                                    String u = Util.getHome();
                                    newWindow(u, u, null, null, null, null);
                                }
                            }

                        }
                );

                if (desktop.isSupported(Desktop.Action.APP_OPEN_FILE)) {
                    desktop.setOpenFileHandler((OpenFilesEvent e) -> {

                        for (File file : e.getFiles()) {
                            String f = file.toURI().toString();
                            if (!frameList.isEmpty()) {
                                GeminiFrame gf = frameList.getLast();
                                gf.fetchURL(f, false, null);
                            } else {
                                if (started) {
                                    // started but all windows closed
                                    if (!(restoreTabs && loadState(f, null))) {
                                        newWindow(f, f, null, null, null, null);
                                    }

                                } else {
                                    pendingFile[0] = f;
                                }
                            }
                            break;
                        }

                    });
                }

            }

        }

        // load monospaced font for windows known to correctly align ascii art
        if (SystemInfo.isWindows) {
            Util.loadFont("SourceCodePro-Regular.ttf");
        }
        // load a comprehensive emoji font
        // this is used by default except on macintosh which can display color emojis
        Util.loadFont("NotoEmoji-Regular.ttf");
        welcomeMessage = I18n.t("welcomeLabel") + " " + PROG_NAME;
        try {
            chain.join();
        } catch (CompletionException ex) {
            ex.printStackTrace();
            System.exit(0);
        }
        executor.shutdown();

        HashMap<String, String> map = DB.getAllPrefs();
        useBcTls = map.getOrDefault("usebctls", "false").equals("true");
        if (useBcTls) {
            System.setProperty("jdk.tls.namedGroups", "X25519MLKEM768,SecP256r1MLKEM768,x25519,secp256r1,secp384r1");
            System.setProperty("jdk.tls.client.SignatureSchemes",
                    "mldsa87,mldsa65,mldsa44,"
                    + "ed25519,ed448,"
                    + "ecdsa_secp256r1_sha256,ecdsa_secp384r1_sha384,ecdsa_secp521r1_sha512,"
                    + "rsa_pss_rsae_sha256,rsa_pss_rsae_sha384,rsa_pss_rsae_sha512,"
                    + "rsa_pss_pss_sha256,rsa_pss_pss_sha384,rsa_pss_pss_sha512,"
                    + "rsa_pkcs1_sha256,rsa_pkcs1_sha384,rsa_pkcs1_sha512");

            Security.insertProviderAt(new BouncyCastleJsseProvider(), 1);
        }
        allowVLC = map.getOrDefault("allowvlc", "false").equals("true");
        streamVLC = map.getOrDefault("streamvlc", "false").equals("true");
        bigVis = map.getOrDefault("bigvis", "false").equals("true");
        audioVisualizer = map.getOrDefault("visualizer", "Off");
        inlineImages = map.getOrDefault("inlineimages", "true").equals("true");
        gradientBG = map.getOrDefault("gradiantbg", "false").equals("true");
        useBrowser = map.getOrDefault("browser", "false").equals("true");
        systemFileChooser = map.getOrDefault("systemchooser", "false").equals("true");
        emphasisMarkers = map.getOrDefault("emphasismarkers", "false").equals("true");
        emphasisWarning = map.getOrDefault("emphasiswarning", "true").equals("true");
        restoreTabs = map.getOrDefault("restoretabs", "false").equals("true");
        inlinePrompts = map.getOrDefault("inlineprompts", "true").equals("true");
        httpProxy = map.getOrDefault("httpproxy", null);
        socksProxy = map.getOrDefault("socksproxy", null);
        socksFilter = map.getOrDefault("socksfilter", "false").equals("true");
        gopherProxy = map.getOrDefault("gopherproxy", null);
        geminiProxy = map.getOrDefault("geminiproxy", null);
        playerCommand = map.getOrDefault("playercommand", null);
        hotFolder = map.getOrDefault("hotfolder", null);
        hotButtonType = Integer.parseInt(map.getOrDefault("hotbuttontype", hotFolder == null ? "1" : "0"));

        searchUrl = map.getOrDefault("searchurl", null);
        macUseNoto = map.getOrDefault("macusenoto", "false").equals("true");
        lastFeedRefresh.set(Long.parseLong(map.getOrDefault("lastfeedrefresh", "0")));
        int contentP = Integer.parseInt(map.getOrDefault("contentwidth", "80"));
        GeminiTextPane.contentPercentage = (float) ((float) contentP / 100f);
        GeminiTextPane.wrapPF = map.getOrDefault("linewrappf", "false").equals("true");
        GeminiTextPane.asciiImage = map.getOrDefault("asciipf", "false").equals("true");
        compactTB = map.getOrDefault("compact", "false").equals("true");
        GeminiTextPane.embedPF = map.getOrDefault("embedpf", "true").equals("true");
        GeminiTextPane.showSB = map.getOrDefault("showsb", "false").equals("true");
        GeminiTextPane.shadePF = map.getOrDefault("shadepf", "false").equals("true");
        GeminiFrame.ansiAlert = map.getOrDefault("ansialert", "false").equals("true");
        forceWhite = map.getOrDefault("forcewhite", "false").equals("true");
        pageCache = Long.parseLong(map.getOrDefault("pagecache", "10000000"));
        favIcon = map.getOrDefault("favicon", "false").equals("true");
        dataUrl = map.getOrDefault("dataurl", "true").equals("true");
        linkIcons = map.getOrDefault("linkicons", "false").equals("true");
        scrollSpeed = map.get("scrollspeed");
        smoothScrolling = map.getOrDefault("smoothscrolling", "false").equals("true");
        GeminiFrame.tabPosition = Integer.parseInt(map.getOrDefault("tabpos", "0"));
        bigScrollBar = map.getOrDefault("bigscrollbar", "false").equals("true");
        scrollbarSize = Integer.parseInt(map.getOrDefault("scrollbarsize", "18"));
        GeminiTextPane.dragToScroll = map.getOrDefault("dragscroll", "false").equals("true");
        tabScrolling = map.getOrDefault("tabscroll", "false").equals("true");
        GeminiFrame.proportionalFamily = map.getOrDefault("fontfamily", "SansSerif");
        GeminiFrame.fontSize = Integer.parseInt(map.getOrDefault("fontsize", String.valueOf(GeminiFrame.DEFAULT_FONT_SIZE)));
        GeminiFrame.monoFontSize = Integer.parseInt(map.getOrDefault("monofontsize", String.valueOf(GeminiFrame.DEFAULT_FONT_SIZE)));
        GeminiFrame.saveFont = new Font(DB.getPref("font", "SansSerif"), Font.PLAIN, GeminiFrame.fontSize);
        magickPath = map.getOrDefault("magickpath", null);
        magickExtensions = map.getOrDefault("magickext", null);
        if (magickPath != null && new File(magickPath).exists() && magickExtensions != null) {
            addExtensions(magickExtensions);
        }

        theme = map.get("theme");
        EventQueue.invokeLater(() -> {
            if (isHaiku) {
                UIManager.put("PasswordField.showCapsLock", false);
            }
            UIManager.put("ScrollBar.width", (Alhena.bigScrollBar ? scrollbarSize : 10));
            if (theme != null) {

                Util.setupTheme(Util.mapTheme(theme));
            } else {
                FlatLightLaf.setup();
                theme = "com.formdev.flatlaf.FlatLightLaf";
                DB.insertPref("theme", theme);
            }
            if (args.length == 1 && allowedSchemes.stream().noneMatch(args[0]::startsWith)) {
                try {
                    File file = new File(args[0]);
                    args[0] = file.toURI().toString();
                } catch (Exception e) {
                    // fallback - can't convert 
                }

            }
            if (!(restoreTabs && loadState(pendingFile[0], args))) {
                String u = getStartUrl(pendingFile[0], args);
                newWindow(u, u, null, null, null, null);
            }

        });

        // // turn off blocked thread warnings - this is not a server
        // VertxOptions options = new VertxOptions().setBlockedThreadCheckInterval(Integer.MAX_VALUE);
        // vertx = Vertx.vertx(options);
        startStreamingServer();
        started = true;

        startFeedTimer();

    }

    private static void startFeedTimer() {
        vertx.setPeriodic(TimeUnit.MINUTES.toMillis(2), id -> {
            if (!systemAsleep.get() && (System.currentTimeMillis() - lastFeedRefresh.get() > 3_600_000)) {
                updateFeeds();
            }
        });
    }

    private static void updateFeeds() {

        Thread.ofVirtual().start(() -> {
            try {
                DB.updateFeeds();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
    }

    // only call on EDT
    public static void showMessage(String msg) {
        for (GeminiFrame gf : frameList) {
            if (gf.isActive()) {
                gf.setTmpStatus(msg);
            }
        }
    }

    // only call on EDT
    public static void showToast(String msg) {
        for (GeminiFrame gf : frameList) {
            if (gf.isActive()) {
                Util.showToast(gf, msg);
            }
        }
    }

    private static String getStartUrl(String pendingFile, String[] args) {
        String u = Util.getHome();
        if (pendingFile != null) {
            return pendingFile;
        } else if (args != null && args.length == 1) {
            String f = args[0];
            if (allowedSchemes.stream().noneMatch(f::startsWith)) {
                try {
                    File file = new File(f);
                    f = file.toURI().toString();
                } catch (Exception e) {
                    f = u; // just open the default
                }

            }
            return f;
        } else {
            return u;
        }
    }

    private static boolean loadState(String pendingFile, String[] args) {
        stateLoaded = false;
        boolean done = false;
        GeminiFrame[] gf = {null};
        try (var stream = Files.newDirectoryStream(Path.of(alhenaHome), "framestate_*")) {

            for (Path file : stream) {
                boolean[] first = {true};
                String json = Files.readString(file);
                JsonObject jo = new JsonObject(json);
                JsonArray tabs = jo.getJsonArray("tabs");
                int[] tabCount = {0};
                int selectedTab = jo.getInteger("activeTabIndex");
                int frameCount = frameList.size();
                tabs.forEach(tabObject -> {

                    JsonObject tab = (JsonObject) tabObject;
                    JsonObject splitView = tab.getJsonObject("splitview");
                    boolean[] firstTab = {true};
                    if (splitView != null) {
                        if (first[0]) {
                            first[0] = false;
                            Rectangle windowBounds = new Rectangle(jo.getInteger("winx"), jo.getInteger("winy"), jo.getInteger("winw"), jo.getInteger("winh"));
                            newWindow(null, null, splitView, windowBounds, null, null);
                            gf[0] = frameList.getLast();
                        } else {

                            JsonArray lpages = splitView.getJsonArray("lpages");
                            JsonObject lpage = lpages.getJsonObject(0);
                            gf[0].newTab(lpage.getString("url"), lpage, null, null);
                            gf[0].splitView(null, splitView, splitView.getInteger("orientation"), null, false, null);

                        }
                        tabCount[0]++;
                    } else {
                        int pageIdx = tab.getInteger("activePageIndex");

                        JsonArray pages = tab.getJsonArray("pages");

                        pages.forEach(pageObject -> {

                            JsonObject page = (JsonObject) pageObject;

                            String url = page.getString("url");

                            if (first[0]) {
                                first[0] = false;
                                Rectangle windowBounds = new Rectangle(jo.getInteger("winx"), jo.getInteger("winy"), jo.getInteger("winw"), jo.getInteger("winh"));
                                newWindow(url, url, page, windowBounds, null, null);

                                gf[0] = frameList.getLast();

                            } else if (tabCount[0] == 0) {
                                // add subsequent pages
                                if (CUSTOM_LABELS.contains(url)) {
                                    InfoPageInfo pageInfo = new InfoPageInfo(url, page.getString("content"));
                                    Boolean showing = page.getBoolean("showing");
                                    if (showing == null) {
                                        showing = true;
                                    }
                                    gf[0].showCustomPage(url, false, pageInfo, true, showing, page.getLong("fetchtime"), page.getInteger("pos"), page.getBoolean("nav", false));
                                } else {
                                    gf[0].fetchURL(url, null, false, page, null);
                                }
                            } else {
                                // new tab
                                if (firstTab[0]) {
                                    firstTab[0] = false;
                                    gf[0].newTab(url, page, null, null);

                                } else {
                                    if (CUSTOM_LABELS.contains(url)) {
                                        InfoPageInfo pageInfo = new InfoPageInfo(url, page.getString("content"));
                                        Boolean showing = page.getBoolean("showing");
                                        if (showing == null) {
                                            showing = true;
                                        }
                                        gf[0].showCustomPage(url, false, pageInfo, true, showing, page.getLong("fetchtime"), page.getInteger("pos"), page.getBoolean("nav", false));
                                    } else {
                                        gf[0].fetchURL(url, null, false, page, null);
                                    }
                                }

                            }

                        });
                        int currPageIdx = pages.size() - 1;
                        while (pageIdx < currPageIdx) {
                            gf[0].goBack();
                            currPageIdx--;
                        }
                        tabCount[0]++;
                    }
                });
                if (frameList.size() == frameCount) {
                    // no pages saved
                    Rectangle windowBounds = new Rectangle(jo.getInteger("winx"), jo.getInteger("winy"), jo.getInteger("winw"), jo.getInteger("winh"));
                    String u = getStartUrl(pendingFile, args);

                    newWindow(u, u, null, windowBounds, null, null);
                } else {
                    if (tabCount[0] > 1 && tabCount[0] != selectedTab && gf[0].tabbedPane != null) {
                        int st = selectedTab;
                        GeminiFrame gfFinal = gf[0];
                        String[] a = args;
                        args = null;
                        String pf = pendingFile;
                        pendingFile = null;
                        bg(() -> {
                            gfFinal.tabbedPane.setSelectedIndex(st);
                            gfFinal.visiblePage().textPane.requestFocusInWindow();
                            if (pf != null) {
                                frameList.getLast().fetchURL(pf, false, null);
                            } else if (a != null && a.length == 1) {
                                frameList.getLast().fetchURL(a[0], false, null);
                            }
                        });

                    }
                }
                done = true;
            }
            if (pendingFile != null) {
                frameList.getLast().fetchURL(pendingFile, false, null);
            } else if (args != null && args.length == 1) {
                frameList.getLast().fetchURL(args[0], false, null);
            }
        } catch (IOException io) {
            done = false;
        }
        stateLoaded = true;
        return done;

    }

    private static PopupMenu createPopupMenu() {
        PopupMenu popupMenu = new PopupMenu();

        MenuItem frameItem = new MenuItem(I18n.t("newWindowItem"));
        frameItem.addActionListener(al -> {
            String home = Util.getHome();
            newWindow(home, home, null, null, null, null);
        });

        for (GeminiFrame gf : frameList) {
            MenuItem mi = gf.getMenuItem();
            if (mi == null) {

                mi = new MenuItem(gf.getTitle());
                gf.setMenuItem(mi);
                mi.addActionListener(al -> {
                    gf.toFront();
                });
            }

            popupMenu.add(mi);
        }

        popupMenu.add(frameItem);
        return popupMenu;
    }

    public static void newWindow(String url, String baseUrl, JsonObject page, Rectangle frameBounds,
            String scrollToHeading, LastTabInfo centerComp) {
        GeminiFrame gf = new GeminiFrame(url, baseUrl, page, frameBounds, scrollToHeading, centerComp);
        gf.setLastTabInfo(lastTabInfo);
        lastTabInfo = null;
        frameList.add(gf);
        Taskbar taskbar = getTaskbar();
        if (taskbar != null) {

            if (taskbar.isSupported(Feature.MENU)) {

                taskbar.setMenu(createPopupMenu());
            }
        }
    }

    public static void updateFrames(boolean updateBookmarks, boolean updateWindowsMenu, boolean newTheme, boolean updateToolbar) {

        UIManager.put("ScrollBar.width", (Alhena.bigScrollBar ? scrollbarSize : 10));
        GeminiTextPane.clearLinkIcons();
        if (newTheme) {

            try {
                Class<?> themeClass = Class.forName(theme);
                FlatLaf lafTheme = (FlatLaf) themeClass.getDeclaredConstructor().newInstance();
                FlatLaf.setup(lafTheme);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        // update the image icons in place
        favMap.forEach((s, fi) -> {
            if (s != null && fi != null) {
                FavIconInfo fiInfo = new FavIconInfo(fi.favicon, GeminiTextPane.getFavIcon(fi.favicon()));

                favMap.put(s, fiInfo);
            }
        });
        GeminiFrame.currentThemeId++; // rename - encompasses more than theme...font, etc
        for (GeminiFrame jf : frameList) {
            if (updateBookmarks) {
                jf.updateBookmarks();
            }
            if (updateToolbar) {
                jf.configNavPanel(true);
            }
            if (updateWindowsMenu) {
                jf.updateWindowsMenu();

                jf.forEachPage(page -> {
                    if (smoothScrolling) {
                        page.textPane.setupAdaptiveScrolling();
                    } else {
                        page.textPane.removeAdaptiveScrolling();
                    }
                });

            }
            jf.setTabPos(GeminiFrame.tabPosition);
            jf.recolorIcons();

            jf.forEachPage(page -> {
                page.ignoreStart();
                String key = page.getFavIconKey();
                if (key != null) {
                    page.updateFavIconFont();
                    page.setFavIcon(key, favMap.get(key));
                }
            });
            if (jf.visiblePage().getParent() instanceof SplitPanel sp) {
                sp.getLeftPage().setThemeId(GeminiFrame.currentThemeId);
                sp.getRightPage().setThemeId(GeminiFrame.currentThemeId);
                jf.refreshFromCache(sp.getLeftPage());
                jf.refreshFromCache(sp.getRightPage());
            } else {
                jf.visiblePage().setThemeId(GeminiFrame.currentThemeId);
                jf.refreshFromCache(jf.visiblePage());
            }

            SwingUtilities.updateComponentTreeUI(jf);
            jf.initComboBox(); // combo box loses key listener & mouse listener when theme changes

        }
    }

    public static record CacheInfo(long cacheSize, HashMap<Long, Page> map) {

    }

    public static CacheInfo getPageCache() {
        long[] sz = {0};
        HashMap<Long, Page> map = new HashMap<>();
        for (GeminiFrame gf : frameList) {
            gf.forEachPage(page -> {
                sz[0] += page.textPane.current().currentPage().length();
                map.put(page.getFetchTime(), page);
            });
        }
        return new CacheInfo(sz[0], map);
    }

    public static void exit(GeminiFrame gf) {

        if ((frameList.size() == 1 && !SystemInfo.isMacOS) || gf == null) { // shutting down all windows and exiting

            int i = 0;
            if ((SystemInfo.isMacOS && !restoreTabs) || !SystemInfo.isMacOS) {
                // mac can have state where there are no open windows while running
                // if user quits from that state, any previously saved tabs would be lost
                deleteFrameState();
            }

            for (GeminiFrame jf : frameList) {
                List<Page> showList = jf.getVisiblePages();
                jf.setVisible(false);
                jf.forEachPage(page -> {
                    page.textPane().closePlayers();

                });
                if (restoreTabs) {
                    try {
                        File stateFile = new File(alhenaHome + File.separatorChar + "framestate_" + i + ".json");
                        Files.writeString(stateFile.toPath(), jf.getAppState(showList).encode(), StandardCharsets.UTF_8);
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }
                i++;
            }

            System.exit(0);
        } else {
            gf.forEachPage(page -> {
                page.textPane().closePlayers();
            });

            List<Page> showList = gf.getVisiblePages();
            gf.setVisible(false);

            if (SystemInfo.isMacOS && restoreTabs) {
                deleteFrameState();
                if (frameList.size() == 1) {
                    try {
                        Path stateFile = Paths.get(alhenaHome, "framestate_0.json");
                        Files.writeString(stateFile, gf.getAppState(showList).encode(), StandardCharsets.UTF_8);
                        gf.free(); // macos taskbar holds frame reference
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }

            }

            if (SystemInfo.isMacOS && frameList.size() == 1) {
                // save last tab information 
                lastTabInfo = gf.getLastTabInfo();
                if (lastTabInfo != null) {
                    Component c = lastTabInfo.comp();
                    if (c instanceof Page page) {

                        page.setFrame(null);
                    } else {
                        ((SplitPanel) c).setFrame(null);
                        ((SplitPanel) c).getLeftPage().setFrame(null);
                        ((SplitPanel) c).getRightPage().setFrame(null);
                    }
                }

            }

            frameList.remove(gf);

            gf.dispose();
            MenuItem mi = gf.getMenuItem();

            if (mi != null) { // clear gf reference in taskbar actionListener
                ActionListener[] al = mi.getActionListeners();
                for (ActionListener a : al) {
                    mi.removeActionListener(a);
                }
            }

            Taskbar taskbar = getTaskbar();
            if (taskbar != null) {
                if (taskbar.isSupported(Feature.MENU)) {

                    taskbar.setMenu(createPopupMenu());
                }
            }

        }

    }

    public static LastTabInfo lastTabInfo;

    static private void deleteFrameState() {
        try (var stream = Files.newDirectoryStream(Path.of(alhenaHome), "framestate_*")) {
            for (Path file : stream) {
                Files.delete(file);
            }
        } catch (IOException io) {
            io.printStackTrace();
        }
    }

    static public record FavIconInfo(String favicon, Object icon) {

    }

    // only call from EDT
    public static void processURL(String url, Page p, String redirectUrl, Page cPage, boolean userInput) {

        if (!EventQueue.isDispatchThread()) {

            String finalUrl = url;
            bg(() -> {
                processURL(finalUrl, p, redirectUrl, cPage, userInput);
            });
            return;
        }
        // this method needs to be refactored
        url = url.trim();

        if (url.startsWith("alhena:")) {
            processCommand(url, p);
            return;
        }
        int idx = url.indexOf(":/"); // only one / due to file url
        int qIdx = url.indexOf("?");
        if (idx != -1 && (qIdx == -1 || qIdx > idx)) {

            String lcScheme = url.substring(0, idx).toLowerCase();
            url = lcScheme + url.substring(idx);

            if (allowedSchemes.stream().noneMatch(url::startsWith)) {
                p.textPane.end("## " + I18n.t("protocolMessage") + "\n", false, url, true);
                return;

            }
            if (url.length() == url.indexOf("//") + 2) {
                return;
            }
        } else if (userInput) {
            if (searchUrl != null) {
                // submit to search engine
                if (url.contains(" ")) {
                    url = searchUrl + "?" + Util.uEncode(url);
                } else if (url.contains("/") && !url.startsWith("/")) {
                    url = "gemini://" + url;
                } else if (qIdx != -1 && !url.startsWith("?")) {
                    url = "gemini://" + url;
                } else {
                    url = searchUrl + "?" + Util.uEncode(url);
                }
            } else {
                url = "gemini://" + url;
            }

        }

        // relative link logic mostly duplicated in Util. TODO: combine
        URI prevURI = redirectUrl == null ? p.textPane.getURI() : URI.create(redirectUrl);
        URI checkURI = null;
        try {
            checkURI = new URI(url);
        } catch (URISyntaxException ex) {
            p.frame().setTmpStatus(I18n.t("sanitizingMsg"));
            String msg = ex.getMessage();
            int badCharIdx = ex.getIndex();
            if (badCharIdx != -1) {

                try {
                    url = sanitize(url);
                    checkURI = URI.create(url);
                } catch (IllegalArgumentException e) {
                    msg = e.getMessage();
                }

            }
            if (checkURI == null) {
                p.textPane.end("## " + msg + "\n", false, url, true);
                p.textPane.scrollLeft();
                return;
            }

        }

        // because getHost() can return null for hosts with emoji
        String authority = checkURI.getAuthority();
        String host = authority != null ? authority.split(":")[0] : null;

        if (prevURI != null) {
            if (url.startsWith("//")) {
                url = prevURI.getScheme() + ":" + url;
            } else {

                if (host == null && !"file".equals(checkURI.getScheme())) {

                    if (checkURI.getScheme() == null) {
                        //URI.resolve is removing last segment of path when checkURI is only a query???
                        if (url.startsWith("?")) {
                            // do not preserve prevURI's query if there is one
                            url = prevURI.getScheme() + "://" + prevURI.getHost() + prevURI.getPath() + url;

                        } else {
                            url = prevURI.resolve(checkURI).toString();
                            if (url.endsWith("..")) {
                                url = url.substring(0, url.indexOf(".."));
                            }
                        }
                    } else {
                        //  corner case - no host but there's a scheme - is this legal?
                        // spartan://greatfractal.com/
                        try {
                            url = prevURI.resolve(URI.create(checkURI.getPath())).toString();
                        } catch (Exception ex) {
                            p.textPane.end(I18n.t("invalidAddressMsg") + ": " + url + "\n", true, url, true);
                            return;
                        }
                    }

                }
            }
        }

        if (!url.contains(":/")) {
            p.textPane.end(I18n.t("invalidAddressMsg") + ": " + url + "\n", true, url, true);
            return;
        }

        URI origURI = URI.create(url).normalize();
        String origURL = origURI.toString();
        if (origURI.getPath().isEmpty()) {

            origURL += "/"; // origURL keeps the emoji
            url += "/";
        }

        if (origURL.startsWith("file:/")) {
            if (prevURI != null) {
                // handle relative links in zip, gpub file
                String zUrl = prevURI.toString();
                var matcher = Pattern.compile("\\.(zip|jar|gpub|mbook)/").matcher(zUrl);

                if (matcher.find() && !url.contains(".zip/") && !url.contains(".gpub/") && !url.contains(".mbook/") && !url.contains(".jar/") && url.matches("^file:/+.*")) {
                    String archivePath = zUrl.substring(0, matcher.end() - 1);
                    String candidatePath = url.replaceFirst("^file:/+", "/");

                    if (!candidatePath.equals(archivePath) && !archivePath.endsWith(candidatePath)
                            && !new java.io.File(candidatePath).exists()) {
                        url = (archivePath + candidatePath).replaceAll("/+$", "");
                    }
                }
            }

            if (url.endsWith(".zip") || url.endsWith(".gpub") || url.endsWith(".mbook") || url.endsWith(".jar")) {
                zipToGemtext(url, p, cPage);
            } else if (url.contains(".zip/")) {
                handleZip(url, p, cPage, PublicationType.ZIP);
            } else if (url.contains(".jar/")) {
                handleZip(url, p, cPage, PublicationType.JAR);
            } else if (url.contains(".gpub/")) {
                handleZip(url, p, cPage, PublicationType.GPUB);
            } else if (url.contains(".mbook/")) {
                handleZip(url, p, cPage, PublicationType.MBOOK);
            } else {
                handleFile(origURL, p, cPage);
            }
            return;
        }

        // handle those hosts with emoji (shrimp and whatnot)
        String hostPart = url.split("://")[1].split("/")[0];
        for (char c : hostPart.toCharArray()) { // handle emoji
            if (c > 127) {
                String punycodeHost = IDN.toASCII(hostPart, IDN.ALLOW_UNASSIGNED);
                url = url.replace(hostPart, punycodeHost);
                break;
            }
        }
        URI punyURI = URI.create(url).normalize();

        String punyURIScheme = punyURI.getScheme();
        if (httpProxy == null && punyURIScheme.startsWith("http")) {
            handleHttp(punyURI.toString(), prevURI, p, cPage, 0);
            return;
        }

        if (punyURIScheme.equals("titan") && !punyURI.getPath().endsWith(";edit")) {
            String port = punyURI.getPort() != -1 ? ":" + punyURI.getPort() : "";
            String query = punyURI.getRawQuery() == null ? "" : "?" + punyURI.getRawQuery();
            if (!p.getTitanEdited() && p.getDataFile() == null) {
                File titanFile = null;
                String titanText = null;
                String token;
                TextEditor textEditor = new TextEditor("", true, url);
                Object[] comps = new Object[1];
                comps[0] = textEditor;
                p.frame().titanEditorOpen = true;
                if (inlinePrompts && cPage.willFit(textEditor)) {
                    Promise<Object> editPromise = Promise.promise();
                    SecondaryLoop loop = Toolkit.getDefaultToolkit().getSystemEventQueue().createSecondaryLoop();
                    Object[] resultHolder = new Object[1];
                    editPromise.future().onComplete(ar -> {
                        resultHolder[0] = ar.succeeded() ? ar.result() : null;
                        loop.exit();
                    });

                    cPage.showInputDialog2(I18n.t("editLabelDialog"), comps, null, null, editPromise);
                    loop.enter(); // blocks here, EDT keeps pumping, editor stays interactive

                    p.frame().titanEditorOpen = false;
                    Object res = resultHolder[0];

                    if (res == null) {
                        return;
                    } else {
                        Object rsp = textEditor.getResult();
                        p.setTitanEdited(true);
                        if (rsp instanceof String string) {
                            titanText = string;
                        } else {
                            titanFile = (File) rsp;
                        }
                        token = textEditor.getTokenParam();
                    }
                } else {

                    Object res = Util.inputDialog2(p.frame(), I18n.t("editLabelDialog"), comps, null, true);
                    p.frame().titanEditorOpen = false;
                    if (res == null) {

                        return;
                    } else {
                        Object rsp = textEditor.getResult();
                        p.setTitanEdited(true);
                        if (rsp instanceof String string) {
                            titanText = string;
                        } else {
                            titanFile = (File) rsp;
                        }
                        token = textEditor.getTokenParam();

                    }
                }
                if (titanFile != null) {
                    String mimeType = Util.getMimeType(titanFile.getAbsolutePath());
                    String titanUrl = "titan://" + punyURI.getHost() + port + punyURI.getPath() + token + ";size=" + titanFile.length() + ";mime=" + mimeType + query;
                    p.setDataFile(titanFile);

                    punyURI = URI.create(titanUrl);

                } else if (titanText != null && !titanText.isBlank()) {
                    String mimeType = "text/gemini";
                    String titanUrl = "titan://" + punyURI.getHost() + port + punyURI.getPath() + token + ";size=" + titanText.getBytes().length + ";mime=" + mimeType + query;

                    p.setEditedText(titanText);
                    punyURI = URI.create(titanUrl);

                } else {
                    String mimeType = "text/gemini"; // doesn't matter here? this is a zero length request which should be delete on server
                    String titanUrl = "titan://" + punyURI.getHost() + port + punyURI.getPath() + token + ";size=0;mime=" + mimeType + query;
                    p.setEditedText("");
                    punyURI = URI.create(titanUrl);

                }
            } else if (p.getTitanEdited()) {
                String token = p.getTitanToken();
                if (p.getEditedText() != null) {
                    String text = p.getEditedText();
                    String mimeType = "text/gemini";

                    String titanUrl = "titan://" + punyURI.getHost() + port + punyURI.getPath() + token + ";size=" + text.getBytes().length + ";mime=" + mimeType + query;

                    punyURI = URI.create(titanUrl);
                } else {
                    // ;edit but sending a file
                    String mimeType = Util.getMimeType(p.getDataFile().getAbsolutePath());

                    String titanUrl = "titan://" + punyURI.getHost() + port + punyURI.getPath() + token + ";size=" + p.getDataFile().length() + ";mime=" + mimeType + query;
                    punyURI = URI.create(titanUrl);
                }
            }
        }
        String proxyURL = null;

        if (geminiProxy != null && punyURIScheme.equals("gemini")) {
            proxyURL = punyURI.toString();
            punyURI = URI.create("gemini://" + geminiProxy);

        } else if ((httpProxy != null && punyURIScheme.startsWith("http"))) {

            proxyURL = punyURI.toString();
            punyURI = URI.create("gemini://" + httpProxy);
            punyURIScheme = "gemini";

        } else if (punyURIScheme.equals("gopher")) {
            if (gopherProxy != null) {

                proxyURL = punyURI.toString();
                punyURI = URI.create("gemini://" + gopherProxy);
                punyURIScheme = "gemini";
            } else {

                gopher(punyURI, p, origURL, cPage, gophersList.contains(punyURI.getAuthority()));
                return;
            }
        } else if (punyURIScheme.equals("gophers")) {

            gopher(punyURI, p, origURL, cPage, true);
            return;
        }

        switch (punyURIScheme) {
            case "gemini", "titan" -> {
                if (favIcon && punyURIScheme.equals("gemini")) {
                    String fiAuthority = punyURI.getAuthority();
                    if (favMap.containsKey(fiAuthority)) {
                        FavIconInfo fiInfo = favMap.get(fiAuthority);
                        if (fiInfo != null) {
                            p.setFavIcon(fiAuthority, fiInfo);
                        }
                        gemini(getNetClient(punyURI), punyURI, p, origURL, cPage, proxyURL);
                    } else {
                        if (p.redirectCount == 0) {
                            p.frame().setBusy(true, cPage);
                        }
                        String favUrl = "gemini://" + fiAuthority + "/favicon.txt";
                        URI favUri = URI.create("gemini://" + fiAuthority);
                        getNetClient(favUri);
                        URI finalPunyURI = punyURI;
                        String finalOrigURL = origURL;
                        String finalProxyURL = proxyURL;
                        fetchGeminiPage(favUrl, favUri, 128).onSuccess(content -> {

                            String fi = content.trim();
                            FavIconInfo fiInfo = new FavIconInfo(fi, GeminiTextPane.getFavIcon(fi));

                            favMap.put(fiAuthority, fiInfo);
                            bg(() -> {
                                if (interrupted.get()) {
                                    return;
                                }
                                gemini(getNetClient(finalPunyURI), finalPunyURI, p, finalOrigURL, cPage, finalProxyURL);
                                p.setFavIcon(fiAuthority, fiInfo);
                            });

                        }).onFailure(error -> {
                            bg(() -> {
                                if (interrupted.get()) {
                                    return;
                                }
                                gemini(getNetClient(finalPunyURI), finalPunyURI, p, finalOrigURL, cPage, finalProxyURL);
                            });
                            favMap.put(fiAuthority, null);
                        });
                    }
                } else {
                    gemini(getNetClient(punyURI), punyURI, p, origURL, cPage, proxyURL);
                }

            }
            case "spartan" ->
                spartan(punyURI, p, origURL, cPage);
            default ->
                nex(punyURI, p, origURL, cPage);
        }

    }

    private static boolean isAscii(Buffer buffer) {

        if (buffer.length() == 0) {
            return false;
        }
        for (int i = 0; i < buffer.length(); i++) {
            if ((buffer.getByte(i) & 0xFF) > 127) {
                return false;
            }
        }
        return true;
    }

    private static void spartan(URI uri, Page p, String origURL, Page cPage) {
        if (p.redirectCount == 0) {
            p.frame().setBusy(true, cPage);
        }
        p.setSpartan(true);
        ProxyOptions proxyOptions = getSocksProxy(uri);
        NetClient sClient = proxyOptions == null ? spartanClient : spartanClientSocks;
        if (sClient == null) {

            NetClientOptions options = new NetClientOptions()
                    .setConnectTimeout(15_000)
                    .setSsl(false).setHostnameVerificationAlgorithm("");
            if (proxyOptions != null) {
                options.setProxyOptions(proxyOptions);
            }
            sClient = vertx.createNetClient(options);
            if (proxyOptions == null) {
                spartanClient = sClient;
            } else {
                spartanClientSocks = sClient;
            }

        }
        String host = uri.getHost();

        int[] port = {uri.getPort()};

        if (port[0] == -1) {
            port[0] = 300;
        }
        sClient.connect(port[0], host, connection -> {
            if (connection.succeeded()) {

                System.out.println("connected: " + host);
                StreamSession ss = new StreamSession(connection.result());
                // wrap for the lambda
                boolean[] firstBuffer = {true};
                // if it turns out this is an image request we need to track where it starts
                int[] imageStartIdx = {-1};
                boolean[] isSVG = {false};
                File uploadFile = p.getDataFile();
                String path = uri.getPath();
                boolean[] isSVGExt = {false};
                isSVGExt[0] = path != null && path.toLowerCase().endsWith(".svg");
                if (uploadFile == null) {
                    String query = uri.getQuery();
                    int length = query == null ? 0 : query.length();

                    String urlText = uri.getHost() + " " + (path.isEmpty() ? "/" : path) + " " + length + "\r\n";
                    if (query != null) {
                        urlText += query;
                    }

                    connection.result().write(urlText);
                } else {
                    String urlText = uri.getHost() + " " + (path.isEmpty() ? "/" : path) + " " + uploadFile.length() + "\r\n";
                    connection.result().write(urlText);

                    String fp = p.getDataFile().getAbsolutePath();
                    p.setDataFile(null);
                    streamToSocket(fp, connection.result(), p, origURL);

                }

                Buffer saveBuffer = Buffer.buffer();
                Buffer htmlBuffer = Buffer.buffer();
                boolean[] isHtml = {false};
                boolean[] isMarkdown = {false};
                boolean[] error = {false};
                int[] lineEnd = {0};
                Buffer[] charIncompleteBuffer = {Buffer.buffer()};
                int[] hLength = {0};
                // Handle the response
                connection.result().handler(buffer -> {

                    // we have to make sure we have the entire header before we proceed
                    if (firstBuffer[0]) {

                        saveBuffer.appendBuffer(buffer);
                        char respCode = (char) saveBuffer.getByte(0);

                        if (lineEnd[0] == 0) {
                            int i;
                            for (i = 0; i < saveBuffer.length(); i++) {
                                if (((char) saveBuffer.getByte(i)) == '\n') {
                                    //end of first line
                                    break;
                                }
                            }
                            lineEnd[0] = i;
                        }
                        // get enough of the response to tell if the payload is text
                        // this is for a popular spartan server that sends the wrong mime type for text files
                        // (probably based on their extension rather than content)
                        // Since it often only sends the first response line in the first buffer, we need to wait for more
                        if (respCode == '2' && lineEnd[0] == saveBuffer.length() - 1) {
                            return;
                        }
                        int i = lineEnd[0];

                        firstBuffer[0] = false;

                        switch (respCode) {

                            case '2' -> {
                                if (p.redirectCount > 0) {
                                    p.redirectCount--;
                                }

                                // have to assume there's at least one byte
                                String mime = saveBuffer.getString(2, i - 1);

                                boolean appOct = "application/octet-stream".equals(mime);
                                if (mime.isBlank() || appOct) {
                                    String mimeFromExt = MimeMapping.getMimeTypeForFilename(uri.getPath());
                                    if (mimeFromExt != null) {
                                        mime = mimeFromExt;
                                    } else if (!appOct) {
                                        mime = "text/gemini";

                                    }
                                }

                                boolean isImage = Alhena.imageExtensions.stream().anyMatch(uri.getPath().toLowerCase()::endsWith);
                                if (isImage && !mime.startsWith("image/")) {
                                    mime = "image/jpeg"; // actual image type doesn't matter
                                }

                                if (mime.startsWith("text/gemini")) {

                                    BufferSplit split = splitBuffer(saveBuffer.slice(i + 1, saveBuffer.length()));
                                    bg(() -> {
                                        charIncompleteBuffer[0].appendBuffer(split.complete);

                                        p.textPane.updatePage(charIncompleteBuffer[0].toString(), false, origURL, true);
                                        charIncompleteBuffer[0] = Buffer.buffer(split.incomplete.getBytes());

                                    });
                                } else if (!useBrowser && mime.equals("text/html")) {
                                    final String chunk = saveBuffer.getString(i + 1, saveBuffer.length(), "UTF-8");
                                    if (chunk.length() > 0) {
                                        htmlBuffer.appendString(chunk);
                                    }
                                    isHtml[0] = true;
                                } else if (mime.equals("text/markdown")) {
                                    final String chunk = saveBuffer.getString(i + 1, saveBuffer.length(), "UTF-8");
                                    if (chunk.length() > 0) {
                                        htmlBuffer.appendString(chunk);
                                    }
                                    isHtml[0] = true;
                                    isMarkdown[0] = true;
                                } else if (!isSVGExt[0] && (mime.startsWith("text/") || isAscii(saveBuffer.slice(i + 1, saveBuffer.length())))) {
                                    final String chunk = saveBuffer.getString(i + 1, saveBuffer.length(), "UTF-8");
                                    bg(() -> {
                                        p.textPane.updatePage(chunk, true, origURL, true);
                                    });
                                } else if (inlineImages && (mime.startsWith("image/") || isSVGExt[0])) {
                                    isSVG[0] = mime.contains("svg+xml") || isSVGExt[0];
                                    imageStartIdx[0] = i + 1;
                                    hLength[0] = i + 1;
                                    try {
                                        DB.insertHistory(origURL, null);
                                    } catch (SQLException ex) {
                                        ex.printStackTrace();
                                    }
                                } else if ((allowVLC || playerCommand != null) && (mime.startsWith("audio/") || mime.startsWith("video/"))) {
                                    try {
                                        connection.result().pause();
                                        connection.result().handler(null);
                                        try {
                                            DB.insertHistory(origURL, null);
                                        } catch (SQLException ex) {
                                            ex.printStackTrace();
                                        }
                                        if (streamVLC || (!allowVLC && playerCommand != null)) {
                                            currentMime = mime;
                                            pendingBuffer = buffer;

                                            currentSession = ss;
                                            bg(() -> {
                                                GeminiTextPane tPane = cPage.textPane;
                                                if (tPane.awatingImage()) {
                                                    currentPage = cPage;
                                                    tPane.insertMediaPlayer(null, currentMime, currentSession);
                                                } else {
                                                    currentPage = p;
                                                    cPage.setBusy(false);
                                                    p.textPane.end(" ", false, origURL, true);
                                                    p.textPane.insertMediaPlayer(null, currentMime, currentSession);
                                                }
                                            });
                                        } else {
                                            File af = File.createTempFile("alhena", "media");
                                            af.deleteOnExit();
                                            String finalMime = mime;
                                            Runnable r = () -> {
                                                p.frame().showGlassPane(false);
                                                GeminiTextPane tPane = cPage.textPane;
                                                if (tPane.awatingImage()) {
                                                    tPane.insertMediaPlayer(af.getAbsolutePath(), finalMime, null);
                                                } else {
                                                    cPage.setBusy(false);
                                                    p.textPane.end(" ", false, origURL, true);
                                                    p.textPane.insertMediaPlayer(af.getAbsolutePath(), finalMime, null);
                                                }
                                            };
                                            streamToFile(connection.result(), af, saveBuffer.slice(i + 1, saveBuffer.length()), p, origURL, r, null);
                                        }
                                    } catch (IOException ex) {
                                        ex.printStackTrace();
                                    }

                                } else {
                                    cPage.textPane.resetLastClicked();
                                    File[] file = new File[1];
                                    connection.result().pause();
                                    connection.result().handler(null);

                                    if (p.getDataFile() == null) {

                                        try {

                                            EventQueue.invokeAndWait(() -> {
                                                String fileName = origURL.substring(origURL.lastIndexOf("/") + 1);
                                                file[0] = Util.getFile(p.frame(), fileName, false, "Save File", null, false);

                                            });
                                        } catch (Exception ex) {
                                            ex.printStackTrace();
                                        }

                                        if (file[0] == null) {
                                            // canceled
                                            //textPane.end("# Download canceled", false, origURL, true, r);
                                            connection.result().close();
                                            cPage.setBusy(false);
                                            p.frame().showGlassPane(false);
                                            return;
                                        }
                                    } else {
                                        file[0] = p.getDataFile();
                                    }

                                    streamToFile(connection.result(), file[0], saveBuffer.slice(i + 1, saveBuffer.length()), p, origURL, null, cPage);

                                }
                            }

                            case '3' -> {
                                if (p.redirectCount++ == 6) {
                                    p.redirectCount = 0;
                                    connection.result().close();
                                    bg(() -> {
                                        p.textPane.end("## " + I18n.t("redirectMsg"), false, origURL, true);

                                    });
                                    return;
                                }
                                String redirectPath = saveBuffer.getString(2, i - 1).trim();
                                p.redirectCount++;
                                String prt = port[0] == 300 ? "" : (":" + port[0]);
                                // can redirect return full path?
                                String redirect = "spartan://" + uri.getHost() + prt + redirectPath;
                                p.frame().setTmpStatus(I18n.t("redirectStatusMsg") + " " + redirect);
                                processURL(redirect, p, origURL, cPage, false);
                            }
                            case '4', '5' -> {
                                if (p.redirectCount > 0) {
                                    p.redirectCount--;
                                }
                                String errorMsg = saveBuffer.getString(0, i - 1).trim();

                                bg(() -> {
                                    p.textPane.end("## " + I18n.t("serverResponseMsg") + ": " + errorMsg, false, origURL, true);
                                });
                            }

                            default -> {
                                if (p.redirectCount > 0) {
                                    p.redirectCount--;
                                }
                                connection.result().close();
                                bg(() -> {
                                    p.textPane.end("## " + I18n.t("invalidResponseMsg"), false, origURL, true);

                                });
                                return;

                            }
                        }

                    } else {
                        //p.redirectCount = 0;
                        if (!error[0]) {
                            if (isHtml[0]) {
                                htmlBuffer.appendBuffer(buffer);
                            } else if (imageStartIdx[0] != -1) {
                                cPage.frame().setTmpStatus(Util.bytesDecimal(saveBuffer.length() - hLength[0]));
                                saveBuffer.appendBuffer(buffer);
                            } else {

                                bg(() -> {
                                    BufferSplit split = splitBuffer(buffer);
                                    charIncompleteBuffer[0].appendBuffer(split.complete);
                                    p.textPane.addPage(charIncompleteBuffer[0].toString());
                                    charIncompleteBuffer[0] = Buffer.buffer(split.incomplete.getBytes());

                                });
                            }

                        }
                    }

                });

                connection.result().closeHandler(v -> {
                    ss.markClosed();
                    if (p.redirectCount > 0) {
                        p.redirectCount--;
                    }
                    System.out.println("connection closed");
                    if (imageStartIdx[0] != -1) {

                        bg(() -> {
                            // insert into existing page and not new page created for the call to processUrl
                            // get rid of this - maybe put spawning page in page ref

                            GeminiTextPane tPane = cPage.textPane;

                            boolean useMagick = magickList.stream().anyMatch(uri.getPath().toLowerCase()::endsWith);
                            if (tPane.awatingImage()) {
                                tPane.insertImage(saveBuffer.getBytes(imageStartIdx[0], saveBuffer.length()), false, isSVG[0], useMagick);

                            } else {
                                cPage.setBusy(false);
                                p.textPane.end(" ", false, origURL, true);
                                p.textPane.insertImage(saveBuffer.getBytes(imageStartIdx[0], saveBuffer.length()), false, isSVG[0], useMagick);
                            }
                        });
                    } else {
                        if (p.redirectCount == 0) {
                            if (isHtml[0]) {

                                String content = isMarkdown[0] ? convertHtmlToGemtext(markdownToHtml(htmlBuffer.toString()), null) : convertHtmlToGemtext(htmlBuffer.toString(), null);
                                bg(() -> {
                                    p.textPane.gopherHtml = true;
                                    p.textPane.end(content, false, origURL, true);
                                    p.frame().setBusy(false, cPage);
                                });
                            } else {
                                bg(() -> {
                                    p.textPane.end();
                                    p.frame().setBusy(false, cPage);

                                });
                            }
                        }
                    }

                });
            } else {
                p.redirectCount = 0;

                bg(() -> {
                    p.frame().setBusy(false, cPage);
                    p.textPane.end(new Date() + "\n" + connection.cause().toString() + "\n", true, origURL, true);
                });
                //connection.cause().printStackTrace();
                System.out.println(I18n.t("failedToConnectMsg") + ": " + connection.cause().getMessage());
            }
        });

    }

    private static void nex(URI uri, Page p, String origURL, Page cPage) {

        p.frame().setBusy(true, cPage);

        p.setNex(true);
        ProxyOptions proxyOptions = getSocksProxy(uri);
        NetClient sClient = proxyOptions == null ? spartanClient : spartanClientSocks;
        if (sClient == null) {

            NetClientOptions options = new NetClientOptions()
                    .setConnectTimeout(15_000)
                    .setSsl(false).setHostnameVerificationAlgorithm("");
            if (proxyOptions != null) {
                options.setProxyOptions(proxyOptions);
            }
            sClient = vertx.createNetClient(options);
            if (proxyOptions == null) {
                spartanClient = sClient;
            } else {
                spartanClientSocks = sClient;
            }

        }
        String host = uri.getHost();

        int[] port = {uri.getPort()};

        if (port[0] == -1) {
            port[0] = 1900;
        }
        sClient.connect(port[0], host, connection -> {
            if (connection.succeeded()) {

                System.out.println("connected: " + host);
                StreamSession ss = new StreamSession(connection.result());
                // wrap for the lambda
                boolean[] firstBuffer = {true};
                // if it turns out this is an image request we need to track where it starts
                int[] imageStartIdx = {-1};

                String path = uri.getPath();

                if (inlineImages && imageExtensions.stream().anyMatch(ext -> path.toLowerCase().endsWith(ext))) {
                    imageStartIdx[0] = 0;
                }
                boolean isSVG = path.toLowerCase().endsWith(".svg");

                boolean isText = txtExtensions.stream().anyMatch(ext -> path.toLowerCase().endsWith(ext));
                boolean noExt = path.indexOf('.') == -1;
                String mimeFromExt = MimeMapping.getMimeTypeForFilename(path);
                boolean isMedia = mimeFromExt != null && (mimeFromExt.startsWith("audio") || mimeFromExt.startsWith("video"));
                connection.result().write(path.equals("/") ? "/\n" : path + "\n");

                Buffer saveBuffer = Buffer.buffer();
                boolean[] rcvdData = {false};
                // Handle the response
                connection.result().handler(buffer -> {
                    if (imageStartIdx[0] != -1) {
                        if (!rcvdData[0]) {
                            rcvdData[0] = true;

                            try {
                                DB.insertHistory(origURL, null);
                            } catch (SQLException ex) {
                                ex.printStackTrace();
                            }
                        }
                        saveBuffer.appendBuffer(buffer);
                        cPage.frame().setTmpStatus(Util.bytesDecimal(saveBuffer.length()));
                    } else if (isText || noExt || path.endsWith("/")) {
                        if (firstBuffer[0]) {
                            firstBuffer[0] = false;
                            rcvdData[0] = true;
                            bg(() -> {
                                String content = buffer.toString();
                                if (content.lines().anyMatch(line -> line.length() > 80)) {
                                    p.textPane.setEditorKit(new StyledEditorKit());
                                }
                                p.textPane.updatePage(content, true, origURL, true);
                            });

                        } else {
                            rcvdData[0] = true;
                            bg(() -> {
                                p.textPane.addPage(buffer.toString());
                            });
                        }

                    } else if ((allowVLC || playerCommand != null) && isMedia) {
                        try {
                            connection.result().pause();
                            connection.result().handler(null);
                            try {
                                DB.insertHistory(origURL, null);
                            } catch (SQLException ex) {
                                ex.printStackTrace();
                            }
                            if (streamVLC || (!allowVLC && playerCommand != null)) {
                                rcvdData[0] = true; // mull on this
                                currentMime = mimeFromExt;

                                pendingBuffer = buffer;
                                currentSession = ss;
                                bg(() -> {
                                    GeminiTextPane tPane = cPage.textPane;
                                    if (tPane.awatingImage()) {
                                        currentPage = cPage;
                                        tPane.insertMediaPlayer(null, currentMime, currentSession);
                                    } else {
                                        currentPage = p;
                                        cPage.setBusy(false);
                                        p.textPane.end(" ", false, origURL, true);
                                        p.textPane.insertMediaPlayer(null, currentMime, currentSession);
                                    }
                                });
                            } else {
                                File af = File.createTempFile("alhena", "media");

                                af.deleteOnExit();
                                String finalMime = mimeFromExt;
                                Runnable r = () -> {
                                    p.frame().showGlassPane(false);
                                    cPage.setBusy(false);
                                    GeminiTextPane tPane = cPage.textPane;
                                    if (tPane.awatingImage()) {
                                        tPane.insertMediaPlayer(af.getAbsolutePath(), finalMime, null);
                                    } else {
                                        p.textPane.end(" ", false, origURL, true);
                                        p.textPane.insertMediaPlayer(af.getAbsolutePath(), finalMime, null);
                                    }
                                };
                                streamToFile(connection.result(), af, buffer, p, origURL, r, null);
                            }
                        } catch (IOException ex) {
                            ex.printStackTrace();
                        }

                    } else {
                        cPage.textPane.resetLastClicked();
                        rcvdData[0] = true;
                        File[] file = new File[1];
                        connection.result().pause();
                        connection.result().handler(null);

                        if (p.getDataFile() == null) {

                            try {

                                EventQueue.invokeAndWait(() -> {
                                    String fileName = origURL.substring(origURL.lastIndexOf("/") + 1);
                                    file[0] = Util.getFile(p.frame(), fileName, false, I18n.t("saveFileDialog"), null, false);

                                });
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }

                            if (file[0] == null) {
                                // canceled
                                //textPane.end("# Download canceled", false, origURL, true, r);
                                connection.result().close();
                                cPage.setBusy(false);
                                p.frame().showGlassPane(false);
                                return;
                            }
                        }

                        streamToFile(connection.result(), file[0], buffer, p, origURL, null, cPage);
                    }

                });

                connection.result().closeHandler(v -> {
                    ss.markClosed();
                    System.out.println("connection closed");
                    if (imageStartIdx[0] != -1) {

                        bg(() -> {
                            // insert into existing page and not new page created for the call to processUrl
                            // get rid of this - maybe put spawning page in page ref

                            GeminiTextPane tPane = cPage.textPane;
                            boolean useMagick = magickList.stream().anyMatch(path.toLowerCase()::endsWith);
                            if (tPane.awatingImage()) {
                                tPane.insertImage(saveBuffer.getBytes(imageStartIdx[0], saveBuffer.length()), false, isSVG, useMagick);

                            } else {
                                p.textPane.end(" ", false, origURL, true);
                                p.textPane.insertImage(saveBuffer.getBytes(imageStartIdx[0], saveBuffer.length()), false, isSVG, useMagick);
                            }
                        });
                    } else {
                        if (p.redirectCount == 0) {
                            if (rcvdData[0]) {
                                bg(() -> {
                                    p.textPane.end();
                                    p.frame().setBusy(false, cPage);
                                });
                            } else {
                                bg(() -> {
                                    p.textPane.updatePage("", true, origURL, true);
                                    p.textPane.end();
                                    p.frame().setBusy(false, cPage);

                                });
                            }
                        }
                    }

                });
            } else {

                bg(() -> {
                    p.frame().setBusy(false, cPage);
                    p.textPane.end(new Date() + "\n" + connection.cause().toString() + "\n", true, origURL, true);
                });
                System.out.println(I18n.t("failedToConnectMsg") + ": " + connection.cause().getMessage());

            }
        });

    }

    private static void gopher(URI uri, Page p, final String ogURL, Page cPage, boolean gopherS) {
        String[] oURL = {ogURL};
        p.setGopher(true, gopherS);
        ProxyOptions proxyOptions = getSocksProxy(uri);
        NetClient sClient;
        if (!gopherS) {
            sClient = proxyOptions == null ? spartanClient : spartanClientSocks;
            if (sClient == null) {

                NetClientOptions options = new NetClientOptions()
                        .setConnectTimeout(15_000)
                        .setSsl(false).setHostnameVerificationAlgorithm("");
                if (proxyOptions != null) {
                    options.setProxyOptions(proxyOptions);
                }
                sClient = vertx.createNetClient(options);
                if (proxyOptions == null) {
                    spartanClient = sClient;
                } else {
                    spartanClientSocks = sClient;
                }

            }
        } else {
            sClient = getNetClient(uri);
        }
        String host = uri.getHost();

        int[] port = {uri.getPort()};

        if (port[0] == -1) {
            port[0] = 70;
        }
        String[] gopherPath = {null};
        char[] type = {'1'};
        String path = uri.getPath();
        if (path.equals("/")) {

            gopherPath[0] = "\r\n";
        } else {
            type[0] = path.charAt(1);

            if (path.length() == 2) {
                gopherPath[0] = "\r\n";
            } else {
                gopherPath[0] = path.substring(2) + "\r\n";
            }
        }

        if (uri.getQuery() != null) {
            gopherPath[0] = path.substring(3) + "\t" + uri.getQuery() + "\r\n";
        } else if (type[0] == '7') {
            if (inlinePrompts && cPage.willFitPrompt(I18n.t("gopherDialogText"), false)) {
                Promise<String> inputPromise = Promise.promise();
                java.awt.SecondaryLoop loop = Toolkit.getDefaultToolkit().getSystemEventQueue().createSecondaryLoop();
                String[] result = new String[1];

                inputPromise.future()
                        .onSuccess(input -> {
                            result[0] = input;
                            loop.exit();
                        })
                        .onFailure(err -> {
                            result[0] = null;
                            loop.exit();
                        });

                cPage.showInputPrompt(I18n.t("gopherDialog"), I18n.t("gopherDialogText"), false, null, null, inputPromise);

                loop.enter(); // blocks here on the EDT, but events keep pumping — prompt stays interactive

                String query = result[0];
                if (query == null) {
                    p.frame().setBusy(false, cPage);
                    return;
                } else {
                    //<selector><TAB><search-text><CRLF>
                    gopherPath[0] = path.substring(2) + "\t" + query + "\r\n";
                    oURL[0] += "?" + Util.uEncode(query);
                }
            } else {
                String query = Util.inputDialog(p.frame(), I18n.t("gopherDialog"), I18n.t("gopherDialogText"), false);

                if (query == null) {
                    p.frame().setBusy(false, cPage);
                    return;
                } else {
                    //<selector><TAB><search-text><CRLF>
                    gopherPath[0] = path.substring(2) + "\t" + query + "\r\n";
                    oURL[0] += "?" + Util.uEncode(query);
                }
            }
        }

        String finalUrl = oURL[0];
        p.frame().setBusy(true, cPage);

        sClient.connect(port[0], host, connection -> {
            if (connection.succeeded()) {
                if (gopherS) {
                    String sAuth = uri.getAuthority();
                    if (!gophersList.contains(sAuth)) {
                        gophersList.add(sAuth);
                    }
                    NetSocket socket = connection.result();
                    //StreamSession ss = new StreamSession(socket);
                    NetSocketInternal socketInternal = (NetSocketInternal) socket;
                    Channel channel = socketInternal.channelHandlerContext().channel();

                    channel.pipeline().addAfter("ssl", "ssl-close-detector", new ChannelInboundHandlerAdapter() {
                        @Override
                        public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
                            if (evt instanceof SslCloseCompletionEvent) {
                                socket.close();
                            }
                            super.userEventTriggered(ctx, evt);
                        }
                    });
                }
                System.out.println("connected: " + host);
                StreamSession ss = new StreamSession(connection.result());
                // wrap for the lambda
                boolean[] isImage = {false};
                boolean isSVG = finalUrl.toLowerCase().endsWith(".svg");

                String[] mimeFromExt = {null};
                boolean[] isText = {true};
                boolean[] isMedia = {false};
                boolean[] mediaType = {false};
                if (type[0] == 'I' || type[0] == 'g' || type[0] == 'p') {
                    isImage[0] = true;
                    isText[0] = false;
                } else if (type[0] == '9' || type[0] == 's' || type[0] == '<') {
                    // potential media
                    mediaType[0] = true;
                    mimeFromExt[0] = MimeMapping.getMimeTypeForFilename(finalUrl);

                    isMedia[0] = mimeFromExt[0] != null && (mimeFromExt[0].startsWith("audio") || mimeFromExt[0].startsWith("video"));
                    isText[0] = false;

                    // this commented code will display an .m3u file as text
                    // some external players supposedly support gopher and gophers links but bitreich m3u files do not appear to work
                    // if(finalUrl.endsWith(".m3u")){
                    //     // display m3u - user can at least cut/paste individual gopher urls 
                    //     // tested players can't handle m3u file with gopher urls
                    //     isMedia[0] = false;
                    //     mediaType[0] = false;
                    //     type[0] = '0';
                    //     isText[0] = true;
                    // }
                }

                if (isText[0] && type[0] != '0' && type[0] != '1' && type[0] != '7' && type[0] != 'h') {
                    // download
                    isText[0] = false;
                }

                connection.result().write(gopherPath[0]);

                Buffer saveBuffer = Buffer.buffer();
                boolean[] imgLogged = {false};
                boolean[] firstBuffer = {true};
                connection.result().handler(buffer -> {
                    if (firstBuffer[0] && mediaType[0] && !isMedia[0]) { // isMedia to see if mime already found from extension
                        firstBuffer[0] = false;
                        String mime = detectMediaType(buffer);

                        if (mime != null) {
                            isMedia[0] = true;
                            mimeFromExt[0] = mime;
                        }

                    }
                    if (inlineImages && isImage[0]) {
                        if (!imgLogged[0]) {
                            imgLogged[0] = true;

                            try {
                                String hUrl = finalUrl;
                                if (gopherS) {
                                    hUrl = hUrl.replace("gopher:/", "gophers:/");
                                }
                                DB.insertHistory(hUrl, null);
                            } catch (SQLException ex) {
                                ex.printStackTrace();
                            }
                        }
                        saveBuffer.appendBuffer(buffer);
                        cPage.frame().setTmpStatus(Util.bytesDecimal(saveBuffer.length()));
                    } else if (!isMedia[0] && (isText[0] || path.lastIndexOf('.') == -1)) {

                        saveBuffer.appendBuffer(buffer);

                    } else if ((allowVLC || playerCommand != null) && isMedia[0]) {
                        try {
                            connection.result().pause();
                            connection.result().handler(null);
                            try {
                                String hUrl = finalUrl;
                                if (gopherS) {
                                    hUrl = hUrl.replace("gopher:/", "gophers:/");
                                }
                                DB.insertHistory(hUrl, null);
                            } catch (SQLException ex) {
                                ex.printStackTrace();
                            }
                            if (streamVLC || (!allowVLC && playerCommand != null)) {
                                currentMime = mimeFromExt[0];
                                currentSession = ss;
                                pendingBuffer = buffer;
                                bg(() -> {
                                    GeminiTextPane tPane = cPage.textPane;
                                    if (tPane.awatingImage()) {
                                        currentPage = cPage;
                                        tPane.insertMediaPlayer(null, currentMime, currentSession);
                                    } else {
                                        currentPage = p;
                                        cPage.setBusy(false);
                                        p.textPane.end(" ", false, finalUrl, true);
                                        p.textPane.insertMediaPlayer(null, currentMime, currentSession);
                                    }
                                });
                            } else {
                                File af = File.createTempFile("alhena", "media");
                                af.deleteOnExit();

                                Runnable r = () -> {
                                    p.frame().showGlassPane(false);
                                    cPage.setBusy(false);
                                    GeminiTextPane tPane = cPage.textPane;
                                    if (tPane.awatingImage()) {
                                        tPane.insertMediaPlayer(af.getAbsolutePath(), mimeFromExt[0], null);
                                    } else {
                                        p.textPane.end(" ", false, finalUrl, true);
                                        p.textPane.insertMediaPlayer(af.getAbsolutePath(), mimeFromExt[0], null);
                                    }
                                };
                                streamToFile(connection.result(), af, buffer, p, finalUrl, r, null);
                            }
                        } catch (IOException ex) {
                            ex.printStackTrace();
                        }

                    } else {
                        cPage.textPane.resetLastClicked();
                        File[] file = new File[1];
                        connection.result().pause();
                        connection.result().handler(null);

                        if (p.getDataFile() == null) {

                            try {

                                EventQueue.invokeAndWait(() -> {
                                    String fileName = finalUrl.substring(finalUrl.lastIndexOf("/") + 1);
                                    file[0] = Util.getFile(p.frame(), fileName, false, I18n.t("saveFileDialog"), null, false);

                                });
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }

                            if (file[0] == null) {
                                // canceled
                                connection.result().close();
                                cPage.setBusy(false);
                                p.frame().showGlassPane(false);
                                return;
                            }
                        }

                        streamToFile(connection.result(), file[0], buffer, p, finalUrl, null, cPage);
                    }

                });

                connection.result().closeHandler(v -> {

                    System.out.println("connection closed");
                    ss.markClosed();
                    if (isImage[0]) {

                        bg(() -> {
                            // insert into existing page and not new page created for the call to processUrl
                            // get rid of this - maybe put spawning page in page ref

                            GeminiTextPane tPane = cPage.textPane;
                            boolean useMagick = magickList.stream().anyMatch(finalUrl.toLowerCase()::endsWith);
                            if (tPane.awatingImage()) {
                                tPane.insertImage(saveBuffer.getBytes(0, saveBuffer.length()), false, isSVG, useMagick);

                            } else {
                                p.textPane.end(" ", false, finalUrl, true);
                                p.textPane.insertImage(saveBuffer.getBytes(0, saveBuffer.length()), false, isSVG, useMagick);
                            }
                        });
                    } else {
                        if (p.redirectCount == 0) { // TODO: Investigate (gemini redirects to gopher)
                            //type[0] = '0'; // to see it all
                            if (type[0] == '7') {
                                char c = (char) saveBuffer.getByte(0);
                                if ("0123456789+ghIip".indexOf(c) >= 0) {
                                    type[0] = '1';
                                } else {
                                    type[0] = '0';
                                }
                            }
                            switch (type[0]) {
                                case 'h' -> {
                                    String content = useBrowser ? saveBuffer.toString() : convertHtmlToGemtext(saveBuffer.toString(), null);
                                    bg(() -> {
                                        if (!useBrowser) {
                                            p.setGopher(false, gopherS);
                                            p.textPane.gopherHtml = true;
                                        }
                                        p.textPane.end(content, false, finalUrl, true);
                                        p.frame().setBusy(false, cPage);
                                    });
                                }
                                case '0' ->
                                    bg(() -> {
                                        String content = saveBuffer.toString();
                                        if (content.lines().anyMatch(line -> line.length() > 110)) {
                                            p.textPane.setEditorKit(new StyledEditorKit());
                                        }

                                        p.textPane.end(content, true, finalUrl, true);
                                        p.frame().setBusy(false, cPage);
                                    });
                                case '1' -> {
                                    bg(() -> {
                                        p.textPane.updatePage("", true, finalUrl, true);
                                    }); // change this for menu handling
                                    String text = saveBuffer.toString(StandardCharsets.UTF_8);
                                    for (String line : text.split("\r?\n")) {
                                        if (line.equals(".") || line.isEmpty()) {
                                            continue;
                                        }
                                        char lineType = line.charAt(0);
                                        String[] parts = line.substring(1).split("\t");
                                        if (parts.length >= 4) {
                                            if (lineType == 'i') {
                                                bg(() -> {
                                                    // TODO: look into line feed strategies here for things like "--- section ---", etc
                                                    p.textPane.addPage(parts[0] + "\n");
                                                });
                                            } else if (lineType == 'h' && parts[1].startsWith("URL:")) {
                                                String link = "=> " + parts[1].substring(4);
                                                bg(() -> {
                                                    p.textPane.addPage(link + "\n");
                                                });
                                            } else if (lineType == '3' || lineType == '2') {
                                                bg(() -> {
                                                    p.textPane.addPage(parts[0] + "\n");
                                                });
                                            } else if (lineType == '8') {
                                                bg(() -> {
                                                    String gPort = parts[3].equals("23") ? "" : ":" + parts[3];
                                                    p.textPane.addPage("telnet://" + parts[2] + gPort + "/ " + parts[0] + "\n");
                                                });
                                            } else {
                                                String gPort = parts[3].equals("70") ? "" : ":" + parts[3];
                                                String link = "=> gopher://" + parts[2] + gPort + "/" + lineType + Util.uEncode(parts[1]).replace("%2F", "/") + " " + parts[0];
                                                bg(() -> {
                                                    p.textPane.addPage(link + "\n");
                                                });
                                            }
                                        }
                                    }
                                    bg(() -> {
                                        p.textPane.end();
                                        p.frame().setBusy(false, cPage);

                                    });
                                }
                                default -> {
                                }
                            }
                        }
                    }

                });
            } else {
                //p.redirectCount = 0;

                bg(() -> {
                    p.frame().setBusy(false, cPage);
                    p.textPane.end(new Date() + "\n" + connection.cause().toString() + "\n", true, finalUrl, true);
                });
                //connection.cause().printStackTrace();
                System.out.println(I18n.t("failedToConnectMsg") + ": " + connection.cause().getMessage());
            }
        });

    }

    private static String detectMediaType(Buffer buffer) {
        if (buffer == null || buffer.length() < 2) {
            return null;
        }

        byte[] b = buffer.getBytes(0, Math.min(16, buffer.length()));

        if (b.length >= 3 && b[0] == 0x49 && b[1] == 0x44 && b[2] == 0x33) {
            return "audio/mpeg"; // ID3
        }

        if (b.length >= 2 && b[0] == (byte) 0xFF
                && (b[1] == (byte) 0xFB || b[1] == (byte) 0xF3 || b[1] == (byte) 0xF2)) {
            return "audio/mpeg";
        }

        if (b.length >= 4 && b[0] == 0x4F && b[1] == 0x67 && b[2] == 0x67 && b[3] == 0x53) {
            return "audio/ogg";
        }

        if (b.length >= 4 && b[0] == 0x66 && b[1] == 0x4C && b[2] == 0x61 && b[3] == 0x43) {
            return "audio/flac";
        }

        if (b.length >= 2 && b[0] == (byte) 0xFF && (b[1] == (byte) 0xF1 || b[1] == (byte) 0xF9)) {
            return "audio/aac";
        }

        if (b.length >= 4 && b[0] == 0x52 && b[1] == 0x49 && b[2] == 0x46 && b[3] == 0x46) {
            return "audio/wav";
        }

        if (b.length >= 3 && b[0] == 0x49 && b[1] == 0x43 && b[2] == 0x59) {
            return "audio/icy-stream";
        }

        if (b.length >= 8 && b[4] == 0x66 && b[5] == 0x74 && b[6] == 0x79 && b[7] == 0x70) {
            return "video/mp4";
        }

        if (b.length >= 4 && b[0] == 0x4D && b[1] == 0x54 && b[2] == 0x68 && b[3] == 0x64) {
            return "audio/midi";
        }

        if (b.length >= 4 && b[0] == 0x1A && b[1] == 0x45 && b[2] == (byte) 0xDF && b[3] == (byte) 0xA3) {
            return "video/webm";
        }

        return null;
    }

    private static void streamToSocket(String path, NetSocket socket, Page p, String origURL) {
        vertx.fileSystem().open(path, new OpenOptions().setRead(true), fileResult -> {
            if (fileResult.succeeded()) {
                AsyncFile asyncFile = fileResult.result();
                Pump pump = Pump.pump(asyncFile, socket);
                pump.start();

                // Once the file is fully read, wait for the server response
                asyncFile.endHandler(v -> {
                    asyncFile.close();
                });

                asyncFile.exceptionHandler(err -> {

                    err.printStackTrace();
                    asyncFile.close();
                    socket.close();
                    bg(() -> {
                        p.textPane.end("## " + I18n.t("errorSendingMsg"), false, origURL, true);
                    });

                });
            } else {
                fileResult.cause().printStackTrace();
                socket.close();
                bg(() -> {
                    p.textPane.end("## " + I18n.t("errorOpeningMsg"), false, origURL, true);
                });
                //System.err.println("Failed to open file: " + fileResult.cause().getMessage());
            }
        });
    }

    private static void handleStreamRequest(HttpServerRequest req) {

        if (!"/stream".equals(req.path())) {
            req.response().setStatusCode(404);
            return;
        }
        if (currentSession == null) {
            req.response().setStatusCode(503).end("no active stream");
            return;
        }
        HttpServerResponse resp = req.response().setStatusCode(200).putHeader("Content-Type", currentMime);
        currentSession.setHttpResponse(resp);
        resp.setChunked(true);
        setupStreamPump(currentSession, resp);
        currentSession = null;
        currentMime = null;

    }

    private static void setupStreamPump(StreamSession ss, HttpServerResponse resp) {

        final Page cp = currentPage;

        resp.write(pendingBuffer, handler -> {
            if (handler.succeeded()) {
                ReadStream rs = ss.getNetSocket() == null ? ss.getHttpClientResponse() : ss.getNetSocket();
                CountingWriteStream stream = new CountingWriteStream(resp)
                        .progressHandler(count -> {
                            if (cp.frame().visiblePage() == cp) {

                                cp.frame().setTmpStatus(Util.bytesDecimal(count));
                            }
                        });

                Pump pump = Pump.pump(rs, stream);

                resp.closeHandler(v -> cleanupStream(ss, pump));
                resp.exceptionHandler(e -> cleanupStream(ss, pump));

                pump.start();
                if (ss.getNetSocket() != null) {
                    ss.getNetSocket().resume();
                } else {
                    ss.getHttpClientResponse().resume();
                }
            }
        });
        pendingBuffer = null;
        currentPage = null;

    }

    private static void cleanupStream(StreamSession ss, Pump p) {
        if (p != null) {
            p.stop();
        }
        if (ss != null) {
            if (ss.getHttpClientResponse() != null) {
                ss.getHttpClientResponse().request().connection().close();
            }
            ss.close();
        }

    }

    private static void startStreamingServer() {
        if (streamServer == null) {

            streamServer = vertx.createHttpServer();
            streamServer.requestHandler(Alhena::handleStreamRequest);

            streamServer.listen(0, "127.0.0.1", ar -> {
                if (ar.failed()) {
                    System.out.println("error starting streaming server:\n" + ar.cause());
                } else {
                    streamingPort = ar.result().actualPort();
                }
            });
        }

    }

    private static void gemini(NetClient client, URI uri, Page p, String origURL, Page cPage, String proxyURL) {
        if (p.redirectCount == 0) {
            p.frame().setBusy(true, cPage);
        }

        String host = uri.getHost();

        // TODO: make sure there's no fragment - I think
        int[] port = {uri.getPort()};

        if (port[0] == -1) {
            port[0] = 1965;
        }
        client.connect(port[0], host, connection -> {
            if (connection.succeeded()) {
                NetSocket socket = connection.result();
                StreamSession ss = new StreamSession(socket);
                NetSocketInternal socketInternal = (NetSocketInternal) socket;
                Channel channel = socketInternal.channelHandlerContext().channel();

                // the vger gemini server sends close_notify without immediately closing the connection
                channel.pipeline().addAfter("ssl", "ssl-close-detector", new ChannelInboundHandlerAdapter() {
                    @Override
                    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
                        if (evt instanceof SslCloseCompletionEvent) {
                            socket.close();
                        }
                        super.userEventTriggered(ctx, evt);
                    }
                });

                SSLSession sslSession = connection.result().sslSession();

                p.setConnectInfo(sslSession, isPqcConnection(socket));

                boolean[] titanEdit = {uri.getScheme().equals("titan") && uri.getPath().endsWith(";edit")};
                StringBuilder titanSB = new StringBuilder();
                boolean[] proceed = {true};
                X509Certificate[] cert = new X509Certificate[1];
                try {
                    List<Certificate> certList = connection.result().peerCertificates();
                    cert[0] = (X509Certificate) certList.get(0);
                    p.setCert(cert[0]);
                    CertTest res = verifyFingerPrint(host + ":" + port[0], cert[0]);

                    if (res.msg != null || res.host != null) {
                        try {
                            String resMsg = res.msg == null ? "" : res.msg + "\n";
                            String resHost = res.host == null ? "" : I18n.t("wrongDomainMsg") + ": " + res.cn + "\n";
                            // this blocks vertx event loop
                            EventQueue.invokeAndWait(() -> {
                                Object diagRes = Util.confirmDialog(p.frame(), I18n.t("certIssueDialog"), resMsg + resHost + I18n.t("continueMsg"), JOptionPane.YES_NO_OPTION, null, JOptionPane.WARNING_MESSAGE);
                                if (diagRes instanceof Integer result) {
                                    proceed[0] = result == JOptionPane.YES_OPTION;
                                } else {
                                    proceed[0] = false;
                                }

                            });
                        } catch (InterruptedException | InvocationTargetException ex) {
                            proceed[0] = false;
                        }
                        if (!proceed[0]) {

                            connection.result().close();
                            bg(() -> {
                                p.frame().showGlassPane(false);
                                p.frame().setBusy(false, cPage);
                                p.setBusy(false);
                            });

                            return;
                        } else {
                            cnConfirmedList.add(res.host);
                            saveCert(host + ":" + port[0], (X509Certificate) certList.get(0));
                        }
                    }
                } catch (SSLPeerUnverifiedException ex) {
                    ex.printStackTrace(); // TODO: WHAT TO DO HERE
                }
                System.out.println("connected: " + host);
                // wrap for the lambda
                boolean[] firstBuffer = {true};
                // if it turns out this is an image request we need to track where it starts
                int[] imageStartIdx = {-1};
                boolean[] isSVG = {false};

                String urlText = proxyURL == null ? uri.toString() : proxyURL;
                connection.result().write(urlText + "\r\n");

                if (uri.getScheme().equals("titan") && !uri.getPath().endsWith(";edit")) {
                    p.setTitanToken(null);
                    if (p.getEditedText() != null) {
                        String txt = p.getEditedText();
                        p.setEditedText(null);
                        if (!txt.isEmpty()) {

                            connection.result().write(txt).onFailure(ex -> {
                                connection.result().close();
                                bg(() -> {
                                    p.textPane.end(I18n.t("errorSendingMsg"), false, origURL, true);
                                });
                            });
                        }
                    } else if (p.getDataFile() != null) {
                        String fp = p.getDataFile().getAbsolutePath();
                        p.setDataFile(null);
                        streamToSocket(fp, connection.result(), p, origURL);

                    } else {
                        connection.result().close();
                        bg(() -> {
                            p.textPane.end("## " + I18n.t("nothingToSendMsg"), false, origURL, true);
                        });

                        return;
                    }
                }
                Buffer saveBuffer = Buffer.buffer();
                Buffer htmlBuffer = Buffer.buffer();

                boolean[] error = {false};
                boolean[] isHtml = {false};
                boolean[] isAtom = {false};
                boolean[] isMarkdown = {false};
                int[] hLength = {0};
                Buffer[] charIncompleteBuffer = {Buffer.buffer()};
                // Handle the response
                connection.result().handler(buffer -> {

                    // we have to make sure we have the entire header before we proceed
                    if (firstBuffer[0]) {

                        saveBuffer.appendBuffer(buffer);
                        char respCode = (char) saveBuffer.getByte(0);

                        boolean firstLine = false;
                        int i;
                        for (i = 0; i < saveBuffer.length(); i++) {
                            if (((char) saveBuffer.getByte(i)) == '\n') {
                                //end of first line
                                firstLine = true;
                                break;
                            }
                        }
                        if (!firstLine) {
                            return;
                        }
                        firstBuffer[0] = false;

                        switch (respCode) {
                            case '1' -> {
                                if (p.redirectCount > 0) {
                                    p.redirectCount--;
                                }
                                p.frame().setBusy(false, cPage);
                                String reqMsg = i == 3 ? "" : saveBuffer.getString(3, i - 1);
                                char respType = (char) saveBuffer.getByte(1);
                                bg(() -> {
                                    if (inlinePrompts && cPage.willFitPrompt(reqMsg, respType == '1')) {
                                        Promise<String> inputPromise = Promise.promise();
                                        cPage.showInputPrompt(I18n.t("serverRequestMsg"), reqMsg, respType == '1', null, null, inputPromise);
                                        inputPromise.future().onSuccess(input -> {
                                            if (input != null) {
                                                String nUrl = uri.toString();
                                                int idx = nUrl.indexOf('?');
                                                if (idx != -1) {
                                                    nUrl = nUrl.substring(0, idx);
                                                }

                                                p.setStart();
                                                processURL(nUrl + "?" + Util.uEncode(input), p, null, cPage, false);
                                            } else {
                                                cPage.textPane.resetLastClicked();
                                            }
                                        }).onFailure(err -> {
                                            // user cancelled / navigated away — abort the request
                                            cPage.textPane.resetLastClicked();

                                        });
                                    } else {
                                        String input = Util.inputDialog(p.frame(), I18n.t("serverRequestMsg"), reqMsg, respType == '1');

                                        if (input != null) {
                                            String nUrl = uri.toString();
                                            int idx = nUrl.indexOf('?');
                                            if (idx != -1) {
                                                nUrl = nUrl.substring(0, idx);
                                            }

                                            p.setStart();
                                            processURL(nUrl + "?" + Util.uEncode(input), p, null, cPage, false);
                                        } else {
                                            cPage.textPane.resetLastClicked();
                                        }
                                    }
                                });
                            }
                            case '2' -> {
                                if (p.redirectCount > 0) {
                                    p.redirectCount--;
                                }
                                // have to assume there's at least one byte
                                String mime = saveBuffer.getString(3, i - 1);
                                boolean appOct = "application/octet-stream".equals(mime);
                                if (mime.isBlank() || appOct) {
                                    String mimeFromExt = MimeMapping.getMimeTypeForFilename(uri.getPath());
                                    if (mimeFromExt != null) {
                                        mime = mimeFromExt;
                                    } else if (!appOct) {
                                        mime = "text/gemini";

                                    }
                                }

                                boolean isImage = Alhena.imageExtensions.stream().anyMatch(uri.getPath().toLowerCase()::endsWith);
                                if (isImage && !mime.startsWith("image/")) {
                                    mime = "image/jpeg"; // actual image type doesn't matter
                                }

                                if (mime.startsWith("text/gemini")) {
                                    if (titanEdit[0]) {
                                        titanSB.append(saveBuffer.getString(i + 1, saveBuffer.length(), "UTF-8"));
                                    } else {
                                        BufferSplit split = splitBuffer(saveBuffer.slice(i + 1, saveBuffer.length()));
                                        bg(() -> {

                                            charIncompleteBuffer[0].appendBuffer(split.complete);

                                            p.textPane.updatePage(charIncompleteBuffer[0].toString(), false, origURL, true);
                                            charIncompleteBuffer[0] = Buffer.buffer(split.incomplete.getBytes());

                                        });
                                    }
                                } else if (origURL.endsWith(".xml") || (mime.startsWith("text") && mime.contains("xml") || mime.equals("application/atom+xml"))) {
                                    final String chunk = saveBuffer.getString(i + 1, saveBuffer.length(), "UTF-8");
                                    if (chunk.length() > 0) {
                                        htmlBuffer.appendString(chunk);
                                    }
                                    isHtml[0] = true; // not really re-using the buffer
                                    isAtom[0] = true;
                                } else if (mime.startsWith("text/")) {
                                    final String chunk = saveBuffer.getString(i + 1, saveBuffer.length(), "UTF-8");
                                    if (titanEdit[0]) {
                                        titanSB.append(chunk);
                                    } else if (!useBrowser && mime.equals("text/html")) {
                                        if (chunk.length() > 0) {
                                            htmlBuffer.appendString(chunk);
                                        }
                                        isHtml[0] = true;
                                    } else if (mime.equals("text/markdown")) {
                                        if (chunk.length() > 0) {
                                            htmlBuffer.appendString(chunk);
                                        }
                                        isHtml[0] = true;
                                        isMarkdown[0] = true;
                                    } else {
                                        bg(() -> {
                                            p.textPane.updatePage(chunk, true, origURL, true);
                                        });
                                    }
                                } else if (inlineImages && mime.startsWith("image/")) {
                                    isSVG[0] = mime.contains("svg+xml");
                                    imageStartIdx[0] = i + 1;
                                    hLength[0] = i + 1;
                                    try {
                                        DB.insertHistory(origURL, null);
                                    } catch (SQLException ex) {
                                        ex.printStackTrace();
                                    }
                                } else if ((allowVLC || playerCommand != null) && (mime.startsWith("audio/") || mime.startsWith("video/"))) {
                                    try {
                                        socket.pause();
                                        socket.handler(null);
                                        try {
                                            DB.insertHistory(origURL, null);
                                        } catch (SQLException ex) {
                                            ex.printStackTrace();
                                        }

                                        if (streamVLC || (!allowVLC && playerCommand != null)) {

                                            currentMime = mime;
                                            currentSession = ss;
                                            pendingBuffer = saveBuffer.slice(i + 1, saveBuffer.length());
                                            bg(() -> {
                                                GeminiTextPane tPane = cPage.textPane;
                                                if (tPane.awatingImage()) {
                                                    currentPage = cPage;
                                                    tPane.insertMediaPlayer(null, currentMime, ss);
                                                } else {
                                                    currentPage = p;
                                                    cPage.setBusy(false);
                                                    p.textPane.end(" ", false, origURL, true);
                                                    p.textPane.insertMediaPlayer(null, currentMime, ss);
                                                }
                                            });

                                        } else {
                                            File af = File.createTempFile("alhena", "media");
                                            af.deleteOnExit();
                                            String finalMime = mime;
                                            Runnable r = () -> {
                                                p.frame().showGlassPane(false);
                                                GeminiTextPane tPane = cPage.textPane;
                                                if (tPane.awatingImage()) {
                                                    tPane.insertMediaPlayer(af.getAbsolutePath(), finalMime, null);
                                                } else {
                                                    cPage.setBusy(false);
                                                    p.textPane.end(" ", false, origURL, true);
                                                    p.textPane.insertMediaPlayer(af.getAbsolutePath(), finalMime, null);
                                                }
                                            };
                                            streamToFile(connection.result(), af, saveBuffer.slice(i + 1, saveBuffer.length()), p, origURL, r, null);
                                        }

                                    } catch (IOException ex) {
                                        ex.printStackTrace();
                                    }
                                } else {
                                    cPage.textPane.resetLastClicked();
                                    File[] file = new File[1];
                                    connection.result().handler(null);
                                    connection.result().pause();
                                    if (p.getDataFile() == null) {

                                        try {

                                            EventQueue.invokeAndWait(() -> {
                                                String fileName = origURL.substring(origURL.lastIndexOf("/") + 1);
                                                file[0] = Util.getFile(p.frame(), fileName, false, "Save File", null, false);

                                            });
                                        } catch (Exception ex) {
                                            ex.printStackTrace();
                                        }

                                        if (file[0] == null) {
                                            // canceled
                                            //textPane.end("# Download canceled", false, origURL, true, r);
                                            connection.result().close();
                                            p.frame().showGlassPane(false);
                                            return;
                                        }
                                    } else {
                                        file[0] = p.getDataFile();
                                    }

                                    streamToFile(connection.result(), file[0], saveBuffer.slice(i + 1, saveBuffer.length()), p, origURL, null, cPage);
                                }
                            }

                            case '3' -> {
                                if (p.redirectCount++ == 6) {
                                    p.redirectCount = 0;
                                    connection.result().close();
                                    bg(() -> {
                                        p.textPane.end("## " + I18n.t("redirectMsg"), false, origURL, true);

                                    });
                                    return;
                                }
                                p.setTitanEdited(false);
                                String redirectURI = saveBuffer.getString(3, i - 1).trim();
                                p.frame().setTmpStatus(I18n.t("redirectStatusMsg") + " " + redirectURI);
                                p.textPane.setPreRedirectUrl(origURL);
                                p.redirectCount++;
                                processURL(redirectURI, p, origURL, cPage, false);
                            }
                            case '4', '5' -> {
                                if (p.redirectCount > 0) {
                                    p.redirectCount--;
                                }

                                char respType = (char) saveBuffer.getByte(1);
                                if (!(titanEdit[0] && respCode == '5' && respType == '1')) {

                                    String errorMsg = saveBuffer.getString(0, i - 1).trim();

                                    titanEdit[0] = false;

                                    bg(() -> {
                                        p.textPane.end("## " + I18n.t("serverResponseMsg") + ": " + errorMsg, false, origURL, true);
                                    });
                                }

                            }
                            case '6' -> {
                                if (p.redirectCount > 0) {
                                    p.redirectCount--;
                                }
                                char respType = (char) saveBuffer.getByte(1);
                                if (respType == '0') { // 60 cert required
                                    //SSLSession sslSession = connection.result().sslSession();
                                    if ("TLSv1.2".equals(sslSession.getProtocol())) {
                                        try {
                                            EventQueue.invokeAndWait(() -> {

                                                Object res = Util.confirmDialog(p.frame(), I18n.t("tlsWarningDialog"), I18n.t("tlsWarningDialogMsg"), JOptionPane.YES_NO_OPTION, null, JOptionPane.WARNING_MESSAGE);
                                                if (res instanceof Integer result) {
                                                    proceed[0] = result == JOptionPane.YES_OPTION;
                                                } else {
                                                    proceed[0] = false;
                                                }

                                            });
                                        } catch (InterruptedException | InvocationTargetException ex) {
                                            proceed[0] = false;

                                        }
                                    }
                                    if (!proceed[0]) {

                                        connection.result().close();
                                        bg(() -> {
                                            p.frame().showGlassPane(false);
                                            p.frame().setBusy(false, cPage);

                                        });

                                        return;
                                    }
                                    titanEdit[0] = false;
                                    p.frame().setBusy(false, cPage);
                                    String msg = saveBuffer.getString(3, i - 1).trim();
                                    certRequired(msg, uri, p, cert[0], cPage);
                                } else if (respType == '1' || respType == '2') {
                                    String errorMsg = saveBuffer.getString(0, i - 1).trim();

                                    bg(() -> {
                                        p.textPane.end("## " + I18n.t("serverResponseMsg") + ": " + errorMsg, false, origURL, true);
                                    });
                                }
                            }
                            default -> {
                                if (p.redirectCount > 0) {
                                    p.redirectCount--;
                                }
                                connection.result().close();
                                bg(() -> {
                                    p.textPane.end("## " + I18n.t("invalidResponseMsg"), false, origURL, true);

                                });
                                return;

                            }
                        }

                    } else {
                        //p.redirectCount = 0;
                        if (!error[0]) {
                            if (isHtml[0]) {
                                htmlBuffer.appendBuffer(buffer);
                            } else if (imageStartIdx[0] != -1) {

                                saveBuffer.appendBuffer(buffer);
                                cPage.frame().setTmpStatus(Util.bytesDecimal(saveBuffer.length() - hLength[0]));
                            } else {
                                if (titanEdit[0]) {
                                    p.frame().setBusy(false, cPage);
                                    titanSB.append(buffer.toString());

                                } else {
                                    bg(() -> {
                                        BufferSplit split = splitBuffer(buffer);
                                        charIncompleteBuffer[0].appendBuffer(split.complete);
                                        p.textPane.addPage(charIncompleteBuffer[0].toString());
                                        charIncompleteBuffer[0] = Buffer.buffer(split.incomplete.getBytes());

                                    });
                                }
                            }

                        }
                    }

                });

                connection.result().closeHandler(v -> {
                    ss.markClosed();
                    if (p.redirectCount > 0) {
                        p.redirectCount--;
                    }
                    System.out.println("connection closed");
                    if (imageStartIdx[0] != -1) {

                        bg(() -> {

                            GeminiTextPane tPane = cPage.textPane;
                            boolean useMagick = magickList.stream().anyMatch(uri.getPath().toLowerCase()::endsWith);
                            if (tPane.awatingImage()) {
                                tPane.insertImage(saveBuffer.getBytes(imageStartIdx[0], saveBuffer.length()), false, isSVG[0], useMagick);

                            } else {
                                cPage.setBusy(false);
                                p.textPane.end(" ", false, origURL, true);
                                p.textPane.insertImage(saveBuffer.getBytes(imageStartIdx[0], saveBuffer.length()), false, isSVG[0], useMagick);
                            }
                        });
                    } else {
                        if (p.redirectCount == 0) {

                            bg(() -> {

                                if (isHtml[0]) {
                                    String[] content = {null};
                                    if (isAtom[0]) {
                                        String xml = htmlBuffer.toString();
                                        content[0] = Util.convertAtomXml(xml, uri.getHost());
                                        if (content[0] == null) {
                                            // not an atom feed
                                            bg(() -> {
                                                p.textPane.end(xml, true, origURL, true);
                                            });
                                            return;

                                        }
                                    } else {

                                        if (isMarkdown[0]) {
                                            content[0] = convertHtmlToGemtext(markdownToHtml(htmlBuffer.toString()), null);

                                        } else {
                                            content[0] = convertHtmlToGemtext(htmlBuffer.toString(), null);
                                        }
                                    }

                                    bg(() -> {
                                        p.textPane.gopherHtml = true;
                                        p.textPane.end(content[0], false, origURL, true);
                                    });
                                } else if (titanEdit[0]) {

                                    TextEditor textEditor = new TextEditor(titanSB.toString(), true, origURL);
                                    if (inlinePrompts && cPage.willFit(textEditor)) {
                                        p.frame().setBusy(false, cPage);
                                        Object[] comps = new Object[1];
                                        comps[0] = textEditor;
                                        p.frame().titanEditorOpen = true;

                                        Promise<Object> editPromise = Promise.promise();
                                        editPromise.future().onComplete(ar -> {
                                            p.frame().titanEditorOpen = false;
                                            Object res = ar.succeeded() ? ar.result() : null;
                                            if (res != null) {
                                                p.frame().setBusy(true, cPage);
                                                Object rsp = textEditor.getResult();
                                                p.setTitanEdited(true);
                                                String uriString = uri.toString();
                                                if (rsp instanceof String string) {
                                                    if (!string.isBlank()) {
                                                        p.setEditedText(string);
                                                    } else {
                                                        p.setEditedText("");
                                                    }
                                                } else {
                                                    p.setDataFile((File) rsp);
                                                }
                                                p.setTitanToken(textEditor.getTokenParam());
                                                processURL(uriString.substring(0, uriString.indexOf(";edit")), p, origURL, cPage, false);
                                            } else {
                                                p.frame().setBusy(false, cPage);
                                            }
                                        });

                                        cPage.showInputDialog2(I18n.t("editLabelDialog"), comps, null, null, editPromise);
                                    } else {
                                        //TextEditor textEditor = new TextEditor(titanSB.toString(), true, origURL);
                                        Object[] comps = new Object[1];
                                        comps[0] = textEditor;
                                        p.frame().titanEditorOpen = true;
                                        Object res = Util.inputDialog2(p.frame(), "Edit", comps, null, true);

                                        p.frame().titanEditorOpen = false;
                                        if (res != null) {
                                            Object rsp = textEditor.getResult();
                                            p.setTitanEdited(true);
                                            String uriString = uri.toString();
                                            if (rsp instanceof String string) {
                                                if (!string.isBlank()) {
                                                    p.setEditedText(string);
                                                } else {
                                                    p.setEditedText("");
                                                }
                                            } else {
                                                p.setDataFile((File) rsp);
                                            }
                                            p.setTitanToken(textEditor.getTokenParam());
                                            processURL(uriString.substring(0, uriString.indexOf(";edit")), p, origURL, cPage, false);

                                        } else {
                                            p.frame().setBusy(false, cPage);
                                        }
                                    }

                                } else {
                                    // TODO: charIncompleteBuffer sent to end()????
                                    p.textPane.end();
                                    p.frame().setBusy(false, cPage);
                                }

                            });

                        }
                    }

                });
            } else {
                p.redirectCount = 0;

                bg(() -> {
                    p.frame().setBusy(false, cPage);
                    p.textPane.end(new Date() + "\n" + connection.cause().toString() + "\n", true, origURL, true);
                    String cause = findCauseMessage(connection.cause(), CertificateParsingException.class);
                    if (cause != null) {
                        Util.infoDialog(p.frame(), I18n.t("certErrorDialog"), cause, JOptionPane.ERROR_MESSAGE);
                    } else {
                        cause = findCauseMessage(connection.cause(), SSLHandshakeException.class);

                        if (cause != null) {
                            String msg = I18n.t("sslErrorDialogMsg");
                            Util.infoDialog(p.frame(), I18n.t("sslErrorDialog"), msg, JOptionPane.ERROR_MESSAGE);
                        }
                    }
                });
                connection.cause().printStackTrace();
                System.out.println(I18n.t("failedToConnectMsg") + ": " + connection.cause().getMessage());

            }
        });
    }

    private static String findCauseMessage(Throwable throwable, Class<? extends Throwable> targetType) {
        while (throwable != null) {
            if (targetType.isInstance(throwable)) {
                return throwable.getLocalizedMessage();
            }
            throwable = throwable.getCause();
        }
        return null;
    }

    private static record CertTest(String msg, String host, String cn) {

    }

    public static boolean matchesDomain(String host, String domain) {
        if (domain.startsWith("*.") && host.endsWith(domain.substring(1))) {
            return true; // Wildcard match
        }
        return host.equalsIgnoreCase(domain);
    }

    private static CertTest verifyFingerPrint(String host, X509Certificate cert) {
        String badHost = null;
        String cn = null;
        try {

            if (!cnConfirmedList.contains(host)) {

                cn = cert.getSubjectX500Principal().getName().replaceAll(".*CN=([^,]+).*", "$1");

                String h = host.substring(0, host.indexOf(':'));
                if (!matchesDomain(h, cn)) {

                    Collection<List<?>> sanList = cert.getSubjectAlternativeNames();
                    if (sanList != null) {

                        boolean matched = false;
                        for (List<?> san : sanList) {
                            if ((int) san.get(0) == 2) { // 2 = DNSName
                                String sanDomain = (String) san.get(1);

                                if (h.equalsIgnoreCase(sanDomain) || (sanDomain.startsWith("*.") && h.endsWith(sanDomain.substring(1)))) {
                                    matched = true;
                                    break;
                                }
                            }
                        }

                        if (!matched) {
                            badHost = host;
                        }

                    } else {
                        badHost = host;
                    }
                }
                if (badHost == null) {
                    cnConfirmedList.add(host);
                }

            }

            CertInfo certInfo = DB.getServerCert(host);
            try {
                cert.checkValidity();
            } catch (CertificateExpiredException ex) {

                if (certInfo.lastModified() != null) {
                    java.sql.Timestamp certExpires = new java.sql.Timestamp(cert.getNotAfter().getTime());
                    if (certInfo.lastModified().before(certExpires)) {
                        return new CertTest(I18n.t("serverExpiredMsg"), badHost, cn);
                    }
                } else {
                    return new CertTest(I18n.t("serverExpiredMsg"), badHost, cn);
                }
            } catch (CertificateNotYetValidException cex) {
                return new CertTest(I18n.t("serverInvalidMsg"), badHost, cn);
            }

            MessageDigest md = MessageDigest.getInstance("SHA-256");

            byte[] certBytes = cert.getEncoded();
            byte[] hash = md.digest(certBytes);

            // Convert to hex
            StringBuilder hexSB = new StringBuilder();
            for (byte b : hash) {
                hexSB.append(String.format("%02X", b));
            }

            String fp = hexSB.substring(0, hexSB.length());

            String dbFingerprint = certInfo.fingerPrint();

            java.sql.Timestamp expires = certInfo.expires();

            if (dbFingerprint == null) {

                java.sql.Timestamp ts = new java.sql.Timestamp(cert.getNotAfter().getTime());
                DB.upsertCert(host, fp, ts, null);   // TOFU  
            } else if (!fp.equals(dbFingerprint)) {
                if (expires.after(new Date())) {
                    return new CertTest(I18n.t("certChangedWarning") + "\n\n" + host + "\n" + I18n.t("savedExpirationDate") + " "
                            + expires + "\n" + I18n.t("newExpirationDate") + " " + new java.sql.Timestamp(cert.getNotAfter().getTime()) + "\n", badHost, cn);
                } else {
                    // update record
                    saveCert(host, cert);
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            return new CertTest(I18n.t("unableToValidateMsg"), badHost, cn);
        }

        return new CertTest(null, badHost, cn);
    }

    private static void saveCert(String host, X509Certificate cert) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            byte[] certBytes = cert.getEncoded();
            byte[] hash = md.digest(certBytes);

            // convert to hex
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                hexString.append(String.format("%02X", b));
            }

            String fp = hexString.substring(0, hexString.length());
            java.sql.Timestamp ts = new java.sql.Timestamp(cert.getNotAfter().getTime());
            DB.upsertCert(host, fp, ts, null);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private static void streamToFile(NetSocket socket, File outFile, Buffer buffer, Page p, String url, Runnable runOnDone, Page cPage) {
        vertx.fileSystem().open(outFile.getAbsolutePath(), new OpenOptions().setWrite(true).setCreate(true).setTruncateExisting(true), fileRes -> {
            if (fileRes.succeeded()) {
                AsyncFile file = fileRes.result();

                file.write(buffer);

                boolean[] done = {false};
                Runnable r = () -> {
                    if (!done[0]) {
                        System.out.println("connection closed");
                        done[0] = true;
                        file.close(s -> {
                            if (s.succeeded()) {
                                bg(() -> {
                                    if (runOnDone == null) {
                                        try {
                                            DB.insertHistory(url, null);
                                        } catch (SQLException ex) {
                                            ex.printStackTrace();
                                        }
                                        p.frame().showGlassPane(false);
                                        if (p.getDataFile() == null) {
                                            String message = MessageFormat.format(I18n.t("fileSavedDialogMsg"), outFile.getName());
                                            Util.infoDialog(p.frame(), I18n.t("fileSavedDialog"), message);
                                            if (cPage != null) {
                                                cPage.setBusy(false);
                                            }
                                        } else {
                                            // restore downloaded file
                                            Util.importData(p.frame(), outFile, true, true);
                                        }

                                    } else {
                                        runOnDone.run();
                                    }
                                });
                            } else {
                                // unlikely but provide visibility
                                s.cause().printStackTrace();
                            }
                        });
                    }
                };

                socket.endHandler(v -> {
                    r.run();
                });
                // Close file when socket closes
                socket.closeHandler(v -> {
                    r.run();

                });
                CountingWriteStream stream = new CountingWriteStream(file)
                        .progressHandler(count -> {
                            p.frame().setTmpStatus(Util.bytesDecimal(count));
                        });
                // socket.handler(null);
                socket.resume();
                // Use Pump to stream to file
                Pump pump = Pump.pump(socket, stream);
                pump.start();

            } else {
                bg(() -> {
                    p.textPane.end("# " + I18n.t("fileOpenFailedMsg") + ": " + outFile, false, url, true);
                });

                fileRes.cause().printStackTrace();

            }
        });
    }

    private static void bg(Runnable r) {
        EventQueue.invokeLater(() -> {
            r.run();
        });
    }

    public static void closeNetClient(ClientCertInfo cci) {
        NetClient nc = certMap.get(cci.id());
        if (nc != null) {
            nc.close();
            certMap.remove(cci.id());
        }
    }

    // need to reset if sock5 setting changed changed for domain
    public static void closeNetClientByDomain(String domain) {

        Integer id = certMapByDomain.remove(domain);
        if (id != null) {
            NetClient nc = certMap.get(id);
            nc.close();
            certMap.remove(id);
        }
    }

    public static NetClient getNetClient(URI uri) {
        NetClient res = null;
        try {
            ClientCertInfo cci = DB.getClientCert(uri);

            if (cci == null) {
                ProxyOptions proxyOptions = getSocksProxy(uri);
                int genId = proxyOptions == null ? -1 : -2; // -2 for SOCKS5 connection
                if (!certMap.containsKey(genId)) { // default connection

                    NetClientOptions options = new NetClientOptions()
                            .setConnectTimeout(15_000)
                            .setSslHandshakeTimeout(15)
                            .setReadIdleTimeout(15)
                            .setSsl(true) // Gemini uses TLS   
                            .setTrustAll(true)
                            .setHostnameVerificationAlgorithm("");
                    if (proxyOptions != null) {
                        options.setProxyOptions(proxyOptions);
                    }
                    certMap.put(genId, vertx.createNetClient(options));
                }
                res = certMap.get(genId); // default shared NetClient for connections without client certs
            } else {
                // TODO: check server cert in cacerts for validity????
                if (!certMap.containsKey(cci.id())) {
                    ProxyOptions proxyOptions = getSocksProxy(uri);
                    NetClientOptions options = new NetClientOptions()
                            .setSsl(true) // gemini uses TLS
                            .setTrustAll(true) // gemini self-signed certs
                            .setSslHandshakeTimeout(30)
                            .setHostnameVerificationAlgorithm("")
                            .setSslEngineOptions(new JdkSSLEngineOptions() {
                                @Override
                                public SslContextFactory sslContextFactory() {
                                    return () -> {
                                        try {
                                            return new JdkSslContext(
                                                    createSSLContext(cci),
                                                    true,
                                                    null,
                                                    IdentityCipherSuiteFilter.INSTANCE,
                                                    ApplicationProtocolConfig.DISABLED,
                                                    io.netty.handler.ssl.ClientAuth.NONE,
                                                    null,
                                                    false);
                                        } catch (Exception ex) {

                                            ex.printStackTrace();
                                            return null;
                                        }
                                    };
                                }
                            });
                    if (proxyOptions != null) {
                        options.setProxyOptions(proxyOptions);
                    }
                    certMap.put(cci.id(), vertx.createNetClient(options));
                    certMapByDomain.put(uri.getHost(), cci.id());

                }
                res = certMap.get(cci.id()); // NetClient with cert
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return res;
    }

    private static void createClientCert(URI uri, String cn, String signatureAlgorithm) {
        try {
            X509Certificate cert;
            PrivateKey privateKey;
            KeyPairGenerator keyGen;

            switch (signatureAlgorithm) {
                case "Ed25519":
                    keyGen = KeyPairGenerator.getInstance("Ed25519", "BC");
                    // No keyGen.initialize() needed
                    break;
                case "SHA256withRSA":
                    keyGen = KeyPairGenerator.getInstance("RSA", "BC");
                    keyGen.initialize(2048, new SecureRandom());
                    break;
                case "ML-DSA-65":
                    keyGen = KeyPairGenerator.getInstance("ML-DSA", "BC");
                    keyGen.initialize(MLDSAParameterSpec.ml_dsa_65, new SecureRandom());
                    break;
                case "EC":
                default:
                    keyGen = KeyPairGenerator.getInstance("EC", "BC");
                    keyGen.initialize(new ECGenParameterSpec("secp256r1"), new SecureRandom());
                    break;
            }

            KeyPair keyPair = keyGen.generateKeyPair();
            privateKey = keyPair.getPrivate();
            // create a self-signed certificate
            cert = generateSelfSignedCertificate(keyPair, cn, signatureAlgorithm);

            String privateKeyPem = "-----BEGIN PRIVATE KEY-----\n"
                    + Base64.getMimeEncoder(64, "\n".getBytes()).encodeToString(privateKey.getEncoded())
                    + "\n-----END PRIVATE KEY-----";

            String certPem = "-----BEGIN CERTIFICATE-----\n"
                    + Base64.getMimeEncoder(64, "\n".getBytes()).encodeToString(cert.getEncoded())
                    + "\n-----END CERTIFICATE-----";

            String url = uri.getHost() + ":" + Util.getPort(uri) + uri.getPath();
            ClientCertInfo existingCert = DB.getClientCertInfo(url);
            if (existingCert != null) {
                DB.toggleCert(existingCert.id(), false, url, false);
            }
            //DB.toggleCert(ci.id(), false, prunedUrl, false);
            DB.insertClientCert(url, certPem, privateKeyPem, true, null);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    private enum SigOption {
        A("ECDSA (P-256)", "SHA256withECDSA"),
        B("Ed25519", "Ed25519"),
        C("RSA (2048 bit)", "SHA256withRSA"),
        D("ML-DSA (PQC)", "ML-DSA-65");

        private final String label;
        private final String value;

        SigOption(String label, String value) {
            this.label = label;
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    public static boolean certRequired(String msg, URI uri, Page p, X509Certificate cert, Page cPage) {

        String reqURL = uri.toString();
        String serverMsg = msg == null ? "" : MessageFormat.format(I18n.t("certReqServerMsg"), msg) + "\n";

        BooleanSupplier bs = () -> {
            JTextField cnField = new JTextField(PROG_NAME);

            cnField.addMouseListener(new ContextMenuMouseListener());
            JRadioButton dcButton = new JRadioButton(I18n.t("domainCertRadio"));
            dcButton.setSelected(true);
            JRadioButton pcButton = new JRadioButton(I18n.t("pageCertRadio"));
            ButtonGroup bg = new ButtonGroup();
            bg.add(dcButton);
            bg.add(pcButton);

            SigOption[] sigs = SigOption.values();
            if (!useBcTls) {
                sigs = Arrays.copyOf(sigs, sigs.length - 1);
            }
            JComboBox<SigOption> comboBox = new JComboBox<>(sigs);

            comboBox.setSelectedIndex(0);
            JPanel sigPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            Object[] comps = new Object[6];
            String uriText = Util.truncate(uri.toString(), 70);
            String sMsg = MessageFormat.format(I18n.t("certReqDialogServerMsg"), uriText);
            sigPanel.add(new JLabel("Signature:"));
            sigPanel.add(comboBox);
            comps[0] = serverMsg + sMsg;
            comps[1] = cnField;
            comps[2] = new JLabel(" ");
            comps[3] = dcButton;
            comps[4] = pcButton;
            comps[5] = sigPanel;
            Object[] options = {I18n.t("okLabel"), I18n.t("cancelLabel")};
            if (msg != null) {
                Object[] newOptions = {I18n.t("okLabel"), I18n.t("cancelLabel"), I18n.t("importPEMLabel")};
                options = newOptions;
            }

            Object cn = Util.inputDialog2(p.frame(), I18n.t("certReqDialog"), comps, options, false);

            if (I18n.t("okLabel").equals(cn)) {
                SigOption sigOption = (SigOption) comboBox.getSelectedItem();
                String cnString = cnField.getText();
                cnString = cnString.isEmpty() ? PROG_NAME : cnString;

                if (dcButton.isSelected()) {
                    URI newURI = URI.create(uri.getScheme() + "://" + uri.getHost() + ":" + Util.getPort(uri) + "/");

                    createClientCert(newURI, cnString, sigOption.getValue());

                } else {
                    createClientCert(uri, cnString, sigOption.getValue());

                }
                if (msg != null) { // from type 60
                    processURL(reqURL, p, null, cPage, false);

                    p.frame().setBusy(false, cPage);

                }
                return true;

            } else if (I18n.t("importPEMLabel").equals(cn)) { // never happen when msg == null
                if (dcButton.isSelected()) {
                    URI newURI = URI.create(uri.getScheme() + "://" + uri.getHost() + ":" + Util.getPort(uri) + "/");
                    p.frame().importPem(newURI, null);

                } else {
                    p.frame().importPem(uri, null);

                }
                processURL(reqURL, p, null, cPage, false);
                // if opening page in a new tab, need to set busy false on original page
                if (p.getParent() instanceof JTabbedPane) {

                    cPage.setBusy(false);
                }
                //p.frame().importPem(uri, null);
            }
            return false;

        };

        if (EventQueue.isDispatchThread()) {
            return bs.getAsBoolean();

        } else {
            bg(() -> {
                bs.getAsBoolean();
            });
        }
        return false; // value doesn't matter when called from type 60 (sent to bg())
    }

    private static String calculateFingerprint(X509Certificate cert) throws NoSuchAlgorithmException, CertificateEncodingException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] digest = md.digest(cert.getEncoded());
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            sb.append(String.format("%02X:", b));
        }
        return sb.substring(0, sb.length()); // Remove trailing colon
        //return sb.toString();

    }

    private static SSLContext createSSLContext(ClientCertInfo certInfo) throws Exception {
        X509Certificate cert = (X509Certificate) loadCertificate(certInfo.cert());
        PrivateKey privateKey = loadPrivateKey(certInfo.privateKey());

        KeyStore keyStore;
        KeyManagerFactory kmf;
        if (useBcTls) {
            keyStore = KeyStore.getInstance("PKCS12", "BC");
            kmf = KeyManagerFactory.getInstance("PKIX", "BCJSSE");
        } else {
            keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            kmf = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        }
        keyStore.load(null, null);
        keyStore.setKeyEntry("client-cert", privateKey, "password".toCharArray(),
                new java.security.cert.Certificate[]{cert});

        kmf.init(keyStore, "password".toCharArray());

        TrustManager[] blindTrustManagers = new TrustManager[]{
            new X509ExtendedTrustManager() {
                @Override
                public void checkClientTrusted(X509Certificate[] chain, String authType) {
                }

                @Override
                public void checkServerTrusted(X509Certificate[] chain, String authType) {
                    // DO NOT throw any exceptions here. 
                    // let both expired and untrusted certificates finish the handshake
                }

                @Override
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }

                @Override
                public void checkClientTrusted(X509Certificate[] chain, String authType, Socket socket) {
                }

                @Override
                public void checkServerTrusted(X509Certificate[] chain, String authType, Socket socket) {
                }

                @Override
                public void checkClientTrusted(X509Certificate[] chain, String authType, SSLEngine engine) {
                }

                @Override
                public void checkServerTrusted(X509Certificate[] chain, String authType, SSLEngine engine) {
                }
            }
        };

        SSLContext sslContext = useBcTls
                ? SSLContext.getInstance("TLS", "BCJSSE")
                : SSLContext.getInstance("TLS");

        sslContext.init(kmf.getKeyManagers(), blindTrustManagers, new SecureRandom());
        return sslContext;
    }

    public enum Pq {
        YES, NO, UNKNOWN
    }

    public record PqcInfo(Pq keyExchange, Pq certificate) {}

    public static PqcInfo isPqcConnection(NetSocket socket) {
        if (!useBcTls) {
            return new PqcInfo(Pq.UNKNOWN, Pq.UNKNOWN);
        }
        // check post-quantum key exchange (X25519MLKEM768, etc)
        Pq pqKey = Pq.NO;
        String group = getNegotiatedGroup(socket).toUpperCase(Locale.ROOT);
        if (group.contains("MLKEM") || group.contains("KYBER")) {
            pqKey = Pq.YES;
        } else if (group.equals("UNKNOWN")) {
            pqKey = Pq.UNKNOWN;
        }

        // check post-quantum server certificate
        Pq pqCert = Pq.UNKNOWN;
        try {
            SSLSession session = socket.sslSession();
            if (session != null) {
                Certificate[] certs = session.getPeerCertificates();
                if (certs != null && certs.length > 0 && certs[0] instanceof X509Certificate x509) {
                    //String alg = x509.getPublicKey().getAlgorithm().toUpperCase();
                    String alg = x509.getPublicKey().getAlgorithm().toUpperCase(Locale.ROOT);
                    if (alg.contains("ML-DSA") || alg.contains("SLH-DSA") || alg.contains("DILITHIUM")) {
                        //return true;
                        pqCert = Pq.YES;
                    } else {
                        pqCert = Pq.NO;
                    }
                }
            }
        } catch (Exception ignored) {

        }
        return new PqcInfo(pqKey, pqCert);
        //return false;
    }

    // only used by sync server upload - consolidate at some point
    public static void createKeyPair(String host, String cn) throws Exception {
        // generate a key pair
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048);
        KeyPair keyPair = keyGen.generateKeyPair();
        PrivateKey privateKey = keyPair.getPrivate();
        // create a self-signed certificate
        X509Certificate cert = generateSelfSignedCertificate(keyPair, cn, "SHA256withRSA");

        String privateKeyPem = "-----BEGIN PRIVATE KEY-----\n"
                + Base64.getMimeEncoder(64, "\n".getBytes()).encodeToString(privateKey.getEncoded())
                + "\n-----END PRIVATE KEY-----";

        String certPem = "-----BEGIN CERTIFICATE-----\n"
                + Base64.getMimeEncoder(64, "\n".getBytes()).encodeToString(cert.getEncoded())
                + "\n-----END CERTIFICATE-----";

        DB.insertClientCert(host, certPem, privateKeyPem, true, null);
    }

    private static X509Certificate generateSelfSignedCertificate(KeyPair keyPair, String cn, String signatureAlgorithm) throws Exception {
        X500Name subject = new X500Name("CN=" + cn);
        BigInteger serial = BigInteger.valueOf(System.currentTimeMillis());
        Date notBefore = new Date();
        Date notAfter = new Date(notBefore.getTime() + ((365L * 24 * 60 * 60 * 1000) * 10)); // 10 year validity

        // build the certificate
        JcaX509v3CertificateBuilder certBuilder = new JcaX509v3CertificateBuilder(
                subject, serial, notBefore, notAfter, subject, keyPair.getPublic());

        ContentSigner signer = new JcaContentSignerBuilder(signatureAlgorithm)
                .setProvider("BC")
                .build(keyPair.getPrivate());

        X509CertificateHolder certHolder = certBuilder.build(signer);

        // convert to X509Certificate
        //return new JcaX509CertificateConverter().setProvider("BC").getCertificate(certHolder);
        return new JcaX509CertificateConverter().getCertificate(certHolder);
    }

    public static PrivateKey loadPrivateKey(String pemString) throws Exception {
        try (PEMParser pemParser = new PEMParser(new StringReader(pemString))) {
            Object obj = pemParser.readObject();
            JcaPEMKeyConverter converter;
            if (useBcTls) {
                converter = new JcaPEMKeyConverter().setProvider("BC");
            } else {
                converter = new JcaPEMKeyConverter(); // use default 
            }
            if (obj instanceof PEMKeyPair keyPair) {
                return converter.getPrivateKey(keyPair.getPrivateKeyInfo()); // PKCS#1
            } else if (obj instanceof PrivateKeyInfo privKeyInfo) {
                return converter.getPrivateKey(privKeyInfo); // PKCS#8
            } else {
                throw new IllegalArgumentException("Unsupported key format: " + (obj != null ? obj.getClass() : "null"));
            }
        }
    }

    public static Certificate loadCertificate(String cert) throws Exception {

        CertificateFactory cf = useBcTls ? CertificateFactory.getInstance("X.509", "BC") : CertificateFactory.getInstance("X.509");
        InputStream is = new ByteArrayInputStream(cert.getBytes());
        return cf.generateCertificate(is);
    }

    // this routine is pretty basic right now - some opportunity here
    private static String convertHtmlToGemtext(String html, String host) {
        StringBuilder gemtext = new StringBuilder();

        Document doc = Jsoup.parse(html);

        Elements hiddenElems = doc.select(
                "[hidden], [aria-hidden=true], template, "
                + "*[style*=display:none], *[style*=visibility:hidden]"
        );
        hiddenElems.remove();

        for (Element element : doc.body().children()) {

            gemtext.append(processElement(element, host));

        }

        return gemtext.toString();
    }

    private static String processElement(Element element, String host) {

        String tagName = element.tagName();

        return switch (tagName) {
            case "table" -> {

                if (containsNestedTable(element)) {
                    // fallback to old behavior: treat table like a stack of rows
                    StringBuilder sb = new StringBuilder();
                    if (tagName.equals("tr")) {
                        sb.append("-".repeat(100) + "\n");
                    }

                    element.children().stream().forEach(child -> {
                        String line = processElement(child, host);

                        if (!line.isBlank()) {
                            sb.append(line.trim()).append("\n\n");
                        }
                    });
                    yield sb.toString();
                } else {
                    TableResult result = processTable(element, host);
                    StringBuilder sb = new StringBuilder(result.asciiTable);
                    if (result.links.size() > 0) {
                        sb.append(I18n.t("tableLinksTxt")).append("\n");
                    }
                    for (String link : result.links) {
                        sb.append(link).append("\n");
                    }
                    if (result.links.size() > 0) {
                        sb.append("\u200B\n");
                    }
                    yield sb.toString() + "\n\n";
                }
            }

            case "div" -> {
                StringBuilder gt = new StringBuilder();
                element.children().stream().forEach(child -> {
                    String line = processElement(child, host);
                    if (!child.tagName().equals("p")) {
                        line = line.trim();
                    }
                    if (!line.isBlank()) {
                        String end = !line.endsWith("\n") ? "\n" : "";
                        gt.append(line).append(end);
                    }
                });
                yield gt.toString() + "\n";
            }
            case "h1", "h2", "h3" -> {

                yield "#".repeat(tagName.charAt(1) - '0') + " " + element.text() + "\n\n";
            }
            case "h4", "h5", "h6" -> {

                yield "### " + element.text() + "\n\n";
            }
            case "img" -> {
                String src = element.attr("src");
                String alt = element.attr("alt");
                src = resolve(src, host);
                yield "=> " + src + " " + alt;

            }
            case "video" -> {
                // Try to get a <source> element inside the <video>
                Element source = element.selectFirst("source");

                if (source != null) {
                    String src = source.attr("src").trim();
                    if (!src.isEmpty()) {
                        src = resolve(src, host);
                        yield "=> " + src + " [video]\n";
                    }
                }

                // Fallback: if there's no <source>, try the video[src] directly
                String directSrc = element.attr("src").trim();
                if (!directSrc.isEmpty()) {
                    directSrc = resolve(directSrc, host);
                    yield "=> " + directSrc + " [video]\n";
                }

                // If absolutely nothing usable, skip with empty string
                yield "";
            }

            case "audio" -> {
                Element source = element.selectFirst("source");

                if (source != null) {
                    String src = source.attr("src").trim();
                    if (!src.isEmpty()) {
                        src = resolve(src, host);
                        yield "=> " + src + " [audio]\n";
                    }
                }

                // Fallback: <audio src="...">
                String direct = element.attr("src").trim();
                if (!direct.isEmpty()) {
                    direct = resolve(direct, host);
                    yield "=> " + direct + " [audio]\n";
                }

                yield "";
            }
            case "center", "b" -> {
                StringBuilder sb = new StringBuilder();

                boolean match = processBlock(sb, element, host, element.text());
                if (!match) {
                    sb.insert(0, element.ownText() + "\n");
                }
                yield sb.toString() + "\n";

            }

            case "p" -> {
                StringBuilder sb = new StringBuilder();

                boolean match = processBlock(sb, element, host, element.text());
                if (!match) {
                    sb.insert(0, element.text() + "\n");
                }
                yield sb.toString() + "\n";

            }
            case "pre" -> {

                StringBuilder sb = new StringBuilder();
                sb.append("```\n");
                sb.append(element.text()).append("\n");
                sb.append("```\n");
                yield sb.toString();

            }
            case "a" -> {
                String href = element.attr("href");
                String origHref = href;

                boolean hasUsableHref = !(href.isBlank() || href.startsWith("#") || href.startsWith("javascript"));
                Element img = element.selectFirst("img");

                // image-only link - emit the image itself, plus the page link
                if (img != null && element.text().isBlank()) {
                    StringBuilder sb = new StringBuilder();
                    String src = bestImageSrc(img, host);
                    String alt = img.attr("alt").trim();
                    if (!src.isEmpty()) {
                        sb.append("=> ").append(src).append(" ")
                                .append(alt.isEmpty() ? "[image]" : alt).append("\n");
                    }
                    if (hasUsableHref) {
                        int h = href.indexOf('#');
                        String pageHref = (h != -1) ? href.substring(0, h) : href;
                        sb.append("=> ").append(resolve(pageHref, host)).append(" ")
                                .append(I18n.t("htmlLinkLabel")).append("\n");
                    }
                    yield sb.toString();
                }

                // ordinary text link (original behavior)
                if (!hasUsableHref) {
                    yield "";
                }
                // strip fragment if present
                int hashIndex = href.indexOf('#');
                if (hashIndex != -1) {
                    href = href.substring(0, hashIndex);
                }

                href = resolve(href, host);
                String elemText = element.text();

                if (elemText == null || elemText.isEmpty()) {
                    elemText = origHref;
                }
                yield "=> " + href + " " + elemText;
            }
            case "ul", "ol" ->
                processList(element) + "\n";
            case "li" -> {
                if (element.ownText().isBlank()) {
                    StringBuilder sb = new StringBuilder();

                    element.children().stream().forEach(child -> {
                        sb.append(processElement(child, host));
                    });
                    yield sb.toString();
                } else {
                    yield "* " + element.text();
                }

            }

            default -> {
                if (element.ownText().isBlank()) {

                    StringBuilder sb = new StringBuilder();

                    element.children().stream().forEach(child -> {
                        String line = processElement(child, host);

                        if (!line.isBlank()) {
                            sb.append(line.trim()).append("\n\n");
                        }
                    });
                    yield sb.toString();
                } else {

                    yield element.text();

                }

            }

        };
    }

    private static String bestImageSrc(Element img, String host) {
        String src = img.attr("src").trim();
        if (src.isEmpty() || src.startsWith("data:")) { // lazy-load placeholders
            for (String attr : new String[]{"data-src", "data-lazy-src", "data-original"}) {
                String v = img.attr(attr).trim();
                if (!v.isEmpty()) {
                    src = v;
                    break;
                }
            }
        }
        if (src.isEmpty()) { // fall back to srcset
            String srcset = img.attr("srcset").trim();
            if (!srcset.isEmpty()) {
                src = srcset.split(",")[0].trim().split("\\s+")[0];
            }
        }
        return src.isEmpty() ? "" : resolve(src, host);
    }

    private static boolean processBlock(StringBuilder sb, Element element, String host, String text) {
        boolean[] ret = {false};
        element.children().stream().forEach(child -> {
            String line = processElement(child, host);
            if (!line.isBlank()) {
                // weak sauce. avoid double-output of text if this element's contents match the parent's text (single <a> in <p>)
                if (line.endsWith(text)) {
                    ret[0] = true;
                }
                sb.append(line).append("\n");
            }
        });
        return ret[0];
    }

    private static String processList(Element element) {
        StringBuilder list = new StringBuilder();
        for (Element li : element.children()) {
            list.append(processElement(li, null)).append("\n");
        }
        return list.toString();
    }

    private static class TableResult {

        String asciiTable;
        List<String> links;
    }

    private static TableResult processTable(Element table, String host) {
        AsciiTable at = new AsciiTable();
        at.addRule();

        List<String> links = new ArrayList<>();
        Elements rows = table.select("tr");
        int expectedColumns = -1;

        for (Element row : rows) {
            Elements cells = row.select("th, td");
            if (cells.isEmpty()) {
                continue;
            }

            if (expectedColumns == -1) {
                expectedColumns = cells.size();
            }

            List<String> cellTexts = new ArrayList<>();

            for (Element cell : cells) {
                StringBuilder sb = new StringBuilder();

                for (Element el : cell.getAllElements()) {
                    switch (el.tagName()) {
                        case "img" -> {
                            String alt = el.attr("alt");
                            String src = el.attr("src");
                            src = resolve(src, host);
                            if (!alt.isEmpty()) {
                                sb.append(alt).append(" ");
                            }
                            if (!src.isEmpty()) {
                                links.add("=> " + src + " " + (alt.isEmpty() ? I18n.t("htmlImageLabel") : alt));
                            }

                        }
                        case "a" -> {
                            String href = el.attr("href");
                            href = resolve(href, host);
                            String text = el.text().trim();

                            // if text empty, try to use alt text of any img child
                            if (text.isEmpty()) {
                                Element img = el.selectFirst("img[alt]");
                                if (img != null) {
                                    text = img.attr("alt").trim();
                                }
                            }

                            if (!text.isEmpty()) {
                                sb.append(text).append(" ");
                            }

                            if (!href.isEmpty() && !href.startsWith("#")) {
                                links.add("=> " + href + " " + (text.isEmpty() ? I18n.t("htmlLinkLabel") : text));
                            }
                        }
                    }
                }

                // fallback if empty
                if (sb.isEmpty()) {
                    String cellText = cell.wholeText();

                    if (!cellText.isBlank()) {
                        cellText = cellText.replace("\n", "<br>");
                    }
                    sb.append(cellText);
                }

                cellTexts.add(sb.toString().trim());
            }

            while (cellTexts.size() < expectedColumns) {
                cellTexts.add("");
            }
            if (cellTexts.size() > expectedColumns) {
                cellTexts = cellTexts.subList(0, expectedColumns);
            }

            AT_Row rw = at.addRow(cellTexts.toArray());
            rw.setTextAlignment(TextAlignment.LEFT);

            at.addRule();
        }

        TableResult result = new TableResult();
        result.asciiTable = "```\n" + at.render() + "\n```\n";
        result.links = links;
        return result;
    }

    public static String resolve(String href, String base) {

        if (base == null) {
            return href;
        }
        if (href.regionMatches(true, 0, "mailto:", 0, 7)) { // apod issue
            return href.trim();
        }
        URI hrefUri;
        if (base.startsWith("file:")) {
            Path path = Paths.get(href);
            hrefUri = path.toUri();
        } else {

            try {
                hrefUri = URI.create(href);
            } catch (Exception ex) {
                // this is probably a rare occurance
                hrefUri = URI.create(href.replace("\n", "").replace("\r", "").trim());
            }

        }

        if (hrefUri.isAbsolute()) {
            if (base.startsWith("file:")) {
                return href.replace(" ", "%20");
            } else {
                return hrefUri.toString();
            }
        }
        URI baseUri = URI.create(base);
        return baseUri.resolve(hrefUri).toString();
    }

    private static boolean containsNestedTable(Element table) {
        for (Element nested : table.select("table")) {
            if (!nested.equals(table) && !nested.select("table").isEmpty()) {
                return true; // nested table contains another table
            }
        }
        return false;
    }
    private static volatile Map<String, String> CMD_MAP;

    private static Map<String, String> getCmdMap() {
        if (CMD_MAP == null) {
            synchronized (Alhena.class) {
                if (CMD_MAP == null) {
                    CMD_MAP = buildTypeMap();
                }
            }
        }
        return CMD_MAP;
    }

    private static Map<String, String> buildTypeMap() {
        Map<String, String> map = new HashMap<>();
        map.put(I18n.t("ansialertCmd"), "ansialert");
        map.put(I18n.t("scrollspeedCmd"), "scrollspeed");
        map.put(I18n.t("infoCmd"), "info");
        map.put(I18n.t("artCmd"), "art");
        map.put(I18n.t("scrollbarsizeCmd"), "scrollbarsize");
        map.put(I18n.t("forcewhiteCmd"), "forcewhite");
        map.put(I18n.t("pagecacheCmd"), "pagecache");
        return Collections.unmodifiableMap(map);
    }

    private static void processCommand(String url, Page p) {

        boolean plainText = false;
        boolean embedArt = false;
        String[] cmd = url.substring(url.indexOf(':') + 1).split("=");
        String message = "# " + I18n.t("commandsHeading");
        if (cmd.length == 1) {

            switch (getCmdMap().getOrDefault(cmd[0], "")) {
                case "ansialert" ->
                    message = "# " + I18n.t("ansialertCmd") + "\n### " + I18n.t("ansiAlertHeading");
                case "scrollspeed" ->
                    message = "# " + I18n.t("scrollspeedCmd") + "\n### " + I18n.t("scrollSpeedHeading");
                case "info" -> {
                    plainText = true;
                    message = getAlhenaInfo().toString();
                }
                case "art" -> {
                    String art = GeminiFrame.getArt();
                    message = "```\n" + art + "```\n";
                    embedArt = true;
                }
                case "scrollbarsize" ->
                    message = "# " + I18n.t("scrollbarsizeCmd") + "\n### " + I18n.t("scrollbarSizeHeading");
                case "forcewhite" ->
                    message = "# " + I18n.t("forcewhiteCmd") + "\n### " + I18n.t("forceWhiteHeading");
                case "pagecache" -> {
                    message = MessageFormat.format("# " + I18n.t("pagecacheCmd") + "\n" + I18n.t("pageCacheHeading"), pageCache / 1000000);
                }
                default -> {
                }
            }

        } else if (cmd.length == 2) {
            switch (getCmdMap().getOrDefault(cmd[0], "")) {
                case "scrollbarsize" -> {
                    try {
                        int val = Integer.parseInt(cmd[1]);
                        if (val < 10 || val > 25) {
                            message = "## " + I18n.t("sbSizeErrorLabel") + "\n";
                        } else {
                            DB.insertPref("scrollbarsize", cmd[1]);
                            scrollbarSize = val;

                            String m = MessageFormat.format(I18n.t("commandSetMsg"), cmd[0], cmd[1]);
                            message = "## " + m + "\n";
                            if (bigScrollBar) {
                                bg(() -> {
                                    Alhena.updateFrames(false, false, false, false);
                                });
                            }
                        }

                    } catch (NumberFormatException ex) {
                        message = "## " + I18n.t("numberError") + "\n";
                    }
                }
                case "scrollspeed" -> {
                    try {
                        if (cmd[1].equals(I18n.t("defaultCmdTxt"))) {
                            DB.insertPref("scrollspeed", null);
                            scrollSpeed = null;
                            for (GeminiFrame gf : frameList) {
                                gf.forEachPage(page -> {
                                    page.resetScrollIncrement();
                                });
                            }
                            message = "## " + I18n.t("scrollspeedCmd") + " " + I18n.t("resetLabel") + "\n";
                        } else {
                            int val = Integer.parseInt(cmd[1]);
                            DB.insertPref("scrollspeed", cmd[1]);
                            scrollSpeed = cmd[1];
                            for (GeminiFrame gf : frameList) {
                                gf.forEachPage(page -> {
                                    page.setScrollIncrement(val);
                                });
                            }
                            String m = MessageFormat.format(I18n.t("commandSetMsg"), cmd[0], cmd[1]);
                            message = "## " + m + "\n";
                        }

                    } catch (NumberFormatException ex) {
                        message = "## " + I18n.t("numberError") + "\n";
                    }
                }
                case "ansialert" -> {
                    if (cmd[1].equals(I18n.t("trueCmdTxt")) || cmd[1].equals(I18n.t("falseCmdTxt"))) {
                        DB.insertPref("ansialert", cmd[1]);
                        GeminiFrame.ansiAlert = cmd[1].equals(I18n.t("trueCmdTxt"));
                        String m = MessageFormat.format(I18n.t("ansiSetMsg"), cmd[1]);
                        message = "## " + I18n.t("ansialertCmd") + " " + m + "\n";
                    } else {
                        message = "## " + I18n.t("ansiError") + "\n";
                    }
                }
                case "forcewhite" -> {
                    if (cmd[1].equals(I18n.t("trueCmdTxt")) || cmd[1].equals(I18n.t("falseCmdTxt"))) {
                        DB.insertPref("forcewhite", cmd[1]);
                        Alhena.forceWhite = cmd[1].equals(I18n.t("trueCmdTxt"));
                        String m = MessageFormat.format(I18n.t("ansiSetMsg"), cmd[1]); // generic "set to string";
                        message = "## " + I18n.t("forcewhiteCmd") + " " + m + "\n";
                    } else {
                        message = "## " + I18n.t("ansiError") + "\n"; // actually a generic true/false message
                    }
                }
                case "pagecache" -> {
                    try {
                        int val = Integer.parseInt(cmd[1]);
                        if (val < 0 || val > 100) {
                            message = "## " + I18n.t("pcSizeErrorLabel") + "\n";
                        } else {
                            pageCache = val * 1000000;
                            DB.insertPref("pagecache", String.valueOf(pageCache));

                            String m = MessageFormat.format(I18n.t("commandSetMsg"), cmd[0], cmd[1]);
                            message = "## " + m + "\n";
                        }
                    } catch (NumberFormatException ex) {
                        message = "## " + I18n.t("numberError") + "\n";
                    }
                }
                default -> {
                }
            }
        }

        if (embedArt) {
            p.textPane().setCustomFontSize(16);
        }
        p.textPane.end(message, plainText, url, true);

    }

    public static StringBuilder getAlhenaInfo() {
        StringBuilder sb = new StringBuilder();

        sb.append(PROG_NAME + " " + VERSION + "\n\n");
        sb.append(I18n.t("javaVersionLabel")).append(": ").append(System.getProperty("java.version")).append("\n");
        sb.append(I18n.t("vendorLabel")).append(": ").append(System.getProperty("java.vendor")).append("\n");
        sb.append(I18n.t("osLabel")).append(": ").append(System.getProperty("os.name")).append("\n");
        sb.append(I18n.t("archLabel")).append(": ").append(System.getProperty("os.arch")).append("\n");
        sb.append(I18n.t("osVerLabel")).append(": ").append(System.getProperty("os.version")).append("\n\n");

        Runtime runtime = Runtime.getRuntime();

        long maxMemory = runtime.maxMemory();
        long totalMemory = runtime.totalMemory();
        long allocatedMemory = totalMemory - runtime.freeMemory();
        long freeMemory = runtime.freeMemory();
        sb.append(I18n.t("maxMemLabel")).append(": ").append(maxMemory / (1024 * 1024)).append(" MB\n");
        sb.append(I18n.t("totalMemLabel")).append(": ").append(totalMemory / (1024 * 1024)).append(" MB\n");
        sb.append(I18n.t("allocMemLabel")).append(": ").append(allocatedMemory / (1024 * 1024)).append(" MB\n");
        sb.append(I18n.t("freeMemLabel")).append(": ").append(freeMemory / (1024 * 1024)).append(" MB\n\n");

        String formatted = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM)
                .withZone(ZoneId.systemDefault())
                .format(Instant.ofEpochMilli(lastFeedRefresh.get()));

        if (lastFeedRefresh.get() > 0) {
            sb.append(I18n.t("lastFeedRefreshText")).append(" ").append(formatted).append("\n\n");
        }

        sb.append(I18n.t("docLabel")).append(": \n");

        CacheInfo ci = getPageCache();
        ci.map().entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    // oldest pages first
                    Page page = entry.getValue();
                    StringBuilder sbdoc = page.textPane.current().currentPage();
                    sb.append(page.textPane.getDocURLString()).append(": ").append(sbdoc.length()).append(" bytes").append("\n");
                });

        return sb;
    }

    // call on EDT only
    public static void pauseMedia() {
        for (GeminiFrame gf : frameList) {
            gf.forEachPage(page -> {
                page.textPane.pausePlayers();
            });
        }
    }

    private static void zipToGemtext(String url, Page p, Page cPage) {
        String fp = URLDecoder.decode(url.replaceFirst("^file:/+", "/"), StandardCharsets.UTF_8);
        String filePart = SystemInfo.isWindows ? fp.substring(1) : fp;
        p.frame().setBusy(true, cPage);
        vertx.executeBlocking(promise -> {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("# ").append(Path.of(filePart).getFileName()).append("\n\n");
                try (FileSystem fs = FileSystems.newFileSystem(Path.of(filePart))) {
                    Files.walk(fs.getPath("/"))
                            .filter(l -> !Files.isDirectory(l))
                            .sorted()
                            .forEach(l -> {
                                String rawPath = l.toString(); // e.g. /folder/index.txt
                                String encodedPath = rawPath.startsWith("/")
                                        ? "/" + Util.uEncode(rawPath.substring(1))
                                        : Util.uEncode(rawPath);
                                String fileUrl = url + encodedPath;

                                String label = rawPath.startsWith("/") ? rawPath.substring(1) : rawPath;
                                sb.append("=> ").append(fileUrl).append(" ").append(label).append("\n");
                            });
                }
                promise.complete(sb.toString());
            } catch (IOException e) {
                promise.fail(e);
            }
        }, result -> {
            if (result.succeeded()) {
                String page = (String) result.result();
                bg(() -> {
                    p.textPane.end(page, false, url, true);
                });

            } else {
                bg(() -> {
                    p.textPane.end("## " + I18n.t("errorOpeningMsg") + "\n", false, url, true);
                });
                result.cause().printStackTrace();
            }
        });
    }

    public enum PublicationType {
        ZIP,
        JAR,
        GPUB,
        MBOOK
    }

    private static void handleDir(File dir, String url, Page p, Page cPage) {
        p.frame().setBusy(true, cPage);
        vertx.executeBlocking(promise -> {

            promise.complete(generateDirectoryListing(dir));

        }, result -> {
            if (result.succeeded()) {
                String page = (String) result.result();
                bg(() -> {
                    p.textPane.end(page, false, url, true);
                });

            } else {
                bg(() -> {
                    p.textPane.end("## " + I18n.t("errorOpeningMsg") + "\n", false, url, true);
                });
                result.cause().printStackTrace();
            }
        });
    }

    private static String generateDirectoryListing(File directory) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ").append(directory.getName()).append("\n\n");

        File[] entries = directory.listFiles();
        if (entries == null) {
            sb.append(I18n.t("dirReadErrorMsg"));
            return sb.toString();
        }

        Arrays.sort(entries, (a, b) -> {
            if (a.isDirectory() != b.isDirectory()) {
                return a.isDirectory() ? -1 : 1;
            }
            return a.getName().compareToIgnoreCase(b.getName());
        });

        for (File entry : entries) {
            String rawName = entry.getName();
            boolean isDir = entry.isDirectory();

            String encodedName = Util.uEncode(rawName);
            String fileUrl = "file:/" + Util.uEncode(directory.getAbsolutePath().replace(File.separatorChar, '/'))
                    + "/" + encodedName + (isDir ? "/" : "");

            String label = rawName + (isDir ? "/" : "");

            sb.append("=> ").append(fileUrl).append(" ").append(label).append("\n");
        }

        return sb.toString();
    }

    private static void handleZip(String url, Page p, Page cPage, PublicationType pType) {
        String filePart = URLDecoder.decode(url.replaceFirst("^file:/+", "/"), StandardCharsets.UTF_8);
        filePart = SystemInfo.isWindows ? filePart.substring(1) : filePart;
        String zipFilePath, innerFile;

        switch (pType) {
            case GPUB -> {
                zipFilePath = filePart.substring(0, filePart.indexOf(".gpub/") + 5);
                innerFile = filePart.substring(filePart.indexOf(".gpub/") + 6);
            }
            case MBOOK -> {
                zipFilePath = filePart.substring(0, filePart.indexOf(".mbook/") + 6);
                innerFile = filePart.substring(filePart.indexOf(".mbook/") + 7);
            }
            case JAR -> {
                zipFilePath = filePart.substring(0, filePart.indexOf(".jar/") + 4);
                innerFile = filePart.substring(filePart.indexOf(".jar/") + 5);
            }
            default -> {
                zipFilePath = filePart.substring(0, filePart.indexOf(".zip/") + 4);
                innerFile = filePart.substring(filePart.indexOf(".zip/") + 5);
            }

        }

        boolean md = false;
        String mimeExt = MimeMapping.getMimeTypeForFilename(url);
        if (mimeExt == null && url.toLowerCase().endsWith(".md")) {
            mimeExt = "text/markdown";
            md = true;
        }

        boolean finalmd = md;
        boolean xml = mimeExt != null && mimeExt.equals("application/xml");
        boolean html = !useBrowser && mimeExt != null && mimeExt.equals("text/html");
        boolean vlcType = (allowVLC || playerCommand != null) && (url.toLowerCase().endsWith(".opus") || (mimeExt != null && (mimeExt.startsWith("audio") || mimeExt.startsWith("video"))));
        boolean matches = fileExtensions.stream().anyMatch(url.toLowerCase()::endsWith);
        boolean isImage = imageExtensions.stream().anyMatch(url.toLowerCase()::endsWith);
        boolean isSVG = isImage && url.toLowerCase().endsWith(".svg");

        boolean pformatted = !(url.endsWith(".gmi") || url.endsWith(".gemini") || html || finalmd);
        String finalMime = mimeExt;
        if (matches || vlcType) {
            cPage.setBusy(true);
            vertx.executeBlocking(promise -> {
                try {
                    byte[] bytes;
                    try (FileSystem zipFs = FileSystems.newFileSystem(Path.of(zipFilePath))) {
                        bytes = Files.readAllBytes(zipFs.getPath(innerFile));
                    }
                    promise.complete(bytes);
                } catch (IOException e) {
                    promise.fail(e);
                }
            }, result -> {

                if (result.succeeded()) {

                    byte[] bytes = (byte[]) result.result();
                    if (vlcType) {
                        try {
                            File file = File.createTempFile("alhena", "media");
                            file.deleteOnExit();
                            Files.write(file.toPath(), bytes);
                            String mt = finalMime;
                            if (url.toLowerCase().endsWith(".opus")) {
                                mt = "audio/opus"; // .opus files are not in MimeMapper
                            }

                            if (cPage.textPane.awatingImage()) {
                                cPage.textPane.insertMediaPlayer(file.getAbsolutePath(), mt, null);
                            } else {

                                p.textPane.end(" ", false, url, true);
                                p.textPane.insertMediaPlayer(file.getAbsolutePath(), mt, null);
                            }
                        } catch (IOException ex) {
                            ex.printStackTrace();
                            bg(() -> {
                                cPage.setBusy(false);
                                p.textPane.end("## " + I18n.t("errorOpeningMsg") + "\n", false, url, true);
                            });
                        }

                    } else if (isImage) {
                        bg(() -> {

                            GeminiTextPane tPane = cPage.textPane;
                            boolean useMagick = magickList.stream().anyMatch(url.toLowerCase()::endsWith);
                            if (tPane.awatingImage()) {
                                tPane.insertImage(bytes, false, isSVG, useMagick);

                            } else {
                                p.textPane.end(" ", false, url, true);
                                p.textPane.insertImage(bytes, false, isSVG, useMagick);
                            }
                        });

                    } else {
                        bg(() -> {
                            cPage.setBusy(false);
                            if (xml) {
                                String data = new String(bytes);
                                // String data = saveBuffer.toString();

                                String x = Util.convertAtomXml(data, url);

                                if (x == null) {
                                    p.textPane.end(data, false, url, true);
                                } else {
                                    p.textPane.end(x, false, url, true);
                                }
                            } else if (html) {
                                p.textPane.end(convertHtmlToGemtext(new String(bytes), url), false, url, true);
                            } else if (finalmd) {
                                p.textPane.end(convertHtmlToGemtext(markdownToHtml(new String(bytes)), url), false, url, true);
                            } else {
                                p.textPane.end(new String(bytes), pformatted, url, true);
                            }
                        });
                    }
                } else {
                    result.cause().printStackTrace();
                    bg(() -> {
                        cPage.setBusy(false);
                        p.textPane.end("## " + I18n.t("errorOpeningMsg") + "\n", false, url, true);
                    });
                }
            });
        } else {
            p.textPane.end("## " + I18n.t("unrecognizedFileMsg") + "\n", false, url, true);
        }
    }

    // only call from EDT
    private static void handleFile(String url, Page p, Page cPage) {

        try {
            File file = new File(new URI(url));
            if (file.exists()) {
                if (file.isDirectory()) {
                    handleDir(file, url, p, cPage);
                    return;
                }
                boolean md = false;
                String mimeExt = MimeMapping.getMimeTypeForFilename(url);
                if (mimeExt == null && url.toLowerCase().endsWith(".md")) {
                    mimeExt = "text/markdown";
                    md = true;
                }

                boolean finalmd = md;
                boolean xml = mimeExt != null && mimeExt.equals("application/xml");
                boolean html = !useBrowser && mimeExt != null && mimeExt.equals("text/html");
                boolean vlcType = (allowVLC || playerCommand != null) && (url.toLowerCase().endsWith(".opus") || (mimeExt != null && (mimeExt.startsWith("audio") || mimeExt.startsWith("video"))));
                boolean matches = fileExtensions.stream().anyMatch(url.toLowerCase()::endsWith);
                boolean isImage = imageExtensions.stream().anyMatch(url.toLowerCase()::endsWith);
                boolean isSVG = isImage && url.toLowerCase().endsWith(".svg");

                if (matches || vlcType) {

                    String fUrl = url;
                    p.frame().setBusy(true, cPage);
                    boolean pformatted = !(url.endsWith(".gmi") || url.endsWith(".gemini") || html || finalmd);
                    if (!isImage && !vlcType) {
                        p.textPane.updatePage("", pformatted, fUrl, true);
                    }

                    if (vlcType) {
                        if (url.toLowerCase().endsWith(".opus")) {
                            mimeExt = "audio/opus"; // .opus files are not in MimeMapper
                        }

                        if (cPage.textPane.awatingImage()) {
                            cPage.textPane.insertMediaPlayer(file.getAbsolutePath(), mimeExt, null);
                        } else {

                            p.textPane.end(" ", false, fUrl, true);
                            p.textPane.insertMediaPlayer(file.getAbsolutePath(), mimeExt, null);
                        }

                    } else {
                        // boolean isImage = imageExtensions.stream().anyMatch(url.toLowerCase()::endsWith);
                        Buffer saveBuffer = Buffer.buffer();

                        vertx.fileSystem().open(file.getAbsolutePath(), new OpenOptions().setRead(true), result -> {
                            if (result.succeeded()) {
                                AsyncFile asyncFile = result.result();
                                Buffer[] charIncompleteBuffer = {Buffer.buffer()};
                                // read the file in chunks
                                asyncFile.handler(buffer -> {
                                    if (isImage) {
                                        saveBuffer.appendBuffer(buffer);
                                    } else {
                                        if (html || finalmd || xml) {
                                            saveBuffer.appendBuffer(buffer);
                                        } else {
                                            bg(() -> {
                                                BufferSplit split = splitBuffer(buffer);
                                                charIncompleteBuffer[0].appendBuffer(split.complete);
                                                p.textPane.addPage(charIncompleteBuffer[0].toString());
                                                charIncompleteBuffer[0] = Buffer.buffer(split.incomplete.getBytes());

                                            });
                                        }
                                    }

                                });

                                // process the content when reading is done
                                asyncFile.endHandler(v -> {
                                    if (isImage) {
                                        bg(() -> {

                                            GeminiTextPane tPane = cPage.textPane;
                                            boolean useMagick = magickList.stream().anyMatch(url.toLowerCase()::endsWith);
                                            if (tPane.awatingImage()) {
                                                tPane.insertImage(saveBuffer.getBytes(), false, isSVG, useMagick);

                                            } else {
                                                p.textPane.end(" ", false, fUrl, true);
                                                p.textPane.insertImage(saveBuffer.getBytes(), false, isSVG, useMagick);
                                            }
                                        });

                                    } else {
                                        bg(() -> {
                                            if (xml) {
                                                String data = saveBuffer.toString();
                                                String x = Util.convertAtomXml(data, fUrl);

                                                if (x == null) {
                                                    p.textPane.end(data, false, fUrl, true);
                                                } else {
                                                    p.textPane.end(x, false, fUrl, true);
                                                }
                                            } else if (html) {
                                                p.textPane.end(convertHtmlToGemtext(saveBuffer.toString(), fUrl), false, fUrl, true);
                                            } else if (finalmd) {
                                                p.textPane.end(convertHtmlToGemtext(markdownToHtml(saveBuffer.toString()), fUrl), false, fUrl, true);
                                            } else {
                                                p.textPane.end();
                                            }
                                        });
                                    }

                                    asyncFile.close();

                                });

                                asyncFile.exceptionHandler(throwable -> {

                                    bg(() -> {
                                        p.textPane.end("## " + I18n.t("errorReadingMsg") + "\n", false, fUrl, true);
                                    });
                                });
                            } else {

                                bg(() -> {
                                    p.textPane.end("## " + I18n.t("errorOpeningMsg") + "\n", false, fUrl, true);
                                });
                            }
                        });
                    }
                } else {
                    p.textPane.end("## " + I18n.t("unrecognizedFileMsg") + "\n", false, url, true);
                }
            } else {
                p.textPane.end("## " + I18n.t("fileNotFoundMsg") + "\n", false, url, true);
            }
        } catch (Exception ex) {
            p.textPane.end("## " + I18n.t("errorReadingMsg") + "\n" + ex.getMessage() + "\n", false, url, true);
            ex.printStackTrace();

        }
    }

    // for https certs - allow all but display cert status in status bar
    public enum CertStatus {
        TRUSTED, SELF_SIGNED, UNTRUSTED, HOSTNAME_MISMATCH, UNKNOWN
    }

    final class CertCheck {

        private static final X509TrustManager TM = defaultTrustManager();

        private static X509TrustManager defaultTrustManager() {
            try {
                TrustManagerFactory tmf = TrustManagerFactory.getInstance(
                        TrustManagerFactory.getDefaultAlgorithm());
                tmf.init((KeyStore) null); // JVM default cacerts
                for (TrustManager t : tmf.getTrustManagers()) {
                    if (t instanceof X509TrustManager x) {
                        return x;
                    }
                }
            } catch (Exception ignored) {
            }
            return null;
        }

        static CertStatus check(List<Certificate> certs, String host) {
            if (TM == null || certs.isEmpty()) {
                return CertStatus.UNKNOWN;
            }

            X509Certificate[] chain = certs.stream()
                    .map(c -> (X509Certificate) c)
                    .toArray(X509Certificate[]::new);

            String authType = "EC".equals(chain[0].getPublicKey().getAlgorithm())
                    ? "ECDHE_ECDSA" : "ECDHE_RSA";
            try {
                TM.checkServerTrusted(chain, authType);
            } catch (CertificateException e) {
                boolean selfSigned = chain.length == 1
                        && chain[0].getSubjectX500Principal()
                                .equals(chain[0].getIssuerX500Principal());
                return selfSigned ? CertStatus.SELF_SIGNED : CertStatus.UNTRUSTED;
            }
            return hostMatches(chain[0], host)
                    ? CertStatus.TRUSTED : CertStatus.HOSTNAME_MISMATCH;
        }

        private static boolean hostMatches(X509Certificate cert, String host) {
            try {
                Collection<List<?>> sans = cert.getSubjectAlternativeNames();
                if (sans == null) {
                    return false;
                }
                boolean isIp = host.contains(":") || host.matches("[0-9.]+");
                String h = host.toLowerCase(Locale.ROOT);
                for (List<?> san : sans) {
                    int type = (Integer) san.get(0);
                    String val = (String) san.get(1);
                    if (isIp) {
                        if (type == 7 && val.equalsIgnoreCase(host)) {
                            return true;
                        }
                    } else if (type == 2 && dnsMatches(val.toLowerCase(Locale.ROOT), h)) {
                        return true;
                    }
                }
            } catch (CertificateParsingException ignored) {
            }
            return false;
        }

        // wildcard only matches the single leftmost label, per RFC 6125
        private static boolean dnsMatches(String pattern, String host) {
            if (pattern.startsWith("*.")) {
                int dot = host.indexOf('.');
                return dot > 0 && host.substring(dot + 1).equals(pattern.substring(2));
            }
            return pattern.equals(host);
        }
    }

    // only call on EDT
    private static void handleHttp(String url, URI prevURI, Page p, Page cPage, int redirectCount) {

        if (browsingSupported && useBrowser) {
            try {
                Desktop.getDesktop().browse(new URI(url));
            } catch (Exception ex) {

                ex.printStackTrace();
            }
            p.frame().updateComboBox(prevURI.toString());
            return;
        }
        String finalURL = url;

        if (redirectCount > 4) {
            p.textPane.end(I18n.t("redirectMsg") + "\n", true, finalURL, true);
            return;
        }

        URI finalURI = URI.create(finalURL);
        String fullPath = finalURI.getRawPath();
        if (finalURI.getRawQuery() != null) {
            fullPath += "?" + finalURI.getRawQuery();
        }
        String scheme;
        if (finalURI.getScheme() == null) {
            scheme = prevURI.getScheme();
        } else {
            scheme = finalURI.getScheme();
        }
        boolean isSSL = scheme.equals("https");
        int port = finalURI.getPort() != -1 ? finalURI.getPort() : (isSSL ? 443 : 80);
        ProxyOptions proxyOptions = getSocksProxy(finalURI);

        HttpClient httpClient = isSSL ? proxyOptions == null ? httpClient443 : httpClient443Socks : proxyOptions == null ? httpClient80 : httpClient80Socks;
        if (httpClient == null) {

            HttpClientOptions options = new HttpClientOptions().
                    setSsl(isSSL)
                    .setMaxHeaderSize(32 * 1024)
                    .setTrustAll(true)
                    .setDecompressionSupported(true)
                    .setLogActivity(false);

            if (proxyOptions != null) {
                options.setProxyOptions(proxyOptions);
            }
            if (isSSL) {
                if (proxyOptions == null) {
                    httpClient443 = vertx.createHttpClient(options);
                } else {
                    httpClient443Socks = vertx.createHttpClient(options);
                }
            } else {
                if (proxyOptions == null) {
                    httpClient80 = vertx.createHttpClient(options);
                } else {
                    httpClient80Socks = vertx.createHttpClient(options);
                }
            }
            httpClient = isSSL ? proxyOptions == null ? httpClient443 : httpClient443Socks : proxyOptions == null ? httpClient80 : httpClient80Socks;
        }
        p.frame().setBusy(true, cPage);

        httpClient.request(HttpMethod.GET, port, finalURI.getHost(), fullPath).onComplete(ar -> {
            if (ar.failed()) {
                bg(() -> {

                    p.textPane.end(ar.cause().getMessage(), true, finalURL, true);
                });
                return;
            }
            System.out.println("connected: " + finalURI.getHost());
            HttpClientRequest req = ar.result();
            req.putHeader("User-Agent", "Mozilla/5.0 (compatible; Alhena/" + VERSION + "; +https://github.com/mochaman/alhena)");
            //req.putHeader("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 14_0) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/17.0 Safari/605.1.15");
            // req.putHeader("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
            req.putHeader("Accept-Language", "en-US,en;q=0.9");

            req.send().onComplete(ar2 -> {
                if (ar2.succeeded()) {
                    HttpClientResponse resp = ar2.result();

                    if (isSSL) {
                        try {
                            List<Certificate> certs = req.connection().peerCertificates();
                            p.setCertStatus(CertCheck.check(certs, finalURI.getHost()));
                        } catch (SSLPeerUnverifiedException e) {
                            p.setCertStatus(CertStatus.UNTRUSTED);
                        }
                    }
                    String contentType = resp.getHeader("Content-Type");
                    if (resp.statusCode() >= 300 && resp.statusCode() < 400) {

                        String location = resp.getHeader("Location");
                        if (location != null) {
                            URI redirectURI = URI.create(location);
                            if (redirectURI.getScheme() == null) {
                                if (prevURI.getScheme().startsWith("file")) {
                                    redirectURI = finalURI.resolve(redirectURI);
                                } else {
                                    redirectURI = prevURI.resolve(redirectURI);
                                }
                            }
                            handleHttp(redirectURI.toString(), prevURI, p, cPage, redirectCount + 1);
                        } else {
                            bg(() -> {
                                p.textPane.end(I18n.t("httpRedirectMsg") + "\n", true, finalURL, true);
                            });
                        }
                        return;
                    }
                    String fileName = Util.extractFilenameFromUrl(finalURL);
                    if (fileName == null) {
                        fileName = finalURL.substring(finalURL.lastIndexOf("/") + 1);
                    }
                    if (contentType == null) {
                        contentType = MimeMapping.getMimeTypeForFilename(fileName);
                    }
                    String finalCT = contentType;
                    String finalName = fileName;
                    boolean vlcDirect = vlcDirectTypes.stream().anyMatch(m -> finalCT.equalsIgnoreCase(m));
                    boolean useMagick = magickList.stream().anyMatch(finalURL.toLowerCase()::endsWith);
                    if (contentType != null && contentType.startsWith("text/")) {
                        resp.body().onSuccess(buffer -> {
                            bg(() -> {
                                if (finalCT.startsWith("text/html")) {
                                    p.textPane.end(convertHtmlToGemtext(buffer.toString(), finalURI.toString()), false, finalURL, true);
                                } else {
                                    p.textPane.end(buffer.toString(), false, finalURL, true);
                                }
                                cPage.setBusy(false);
                                //p.frame().showGlassPane(false);
                            });
                            System.out.println("connection closed");
                            req.end();
                        }).onFailure(ex -> {
                            ex.printStackTrace();
                            bg(() -> {
                                p.textPane.end(I18n.t("webPageErrorMsg") + "\n", true, finalURL, true);
                            });
                            req.end();
                            System.out.println("connection closed");
                        });
                    } else if (contentType != null && inlineImages && (contentType.startsWith("image/") || useMagick)) {
                        File file;
                        resp.pause();
                        boolean isSVG = contentType.contains("image/svg+xml");
                        try {
                            file = File.createTempFile("alhena", "media");
                            file.deleteOnExit();
                        } catch (IOException ex) {
                            ex.printStackTrace();
                            bg(() -> {
                                p.frame().showGlassPane(false);
                            });
                            return;
                        }
                        vertx.fileSystem().open(file.getAbsolutePath(), new OpenOptions().setCreate(true).setTruncateExisting(true), fileResult -> {
                            if (fileResult.succeeded()) {
                                AsyncFile af = fileResult.result();
                                CountingWriteStream stream = new CountingWriteStream(af)
                                        .progressHandler(count -> {
                                            p.frame().setTmpStatus(Util.bytesDecimal(count));
                                        });
                                resp.resume();
                                Pump pump = Pump.pump(resp, stream);
                                pump.start();
                                resp.endHandler(eh -> {
                                    af.close();
                                    req.end();
                                    System.out.println("connection closed");
                                    bg(() -> {

                                        GeminiTextPane tPane = cPage.textPane;
                                        try {
                                            byte[] data = Files.readAllBytes(file.toPath());
                                            file.delete();
                                            if (tPane.awatingImage()) {
                                                tPane.insertImage(data, false, isSVG, useMagick);

                                            } else {
                                                p.textPane.end(" ", false, finalURL, true);
                                                p.textPane.insertImage(data, false, isSVG, useMagick);
                                            }
                                        } catch (IOException ex) {
                                            ex.printStackTrace();
                                        }

                                        p.frame().showGlassPane(false);
                                        cPage.setBusy(false);
                                    });
                                });
                            }
                        });
                    } else if (contentType != null && ((allowVLC || playerCommand != null) && (contentType.startsWith("audio/") || contentType.startsWith("video/") || vlcDirect))) {

                        resp.pause();

                        if (streamVLC || vlcDirect) {

                            currentMime = finalCT;
                            StreamSession ss = new StreamSession(resp);
                            currentSession = ss;

                            resp.endHandler(eh -> {
                                ss.markClosed();
                                System.out.println("connection closed");
                                req.end();
                            });
                            bg(() -> {

                                pendingBuffer = Buffer.buffer();
                                GeminiTextPane tPane = cPage.textPane;
                                if (tPane.awatingImage()) {
                                    currentPage = cPage;
                                    tPane.insertMediaPlayer(vlcDirect ? finalURL : null, currentMime, currentSession);
                                } else {
                                    currentPage = p;
                                    cPage.setBusy(false);
                                    p.textPane.end(" ", false, finalURL, true);
                                    p.textPane.insertMediaPlayer(vlcDirect ? finalURL : null, currentMime, currentSession);
                                }
                            });
                        } else {
                            File df;
                            try {
                                df = File.createTempFile("alhena", "media");
                                df.deleteOnExit();
                            } catch (IOException ex) {
                                ex.printStackTrace();
                                bg(() -> {
                                    p.frame().showGlassPane(false);
                                });
                                return;
                            }
                            String absPath = df.getAbsolutePath();
                            vertx.fileSystem().open(df.getAbsolutePath(), new OpenOptions().setCreate(true).setTruncateExisting(true), fileResult -> {
                                if (fileResult.succeeded()) {
                                    AsyncFile af = fileResult.result();
                                    CountingWriteStream stream = new CountingWriteStream(af)
                                            .progressHandler(count -> {
                                                p.frame().setTmpStatus(Util.bytesDecimal(count));
                                            });
                                    resp.resume();
                                    Pump pump = Pump.pump(resp, stream);
                                    pump.start();
                                    resp.endHandler(eh -> {
                                        af.close();
                                        req.end();
                                        System.out.println("connection closed");
                                        bg(() -> {
                                            p.frame().showGlassPane(false);
                                            GeminiTextPane tPane = cPage.textPane;
                                            if (tPane.awatingImage()) {
                                                tPane.insertMediaPlayer(absPath, finalCT, null);
                                            } else {
                                                p.textPane.end(" ", false, finalURL, true);
                                                p.textPane.insertMediaPlayer(absPath, finalCT, null);
                                            }
                                        });
                                    });
                                }
                            });
                        }

                    } else {
                        try {
                            // download!
                            File[] file = new File[1];
                            resp.pause();
                            EventQueue.invokeAndWait(() -> {
                                file[0] = Util.getFile(p.frame(), finalName, false, I18n.t("saveFileDialog"), null, false);
                            });
                            if (file[0] != null) {
                                vertx.fileSystem().open(file[0].getAbsolutePath(), new OpenOptions().setCreate(true).setTruncateExisting(true), fileResult -> {
                                    if (fileResult.succeeded()) {
                                        AsyncFile af = fileResult.result();
                                        resp.resume();
                                        Pump pump = Pump.pump(resp, af);
                                        pump.start();
                                        resp.endHandler(eh -> {
                                            af.close();
                                            req.end();
                                            System.out.println("connection closed");
                                            bg(() -> {
                                                String message = MessageFormat.format(I18n.t("saveCompleteDialogMsg"), file[0].getName());
                                                Util.infoDialog(p.frame(), I18n.t("saveCompleteDialog"), message);
                                                cPage.setBusy(false);
                                                p.frame().showGlassPane(false);
                                            });
                                        });
                                    }
                                });
                            } else {
                                req.end();
                                System.out.println("connection closed");
                                cPage.setBusy(false);
                                bg(() -> {
                                    p.frame().showGlassPane(false);
                                });
                            }
                        } catch (InterruptedException | InvocationTargetException ex) {
                            ex.printStackTrace();
                        }
                    }
                } else {
                    ar2.cause().printStackTrace();
                    bg(() -> {
                        p.textPane.end(I18n.t("httpBrokeMsg") + "\n", true, finalURL, true);
                    });
                }
            }
            );
        });
    }

    private static ProxyOptions getSocksProxy(URI uri) {

        ProxyOptions proxyOptions = null;
        if (socksProxy != null) {
            int idx = socksProxy.indexOf(":");
            if (idx != -1) {
                try {
                    if (!socksFilter || (socksFilter && (uri.getHost().endsWith(".onion") || uri.getHost().endsWith(".i2p") || DB.socksDomainExists(uri.getHost())))) {
                        proxyOptions = new ProxyOptions()
                                .setType(ProxyType.SOCKS5)
                                .setHost(socksProxy.substring(0, idx))
                                .setPort(Integer.parseInt(socksProxy.substring(idx + 1)));
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }

            }
        }

        return proxyOptions;
    }

    public static void clearCnList() {
        // called when use complete replaces a db - saved server certs may be different
        cnConfirmedList.clear();
    }

    private static int findLastValidUTF8Position(Buffer buffer) {
        if (buffer == null || buffer.length() == 0) {
            return 0;
        }

        int length = buffer.length();

        // check from the end backwards to find any incomplete UTF-8 sequence
        for (int i = length - 1; i >= Math.max(0, length - 4); i--) {
            int b = buffer.getByte(i) & 0xFF;

            // check if this could be the start of a UTF-8 character
            if (isUTF8Start(b)) {
                int expectedLength = getUTF8CharLength(b);
                int remainingBytes = length - i;

                if (remainingBytes >= expectedLength) {
                    // complete character found - validate it
                    if (isValidUTF8Sequence(buffer, i, expectedLength)) {
                        return i + expectedLength;
                    }
                } else {
                    // incomplete character - return position before it
                    return i;
                }
            }
        }

        return length; // all chars complete
    }

    // check if a byte is the start of a UTF-8 character
    private static boolean isUTF8Start(int b) {
        return (b & 0x80) == 0
                || // 0xxxxxxx (1-byte)
                (b & 0xE0) == 0xC0
                || // 110xxxxx (2-byte start)
                (b & 0xF0) == 0xE0
                || // 1110xxxx (3-byte start)
                (b & 0xF8) == 0xF0;     // 11110xxx (4-byte start)
    }

    // get the expected length of a UTF-8 character from its first byte
    private static int getUTF8CharLength(int firstByte) {
        if ((firstByte & 0x80) == 0) {
            return 1;      // 0xxxxxxx

        }
        if ((firstByte & 0xE0) == 0xC0) {
            return 2;   // 110xxxxx

        }
        if ((firstByte & 0xF0) == 0xE0) {
            return 3;   // 1110xxxx

        }
        if ((firstByte & 0xF8) == 0xF0) {
            return 4;   // 11110xxx

        }
        return 1; // invalid, treat as single byte
    }

    // validates a UTF-8 sequence starting at the given position
    private static boolean isValidUTF8Sequence(Buffer buffer, int start, int length) {
        if (start + length > buffer.length()) {
            return false;
        }

        // check first byte
        int firstByte = buffer.getByte(start) & 0xFF;

        // check continuation bytes
        for (int i = 1; i < length; i++) {
            int b = buffer.getByte(start + i) & 0xFF;
            if ((b & 0xC0) != 0x80) { // Should be 10xxxxxx
                return false;
            }
        }

        // additional validation for overlong sequences and invalid ranges
        switch (length) {
            case 2 -> {
                int codePoint = ((firstByte & 0x1F) << 6) | (buffer.getByte(start + 1) & 0x3F);
                return codePoint >= 0x80;
            }
            case 3 -> {
                int codePoint = ((firstByte & 0x0F) << 12)
                        | ((buffer.getByte(start + 1) & 0x3F) << 6)
                        | (buffer.getByte(start + 2) & 0x3F);
                return codePoint >= 0x800 && (codePoint < 0xD800 || codePoint > 0xDFFF);
            }
            case 4 -> {
                int codePoint = ((firstByte & 0x07) << 18)
                        | ((buffer.getByte(start + 1) & 0x3F) << 12)
                        | ((buffer.getByte(start + 2) & 0x3F) << 6)
                        | (buffer.getByte(start + 3) & 0x3F);
                return codePoint >= 0x10000 && codePoint <= 0x10FFFF;
            }
            default -> {
            }
        }

        return true;
    }

    // splits a buffer into complete UTF-8 characters and incomplete bytes
    public static BufferSplit splitBuffer(Buffer buffer) {
        int validPosition = findLastValidUTF8Position(buffer);

        Buffer complete = buffer.slice(0, validPosition);
        Buffer incomplete = validPosition < buffer.length()
                ? buffer.slice(validPosition, buffer.length())
                : Buffer.buffer();

        return new BufferSplit(complete, incomplete);
    }

    public static class BufferSplit {

        public final Buffer complete;
        public final Buffer incomplete;

        public BufferSplit(Buffer complete, Buffer incomplete) {
            this.complete = complete;
            this.incomplete = incomplete;
        }
    }

    //private final static int MAX_SIZE = 128; // currently only used for favicons
    public static Future<String> fetchGeminiPage(String url, URI fUri, int maxSize) {
        Promise<String> promise = Promise.promise();

        int conType = getSocksProxy(fUri) != null ? -2 : -1;
        URI uri = URI.create(url);
        String host = uri.getHost();

        certMap.get(conType).connect(Util.getPort(uri), host, ar -> {

            if (ar.failed()) {
                promise.fail(ar.cause());
                return;
            }

            NetSocket socket = ar.result();
            //NetSocket socket = connection.result();

            NetSocketInternal socketInternal = (NetSocketInternal) socket;
            Channel channel = socketInternal.channelHandlerContext().channel();

            // the vger gemini server sends close_notify without immediately closing the connection
            channel.pipeline().addAfter("ssl", "ssl-close-detector", new ChannelInboundHandlerAdapter() {
                @Override
                public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
                    if (evt instanceof SslCloseCompletionEvent) {
                        socket.close();
                    }
                    super.userEventTriggered(ctx, evt);
                }
            });
            socket.write(url + "\r\n");

            Buffer responseBuffer = Buffer.buffer();

            socket.handler(buffer -> {
                responseBuffer.appendBuffer(buffer);

                if (responseBuffer.length() > maxSize) {
                    socket.close();
                    String message = MessageFormat.format(I18n.t("docExceedsMsg"), maxSize);
                    promise.tryFail(message);
                }
            });

            socket.exceptionHandler(promise::fail);

            socket.closeHandler(v -> {

                int headerEnd = responseBuffer.toString().indexOf("\r\n");
                if (headerEnd == -1) {
                    promise.fail(I18n.t("malformedRespMsg"));
                    return;
                }

                String header = responseBuffer.getString(0, headerEnd);
                String body = responseBuffer.getString(headerEnd + 2, responseBuffer.length());

                if (!validFetchHeaders.stream().anyMatch(header.toLowerCase()::startsWith)) {
                    //if (!header.startsWith("20 text/gemini") && !header.startsWith("20 text/plain") && !header.startsWith("20 text/xml") && !header.startsWith("20 application/xml")) {
                    promise.tryFail(I18n.t("badHeaderMsg") + ": " + header);
                } else {
                    promise.tryComplete(body);
                }
            });
        });

        return promise.future();
    }

    public static String t(String key) {
        return bundle.getString(key);
    }

    public static String sanitize(String raw) {
        String fixed = raw;
        while (true) {
            try {
                new URI(fixed);
                return fixed;
            } catch (URISyntaxException e) {
                int idx = e.getIndex();
                if (idx < 0 || idx >= fixed.length()) {
                    throw new IllegalArgumentException("Can't fix URI: " + raw, e);
                }
                char bad = fixed.charAt(idx);
                String hex = String.format("%%%02X", (int) bad);

                fixed = fixed.substring(0, idx) + hex + fixed.substring(idx + 1);
            }
        }
    }

    public static void resetConnections() {
        // closing and recreating the client doesn't work for ending connection handshake
        // close vertx and recreate
        streamServer.close();
        streamServer = null;

        vertx.close().onSuccess(s -> {
            httpClient80 = null;
            httpClient80Socks = null;
            httpClient443 = null;
            httpClient443Socks = null;
            spartanClient = null;
            spartanClientSocks = null;

            VertxOptions options = new VertxOptions().setBlockedThreadCheckInterval(Integer.MAX_VALUE);
            //vertx = Vertx.vertx(options);
            vertx = Vertx.vertx(options);
            vertx.exceptionHandler(ex -> {
                ex.printStackTrace();
            });
            startIPC(null);;
            startStreamingServer();

            // reset all connections in map
            certMap.clear();
            certMapByDomain.clear();

            interrupted.set(false);
            startFeedTimer();
        }).onFailure(f -> {
            // hmm. should never happen
            f.getCause().printStackTrace();
        });

    }

    private static Taskbar getTaskbar() {
        try {
            if (Taskbar.isTaskbarSupported()) {
                return Taskbar.getTaskbar();
            }
        } catch (Exception ex) {
            // OpenJDK 21 on Haiku returns true for isTaskbarSupported but
            // throws an exception on getTaskbar
        }
        return null;
    }

    public static String markdownToHtml(String markdown) {
        Node document = parser.parse(markdown);
        return renderer.render(document);
    }

    public static void addExtensions(String exts) {
        magickList.clear();
        fileExtensions.clear();
        imageExtensions.clear();
        fileExtensions.addAll(fixedFileExtensions);
        imageExtensions.addAll(fixedImageExtensions);

        List<String> extensions = Arrays.stream(exts.split(","))
                .map(String::strip)
                .filter(s -> !s.isEmpty())
                .map(s -> s.startsWith(".") ? s : "." + s)
                .collect(Collectors.toList());
        extensions.stream().forEach(ext -> {
            fileExtensions.add(ext);
            imageExtensions.add(ext);
            magickList.add(ext);
        });
    }

    private static final class BcTlsReflection {

        static final Field PROTOCOL_FIELD;
        static final Method GET_CONTEXT_METHOD;
        static final Method GET_SEC_PARAMS_METHOD;
        static final boolean AVAILABLE;

        static {
            Field proto = null;
            Method getCtx = null;
            Method getParams = null;
            boolean ok = false;
            try {
                Class<?> engineClass = Class.forName("org.bouncycastle.jsse.provider.ProvSSLEngine");
                proto = engineClass.getDeclaredField("protocol");
                proto.setAccessible(true);

                Class<?> protocolClass = Class.forName("org.bouncycastle.tls.TlsProtocol");
                getCtx = protocolClass.getDeclaredMethod("getContext");
                getCtx.setAccessible(true);

                Class<?> contextClass = Class.forName("org.bouncycastle.tls.TlsContext");
                getParams = contextClass.getMethod("getSecurityParametersConnection");
                getParams.setAccessible(true);

                ok = true;
            } catch (Exception ignored) {
                // Gracefully degrade if BCJSSE is not active or internal layout changes
            }
            PROTOCOL_FIELD = proto;
            GET_CONTEXT_METHOD = getCtx;
            GET_SEC_PARAMS_METHOD = getParams;
            AVAILABLE = ok;
        }
    }

    public static String getNegotiatedGroup(NetSocket socket) {
        if (!BcTlsReflection.AVAILABLE) {
            return "UNKNOWN";
        }
        if (socket instanceof NetSocketInternal internal) {
            SslHandler sslHandler = internal.channelHandlerContext().pipeline().get(SslHandler.class);
            if (sslHandler != null && sslHandler.engine() instanceof BCSSLEngine engine) {
                try {
                    Object protocol = BcTlsReflection.PROTOCOL_FIELD.get(engine);
                    if (protocol != null) {
                        Object tlsContext = BcTlsReflection.GET_CONTEXT_METHOD.invoke(protocol);
                        SecurityParameters secParams
                                = (SecurityParameters) BcTlsReflection.GET_SEC_PARAMS_METHOD.invoke(tlsContext);
                        int group = secParams.getNegotiatedGroup();
                        return group > 0 ? NamedGroup.getName(group) : "None";
                    }
                } catch (Exception ignored) {
                }
            }
        }
        return "UNKNOWN";
    }

}
