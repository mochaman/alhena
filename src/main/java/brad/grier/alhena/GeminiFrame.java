package brad.grier.alhena;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.KeyboardFocusManager;
import java.awt.MenuItem;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.awt.print.PageFormat;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import javax.imageio.ImageIO;
import javax.security.auth.x500.X500Principal;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButton;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JSlider;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.JWindow;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.StyledEditorKit;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.util.SystemInfo;

import brad.grier.alhena.Alhena.CacheInfo;
import brad.grier.alhena.DB.Bookmark;
import brad.grier.alhena.DB.ClientCertInfo;
import brad.grier.alhena.DB.DBClientCertInfo;
import brad.grier.alhena.DB.PageStyleInfo;
import brad.grier.alhena.GeminiTextPane.ClickableRange;
import brad.grier.alhena.GeminiTextPane.CurrentPage;
import brad.grier.alhena.Util.PemData;
import io.vertx.core.Promise;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import java.awt.Toolkit;

/**
 * Alhena frame
 *
 * @author Brad Grier
 */
public final class GeminiFrame extends JFrame {

    private JComboBox comboBox;
    private final JLabel statusField;
    private final JLabel dateField;
    public JTabbedPane tabbedPane;
    public final JButton backButton;
    public final JButton forwardButton;
    private final JButton favButton;
    public final JButton refreshButton;
    private final JButton homeButton;
    private final PopupMenuButton hotButton, outlineButton;
    private final JPanel navPanel;
    public static int currentThemeId;
    private final HashMap<Page, ArrayList<Page>> pageHistoryMap = new HashMap<>();
    private final List<String> clickedLinks = new ArrayList<>();
    private final JMenuBar menuBar;
    private JMenu bookmarkMenu, settingsMenu;
    private String lastSearch;
    private JLabel titleLabel;
    public static final String HISTORY_LABEL = I18n.t("historyItem");
    public static final String BOOKMARK_LABEL = I18n.t("bookmarksItem");
    public static final String CERT_LABEL = I18n.t("certsItem");
    public static final String INFO_LABEL = I18n.t("infoLabel");
    public static final String SERVERS_LABEL = I18n.t("serversItem");
    public static final String STYLES_LABEL = I18n.t("stylesMgrItem");
    public static final String FEEDS_LABEL = I18n.t("feedsItem");
    public static final String SUBSCRIPTION_LABEL = I18n.t("subsItem");
    public static final List<String> CUSTOM_LABELS = List.of(HISTORY_LABEL, BOOKMARK_LABEL, CERT_LABEL, INFO_LABEL, SERVERS_LABEL, STYLES_LABEL, SUBSCRIPTION_LABEL, FEEDS_LABEL); // make immutable
    public static String proportionalFamily = "SansSerif";
    public static final int DEFAULT_FONT_SIZE = 20;
    public static int fontSize = DEFAULT_FONT_SIZE;
    public static int monoFontSize = DEFAULT_FONT_SIZE;
    public static boolean ansiAlert;
    public static Font saveFont;
    public final static String SYNC_SERVER = "ultimatumlabs.com:1965/";
    private int mod = SystemInfo.isMacOS ? KeyEvent.META_DOWN_MASK : KeyEvent.CTRL_DOWN_MASK;
    private MenuItem mi;
    private Color saveButtonFG = null;
    private JRadioButtonMenuItem lastSelectedItem;
    public static int tabPosition = 0;
    // set to true when compiling native image
    private static final boolean NATIVE_IMAGE = false;
    private PrinterJob job;
    private JMenu fileMenu;
    private final JMenu viewMenu, aboutMenu;
    private JMenuItem splitRightItem, splitLeftItem, splitBottomItem, splitTopItem, closeSplitItem;
    private LastTabInfo lastTabInfo;
    private JMenuItem closeTabItem;
    public boolean titanEditorOpen;

    // Haiku JVM doesn't allow alt modifier which breaks menu mnemonics
    public boolean haikuMenuShortcut(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_F ->
                fileMenu.doClick();
            case KeyEvent.VK_V ->
                viewMenu.doClick();
            case KeyEvent.VK_B ->
                bookmarkMenu.doClick();
            case KeyEvent.VK_S ->
                settingsMenu.doClick();
            case KeyEvent.VK_H ->
                aboutMenu.doClick();
            default -> {
                return false;
            }

        }
        return true;
    }

    private Map<String, ThemeInfo> themes = Map.ofEntries(
            Map.entry("FlatArcIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatArcIJTheme", "Arc", false)),
            Map.entry("FlatGruvboxDarkHardIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatGruvboxDarkHardIJTheme", "Gruvbox Dark Hard", true)),
            Map.entry("FlatGradiantoNatureGreenIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatGradiantoNatureGreenIJTheme", "Gradianto Nature Green", true)),
            Map.entry("FlatDarkFlatIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatDarkFlatIJTheme", "Dark Flat", true)),
            Map.entry("FlatMTMaterialOceanicIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTMaterialOceanicIJTheme", "Material Oceanic", true)),
            Map.entry("FlatMTLightOwlIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTLightOwlIJTheme", "Light Owl", false)),
            Map.entry("FlatDarculaLaf", new ThemeInfo("com.formdev.flatlaf.FlatDarculaLaf", "Darcula", true)),
            Map.entry("FlatIntelliJLaf", new ThemeInfo("com.formdev.flatlaf.FlatIntelliJLaf", "IntelliJ", false)),
            Map.entry("FlatMacDarkLaf", new ThemeInfo("com.formdev.flatlaf.themes.FlatMacDarkLaf", "MacOS Dark", true)),
            Map.entry("FlatMacLightLaf", new ThemeInfo("com.formdev.flatlaf.themes.FlatMacLightLaf", "MacOS Light", false)),
            Map.entry("FlatMTMaterialPalenightIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTMaterialPalenightIJTheme", "Material Palenight", true)),
            Map.entry("FlatDarkPurpleIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatDarkPurpleIJTheme", "Dark Purple", true)),
            Map.entry("FlatMonokaiProIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatMonokaiProIJTheme", "Monokai Pro", true)),
            Map.entry("FlatGradiantoMidnightBlueIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatGradiantoMidnightBlueIJTheme", "Gradianto Midnight Blue", true)),
            Map.entry("FlatMTMoonlightIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTMoonlightIJTheme", "Moonlight", true)),
            Map.entry("FlatMTMaterialLighterIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTMaterialLighterIJTheme", "Material Lighter", false)),
            Map.entry("FlatMTGitHubIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTGitHubIJTheme", "GitHub", false)),
            Map.entry("FlatVuesionIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatVuesionIJTheme", "Vuesion", true)),
            Map.entry("FlatNordIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatNordIJTheme", "Nord", true)),
            Map.entry("FlatHiberbeeDarkIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatHiberbeeDarkIJTheme", "Hiberbee Dark", true)),
            Map.entry("FlatCyanLightIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatCyanLightIJTheme", "Cyan Light", false)),
            Map.entry("FlatLightFlatIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatLightFlatIJTheme", "Light Flat", false)),
            Map.entry("FlatLightLaf", new ThemeInfo("com.formdev.flatlaf.FlatLightLaf", "Light", false)),
            Map.entry("FlatHighContrastIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatHighContrastIJTheme", "High Contrast", true)),
            Map.entry("FlatCarbonIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatCarbonIJTheme", "Carbon", true)),
            Map.entry("FlatCobalt2IJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatCobalt2IJTheme", "Cobalt 2", true)),
            Map.entry("FlatGradiantoDarkFuchsiaIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatGradiantoDarkFuchsiaIJTheme", "Gradianto Dark Fuchsia", true)),
            Map.entry("FlatGradiantoDeepOceanIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatGradiantoDeepOceanIJTheme", "Gradianto Deep Ocean", true)),
            Map.entry("FlatArcOrangeIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatArcOrangeIJTheme", "Arc Orange", false)),
            Map.entry("FlatArcDarkOrangeIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatArcDarkOrangeIJTheme", "Arc Dark Orange", true)),
            Map.entry("FlatDarkLaf", new ThemeInfo("com.formdev.flatlaf.FlatDarkLaf", "Dark", true)),
            Map.entry("FlatSolarizedDarkIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatSolarizedDarkIJTheme", "Solarized Dark", true)),
            Map.entry("FlatDraculaIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatDraculaIJTheme", "Dracula", true)),
            Map.entry("FlatXcodeDarkIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatXcodeDarkIJTheme", "Xcode Dark", true)),
            Map.entry("FlatMTAtomOneLightIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTAtomOneLightIJTheme", "Atom One Light", false)),
            Map.entry("FlatSpacegrayIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatSpacegrayIJTheme", "Spacegray", true)),
            Map.entry("FlatSolarizedLightIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.FlatSolarizedLightIJTheme", "Solarized Light", false)),
            Map.entry("FlatMTAtomOneDarkIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTAtomOneDarkIJTheme", "Atom One Dark", true)),
            Map.entry("FlatMTGitHubDarkIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTGitHubDarkIJTheme", "GitHub Dark", true)),
            Map.entry("FlatMTMaterialDarkerIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTMaterialDarkerIJTheme", "Material Darker", true)),
            Map.entry("FlatMTDraculaIJTheme", new ThemeInfo("com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTDraculaIJTheme", "Dracula Material", true))
    );

    public List<Page> getVisiblePages() {
        var showList = new ArrayList<Page>();
        pageHistoryMap.entrySet().stream().forEach(entry -> {
            entry.getValue().forEach(page -> {
                if (page.isShowing()) {
                    showList.add(page);
                }
            });
        });
        return showList;
    }

    public JsonObject getAppState(List<Page> showList) {

        CacheInfo cs = Alhena.getPageCache();
        ArrayList<Page> prunedPages = new ArrayList<>();
        long[] curSize = {cs.cacheSize()};
        System.out.println("page cache size: " + curSize[0]);
        long pcSize = Alhena.pageCache;
        //long pcSize = 30_000; //for testing
        if (curSize[0] > pcSize) {
            // prune pages
            cs.map().entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .forEach(entry -> {
                        // oldest pages first
                        Page p = entry.getValue();

                        if (curSize[0] > pcSize) {
                            prunedPages.add(p);
                            System.out.println("pruning: " + p.getUrl());
                            curSize[0] -= p.textPane.current().currentPage().length();
                        }

                    });
        }
        JsonObject jo = new JsonObject();
        Rectangle bounds = getBounds();
        jo.put("winx", bounds.x);
        jo.put("winy", bounds.y);
        jo.put("winw", bounds.width);
        jo.put("winh", bounds.height);
        JsonArray tabArray = new JsonArray();
        if (tabbedPane != null) {

            int[] selTabIdx = {tabbedPane.getSelectedIndex()};
            int tabCount = tabbedPane.getTabCount();

            for (int i = 0; i < tabCount; i++) {
                JsonObject tabObject = new JsonObject();
                Component c = tabbedPane.getComponentAt(i);
                if (c instanceof Page wp) {
                    Component wc = wp.getWrappedComp();
                    if (wc != null) {
                        c = wc;
                    }
                }
                if (c instanceof SplitPanel sp) {
                    processSplitView(sp, prunedPages, tabObject, showList);
                    tabArray.add(tabObject);
                } else {
                    Page p = (Page) c;
                    int[] curPageIdx = {p.getArrayIndex()}; // selected page in history
                    JsonArray pageArray = new JsonArray();
                    int[] pageNum = {0};
                    pageHistoryMap.get(getRootPage(p)).forEach(page -> {
                        if (!prunedPages.contains(page)) {
                            JsonObject jp = new JsonObject();
                            jp.put("url", page.toString());
                            jp.put("showing", showList.contains(page));
                            jp.put("content", page.textPane.current().currentPage().toString());
                            jp.put("pfmode", page.textPane.current().pMode());
                            jp.put("pos", page.getScrollPos());
                            jp.put("contwidth", page.textPane.getContentWidth());
                            jp.put("fetchtime", page.getFetchTime());
                            jp.put("nav", page.textPane.isNavigator);
                            pageArray.add(jp);
                        } else {
                            if (pageNum[0] < curPageIdx[0]) {
                                curPageIdx[0]--;
                            }
                        }
                        pageNum[0]++;
                    });
                    if (pageArray.size() > 0) {
                        tabObject.put("activePageIndex", curPageIdx[0]);
                        tabObject.put("pages", pageArray);
                        tabArray.add(tabObject);
                    } else {
                        if (selTabIdx[0] < tabCount && selTabIdx[0] > 0) {
                            selTabIdx[0]--;
                        }
                    }
                }

            }
            jo.put("activeTabIndex", selTabIdx[0]);
            jo.put("tabs", tabArray);
        } else {

            jo.put("activeTabIndex", 0);
            JsonObject tabObject = new JsonObject();

            if (visiblePage().getParent() instanceof SplitPanel sp) {
                processSplitView(sp, prunedPages, tabObject, showList);
                tabArray.add(tabObject);
                jo.put("tabs", tabArray);

            } else {

                pageHistoryMap.entrySet().stream().forEach(entry -> {

                    int[] curPageIdx = {entry.getKey().getArrayIndex()}; // selected page in history
                    JsonArray pageArray = new JsonArray();
                    int[] pageNum = {0};
                    entry.getValue().forEach(page -> {
                        if (!prunedPages.contains(page)) {

                            JsonObject jp = new JsonObject();
                            jp.put("url", page.toString());
                            jp.put("showing", showList.contains(page));
                            jp.put("content", page.textPane.current().currentPage().toString());
                            jp.put("pfmode", page.textPane.current().pMode());
                            jp.put("pos", page.getScrollPos());
                            jp.put("contwidth", page.textPane.getContentWidth());
                            jp.put("fetchtime", page.getFetchTime());
                            jp.put("nav", page.textPane.isNavigator);
                            pageArray.add(jp);

                        } else {
                            if (pageNum[0] < curPageIdx[0]) {
                                curPageIdx[0]--;
                            }
                        }
                        pageNum[0]++;
                    });
                    tabObject.put("activePageIndex", curPageIdx[0]);
                    tabObject.put("pages", pageArray);

                });
                tabArray.add(tabObject);
                jo.put("tabs", tabArray);
            }

        }

        return jo;
    }

    private void processSplitView(SplitPanel sp, List<Page> prunedPages, JsonObject tabObject, List<Page> showList) {
        Page lp = sp.getLeftPage();
        Page rp = sp.getRightPage();
        record PaneRes(int activeIdx, JsonArray pageArray) {

        }
        Function<Page, PaneRes> f = pg -> {
            JsonArray pageArray = new JsonArray();
            int[] pageNum = {0};
            int[] curPageIdx = {pg.getArrayIndex()}; // selected page in history

            pageHistoryMap.get(getRootPage(pg)).forEach(page -> {
                if (!prunedPages.contains(page)) {
                    JsonObject jp = new JsonObject();
                    jp.put("url", page.toString());
                    jp.put("showing", showList.contains(page));
                    jp.put("content", page.textPane.current().currentPage().toString());
                    jp.put("pfmode", page.textPane.current().pMode());
                    jp.put("pos", page.getScrollPos());
                    jp.put("contwidth", page.textPane.getContentWidth());
                    jp.put("fetchtime", page.getFetchTime());
                    jp.put("nav", page.textPane.isNavigator);
                    pageArray.add(jp);
                } else {
                    if (pageNum[0] < curPageIdx[0]) {
                        curPageIdx[0]--;
                    }
                }
                pageNum[0]++;
            });

            return new PaneRes(curPageIdx[0], pageArray);

        };
        PaneRes lPane = f.apply(lp);
        PaneRes rPane = f.apply(rp);
        if (lPane.pageArray.isEmpty()) {
            // everything pruned - now just normal pages
            tabObject.put("activePageIndex", rPane.activeIdx);
            tabObject.put("pages", rPane.pageArray); // okay to add empty array if all pruned
        } else if (rPane.pageArray.isEmpty()) {
            tabObject.put("activePageIndex", lPane.activeIdx);
            tabObject.put("pages", lPane.pageArray); // okay to add empty array if all pruned
        } else {
            JsonObject svJson = new JsonObject();
            svJson.put("lidx", lPane.activeIdx);
            svJson.put("lpages", lPane.pageArray);
            svJson.put("ridx", rPane.activeIdx);
            svJson.put("rpages", rPane.pageArray);
            svJson.put("div", sp.getDividerLocation());
            svJson.put("orientation", sp.getOrientation());
            tabObject.put("splitview", svJson);
        }
    }

    public void forEachPage(Consumer<Page> c) {
        pageHistoryMap.entrySet().stream().forEach(entry -> {
            entry.getValue().forEach(page -> {
                c.accept(page);
            });

        });
    }

    public boolean isClickedLink(String link) {
        return clickedLinks.contains(link);
    }

    public void addClickedLink(String link) {
        clickedLinks.add(link);
    }

    private Page addPageToHistory(Page rootPage, Page page, boolean pageVisible) {

        if (rootPage == null) {

            page.setRootPage(Page.ROOT_PAGE);
            ArrayList<Page> histList = new ArrayList<>();
            histList.add(page);

            pageHistoryMap.put(page, histList);
        } else {

            page.setRootPage(rootPage);

            ArrayList<Page> histList = pageHistoryMap.get(rootPage);
            if (histList != null) {
                if (pageVisible) {
                    int histIdx = rootPage.incAndGetArrayIndex(); // should get same result if calling on page.
                    if (histIdx < histList.size()) {
                        List<Page> sl = histList.subList(histIdx, histList.size());
                        for (Page p : sl) {

                            p.textPane.closePlayers();
                        }
                        sl.clear();
                    }
                }
                histList.add(page);
            }
        }

        return page;
    }

    private Page newPage(String url, Page rootPage, boolean addToHistory) {
        Page pb;

        if (addToHistory) {
            if (rootPage == null) {

                pb = new Page(Page.ROOT_PAGE, this, url, currentThemeId);
                ArrayList<Page> histList = new ArrayList<>();
                histList.add(pb);

                pageHistoryMap.put(pb, histList);

            } else {

                pb = new Page(rootPage, this, url, currentThemeId);

                ArrayList<Page> histList = pageHistoryMap.get(rootPage);

                int histIdx = rootPage.incAndGetArrayIndex();
                if (histIdx < histList.size()) {
                    List<Page> sl = histList.subList(histIdx, histList.size());

                    for (Page p : sl) {
                        //System.out.println("removing: " + p);
                        p.textPane.closePlayers();
                    }
                    sl.clear();
                }

                histList.add(pb);

            }
        } else {
            // doesn't have a root page (but may become one later if page load completes)
            pb = new Page(null, this, url, currentThemeId);
        }

        return pb;
    }

    public Page next(Page rootPage) {

        int histIdx = rootPage.getArrayIndex();
        ArrayList<Page> histList = pageHistoryMap.get(rootPage);
        if (histIdx + 1 < histList.size()) {
            histIdx++;
            rootPage.incAndGetArrayIndex();
            return histList.get(histIdx);

        }
        return null;
    }

    public boolean hasNext(Page rootPage) {
        if (rootPage == null) {
            return false;
        }
        int histIdx = rootPage.getArrayIndex();
        ArrayList<Page> histList = pageHistoryMap.get(rootPage);
        return histIdx + 1 < histList.size();
    }

    public Page prev(Page rootPage) {

        int histIdx = rootPage.getArrayIndex();
        ArrayList<Page> histList = pageHistoryMap.get(rootPage);
        if (histIdx > 0) {
            histIdx--;

            rootPage.decAndGetArrayIndex();
            return histList.get(histIdx);

        }
        return null;
    }

    public boolean hasPrev(Page rootPage) {
        return rootPage == null ? false : rootPage.getArrayIndex() > 0;

    }

    private Page getRootPage(Page pb) {
        // this only makes sense if you realize pb.getRootPage() can be null
        return pb.getRootPage() == Page.ROOT_PAGE ? pb : pb.getRootPage(); // returning null means this page has no history (new window/tab)
    }

    public GeminiFrame(String url, String baseUrl, JsonObject savedPage, Rectangle windowBounds, String scrollToHeading, LastTabInfo centerComp) {
        // Ubuntu seems to use the frame icon for the dock icon, using the 64x64 image improves the
        // resolution of the dock image at some cost to the frame image (bad downscaling)
        String pngName = SystemInfo.isWindows ? "alhena_32x32.png" : "alhena_64x64.png";
        URL iconUrl = Alhena.class.getClassLoader().getResource(pngName);
        Image ii = new ImageIcon(iconUrl).getImage();
        setIconImage(ii);

        if (SystemInfo.isMacFullWindowContentSupported) {
            getRootPane().putClientProperty("apple.awt.fullWindowContent", true);
            getRootPane().putClientProperty("apple.awt.transparentTitleBar", true);
            //getRootPane().putClientProperty("apple.awt.windowTitleVisible", false);
        }

        // test to see if db font exists - maybe deleted from system or db moved to another os
        // fonts created with invalid names are created anyway with Dialog font family
        if (saveFont.getFamily().equals("Dialog") && !saveFont.getName().equals("Dialog")) {

            saveFont = new Font("SansSerif", Font.PLAIN, DEFAULT_FONT_SIZE);
            proportionalFamily = "SansSerif";
            monoFontSize = fontSize = DEFAULT_FONT_SIZE;
        }

        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent evt) {

                Alhena.exit(GeminiFrame.this);

            }
        });

        comboBox = new JComboBox();
        // this allows keyboard traversal with ActionListener
        comboBox.putClientProperty("JComboBox.isTableCellEditor", Boolean.TRUE);

        comboBox.setEditable(true);

        comboBox.addActionListener(al -> {
            if (comboBox.getSelectedItem() == null) {
                return;
            }
            if ("comboBoxChanged".equals(al.getActionCommand())) {
                String cbUrl = comboBox.getSelectedItem().toString();

                Object obj = comboBox.getSelectedItem();
                boolean processed = false;
                if (obj instanceof ComboItem ci) {
                    if (ci.supplier != null) {
                        showCustomPage(ci.url, ci.supplier.get());
                        processed = true;
                    }
                }
                if (!processed) {
                    if (CUSTOM_LABELS.contains(cbUrl) && !cbUrl.equals(INFO_LABEL)) {
                        showCustomPage(cbUrl, null);

                    } else {

                        fetchURL(cbUrl, true, null);
                    }
                }
            }
        });

        initComboBox();
        ImageIcon leftIcon = Util.recolorIcon("/left.png", UIManager.getColor("Button.foreground"), 21, 21);
        Font buttonFont = new Font("Noto Emoji Regular", Font.PLAIN, 18);
        backButton = new JButton(leftIcon);

        backButton.setToolTipText(I18n.t("backButtonTip"));
        ImageIcon rightIcon = Util.recolorIcon("/right.png", UIManager.getColor("Button.foreground"), 21, 21);
        forwardButton = new JButton(rightIcon);
        forwardButton.setToolTipText(I18n.t("forwardButtonTip"));

        backButton.setEnabled(false);
        backButton.addActionListener(al -> {
            goBack();
        });

        forwardButton.setEnabled(false);
        forwardButton.addActionListener(al -> {
            goForward();
        });

        ImageIcon refreshIcon = Util.recolorIcon("/refresh.png", UIManager.getColor("Button.foreground"), 21, 21);
        refreshButton = new JButton(refreshIcon);
        refreshButton.setToolTipText(I18n.t("refreshButtonTip"));
        refreshButton.setEnabled(false);
        refreshButton.addActionListener(al -> {
            refresh();
        });
        homeButton = new JButton("🏠");
        homeButton.setToolTipText(I18n.t("homeButtonTip"));
        homeButton.addActionListener(al -> {

            String homePage = Util.getHome();
            if (GeminiFrame.CUSTOM_LABELS.contains(homePage)) {
                showCustomPage(homePage, null);
            } else {
                fetchURL(homePage, false, null);
            }
        });
        homeButton.setFont(buttonFont);

        favButton = new JButton("🔖");
        favButton.setToolTipText(I18n.t("bookmarkButtonTip"));
        favButton.addActionListener(al -> {
            bookmarkPage(false);

        });

        favButton.setFont(buttonFont);

        navPanel = new JPanel(new GridBagLayout());

        Supplier<List<JComponent>> hotButtonSupplier = () -> {
            List<JComponent> items = new ArrayList<>();
            try {
                List<Bookmark> mList = switch (Alhena.hotButtonType) {
                    case 1 ->
                        DB.loadTopBookmarks();
                    case 0 ->
                        DB.loadFolderBookmarks(Alhena.hotFolder);
                    case 2 ->
                        DB.loadUnreadFeeds();
                    default ->
                        List.of();
                };
                mList.stream().forEach(bmark -> {
                    JMenuItem jmi = new JMenuItem(Util.truncate(bmark.label(), 40));
                    jmi.addActionListener(e -> {
                        Object uo = bmark.userObject();
                        if (uo != null && ((Boolean) uo)) {
                            fetchURL(bmark.url(), false, bmark.label());
                        } else {
                            fetchURL(bmark.url(), false, null);
                        }
                    });
                    items.add(jmi);
                });
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            return items;
        };

        hotButton = new PopupMenuButton("🔥", hotButtonSupplier, I18n.t("noHistoryPopupLabel"));
        setHotButtonToolTip();

        hotButton.setFont(buttonFont);
        Supplier<List<JComponent>> outlineSupplier = () -> {
            List<JComponent> items = new ArrayList<>();
            List<String> headings = visiblePage().textPane.getHeadings();
            headings.forEach(h -> {
                String miLabel = Util.truncate(h, 40);
                JMenuItem jmi = new JMenuItem(miLabel);

                jmi.addActionListener(e -> {
                    visiblePage().textPane.scrollToHeading(h);
                    visiblePage().textPane.requestFocusInWindow();

                });
                items.add(jmi);
            });

            return items;
        };
        outlineButton = new PopupMenuButton("📋", outlineSupplier, I18n.t("noHeadersTxt"));
        outlineButton.setToolTipText(I18n.t("docOutlineTip"));
        outlineButton.setFont(buttonFont);

        configNavPanel(false);
        if (SystemInfo.isMacOS) {
            JPanel macPanel = new JPanel(new GridLayout(2, 1));
            titleLabel = new JLabel();

            JPanel centerPanel = new JPanel(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridx = 0;
            gbc.gridy = 0;
            centerPanel.add(titleLabel, gbc);

            macPanel.add(centerPanel);

            macPanel.add(navPanel);
            add(macPanel, BorderLayout.NORTH);

        } else {
            add(navPanel, BorderLayout.NORTH);
        }

        statusField = new JLabel(" ");
        setTmpStatus(Alhena.welcomeMessage);

        menuBar = new JMenuBar();

        fileMenu = new JMenu(I18n.t("fileMenu"));

        fileMenu.add(createMenuItem(I18n.t("openFileItem"), KeyStroke.getKeyStroke(KeyEvent.VK_O, mod), () -> {
            openFile(null);
        }));
        fileMenu.add(createMenuItem(I18n.t("openDirItem"), null, () -> {
            openDir();
        }));

        if (!NATIVE_IMAGE) {
            fileMenu.add(createMenuItem(I18n.t("printItem"), KeyStroke.getKeyStroke(KeyEvent.VK_P, mod), () -> {
                if (!Util.isPrintingAvailable()) {
                    Util.infoDialog(GeminiFrame.this, I18n.t("printDialog"), I18n.t("printDialogMsg"));
                    return;
                }
                GeminiTextPane gtp = visiblePage().textPane;

                Page p = new Page(Page.ROOT_PAGE, this, gtp.getDocURLString(), currentThemeId);
                p.setGopher(visiblePage().isGopher(), visiblePage().isGopherTLS());
                p.setSpartan(visiblePage().isSpartan());
                p.setNex(visiblePage().isNex());
                StringBuilder sb = new StringBuilder(gtp.current().currentPage());
                job = PrinterJob.getPrinterJob();
                job.setJobName("Alhena"); // this might do something somewhere
                PageFormat pf = job.defaultPage();
                p.textPane.setPrintWidth((int) pf.getImageableWidth());
                p.textPane.end(sb.toString(), gtp.current().pMode(), gtp.getDocURLString(), false, true);
                int i = 0;
                boolean openingImages = false;
                for (ClickableRange range : gtp.clickableRegions) {
                    if (range.openImage) {
                        p.textPane.queueLink(i);
                        openingImages = true;
                    }
                    i++;
                }
                if (openingImages) {
                    p.textPane.fetchLink();
                } else {
                    if (gtp.imageOnly()) {
                        Alhena.processURL(gtp.getDocURLString(), p, null, p, false);
                    } else {
                        printIt(p.textPane);
                    }
                }

            }));
        }
        fileMenu.add(new JSeparator());

        closeTabItem = createMenuItem(I18n.t("restoreTabItem"), KeyStroke.getKeyStroke(KeyEvent.VK_T, (mod | KeyEvent.SHIFT_DOWN_MASK)), () -> {
            restoreLastTab();

        });
        closeTabItem.setEnabled(Alhena.lastTabInfo != null && Alhena.lastTabInfo.comp != null);

        fileMenu.add(closeTabItem);

        fileMenu.add(createMenuItem(I18n.t("newTabItem"), KeyStroke.getKeyStroke(KeyEvent.VK_T, mod), () -> {
            newTab("alhena:art", null, null, null);

        }));

        fileMenu.add(createMenuItem(I18n.t("newWindowItem"), KeyStroke.getKeyStroke(KeyEvent.VK_N, mod), () -> {
            String home = Util.getHome();
            Alhena.newWindow(home, home, null, null, null, null);
        }));

        fileMenu.add(createMenuItem(I18n.t("closeTabItem"), KeyStroke.getKeyStroke(KeyEvent.VK_W, mod), () -> {
            if (tabbedPane == null) {
                Alhena.exit(GeminiFrame.this);
            } else {
                int selectedIndex = tabbedPane.getSelectedIndex();
                closeTab(selectedIndex);
            }
        }));
        fileMenu.add(new JSeparator());

        JMenu userMenu = new JMenu(I18n.t("userDataItem"));

        userMenu.add(createMenuItem(I18n.t("exportDataItem"), null, () -> {

            FileNameExtensionFilter filter = new FileNameExtensionFilter("zip files (*.zip)", "zip");
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
            String formattedDate = now.format(formatter);
            File f = Util.getFile(GeminiFrame.this, "alhenadb_" + formattedDate + ".zip", false, "Save", filter, false);
            if (f != null) {

                try {

                    DB.dumpDB(f);
                    Util.infoDialog(GeminiFrame.this, I18n.t("exportDialog"), I18n.t("exportDialogMsg"));

                } catch (Exception ex) {
                    ex.printStackTrace();
                }

            }

        }));

        userMenu.add(createMenuItem(I18n.t("importDataItem"), null, () -> {
            FileNameExtensionFilter filter = new FileNameExtensionFilter("zip files (*.zip)", "zip");
            File f = Util.getFile(GeminiFrame.this, null, true, I18n.t("importFileDialog"), filter, false);
            if (f != null) {
                Util.importData(GeminiFrame.this, f, false, false);
            }
        }));
        if (!NATIVE_IMAGE) {
            userMenu.add(new JSeparator());

            userMenu.add(createMenuItem(I18n.t("syncUploadItem"), null, () -> {
                try {
                    ClientCertInfo ci = DB.getClientCertInfo(SYNC_SERVER);
                    if (ci == null) {

                        String message = MessageFormat.format(I18n.t("syncMissingCertDialogMsg"), SYNC_SERVER);
                        Object r = Util.confirmDialog(GeminiFrame.this, I18n.t("syncMissingCertDialog"), message, JOptionPane.YES_NO_OPTION, null, null);
                        if (r instanceof Integer result) {
                            if (result == JOptionPane.YES_OPTION) {
                                try {
                                    Alhena.createKeyPair(SYNC_SERVER, "sync");
                                } catch (Exception ex) {
                                    ex.printStackTrace();
                                }
                            } else {
                                Util.infoDialog(GeminiFrame.this, I18n.t("syncCanceledDialog"), I18n.t("syncCanceledDialogMsg"));
                                return;
                            }
                        }
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                Object r = Util.confirmDialog(GeminiFrame.this, I18n.t("syncConfirmDialog"), I18n.t("syncConfirmDialogMsg"), JOptionPane.YES_NO_OPTION, null, JOptionPane.WARNING_MESSAGE);
                if (r instanceof Integer result) {
                    if (result == JOptionPane.YES_OPTION) {
                        ClientCertInfo certInfo;
                        try {

                            certInfo = DB.getClientCertInfo(SYNC_SERVER);
                            PrivateKey pk = Alhena.loadPrivateKey(certInfo.privateKey());
                            X509Certificate cert = (X509Certificate) Alhena.loadCertificate(certInfo.cert());
                            File file = File.createTempFile("alhenadb", ".zip");
                            DB.dumpDB(file);
                            File encFile = File.createTempFile("alhenadb", ".enc");

                            Util.encryptFile(file.getAbsolutePath(), encFile.getAbsolutePath(), cert);
                            String hash = Util.hashAndSign(encFile, pk);
                            file.deleteOnExit();
                            encFile.deleteOnExit();

                            String titanUrl = "titan://" + SYNC_SERVER + "/sync;token=alhenasync;mime=application/octet-stream;size=" + encFile.length() + "?hash=" + hash;
                            fetchURL(titanUrl, encFile, false, null, null);

                        } catch (Exception ex) {
                            Util.infoDialog(GeminiFrame.this, I18n.t("syncFailedDialog"), I18n.t("syncFailedDialogMsg") + "\n" + ex.getMessage());
                            ex.printStackTrace();
                        }
                    }
                }

            }));

            userMenu.add(createMenuItem(I18n.t("syncDownloadItem"), null, () -> {
                try {
                    File file = File.createTempFile("alhenadb", ".enc");

                    fetchURL("gemini://" + SYNC_SERVER + "/sync/", file, false, null, null);
                    file.deleteOnExit();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }

            }));
        }
        fileMenu.add(userMenu);

        if (!SystemInfo.isMacOS) {
            fileMenu.add(new JSeparator());
            fileMenu.add(createMenuItem(I18n.t("quitItem"), KeyStroke.getKeyStroke(KeyEvent.VK_Q, mod), () -> {
                Alhena.exit(null);
            }));
        }
        fileMenu.setMnemonic('F');
        menuBar.add(fileMenu);

        viewMenu = new JMenu(I18n.t("viewMenu"));
        viewMenu.setMnemonic('V');

        int osMask = mod | KeyEvent.SHIFT_DOWN_MASK;
        for (String label : CUSTOM_LABELS) {
            KeyStroke ks = null;
            if (!label.equals(INFO_LABEL)) {

                if (label.equals(HISTORY_LABEL)) {
                    ks = KeyStroke.getKeyStroke(KeyEvent.VK_Y, mod);
                } else if (label.equals(BOOKMARK_LABEL)) {
                    ks = KeyStroke.getKeyStroke(KeyEvent.VK_B, mod);
                } else if (label.equals(CERT_LABEL)) {
                    ks = KeyStroke.getKeyStroke(KeyEvent.VK_C, osMask);
                } else if (label.equals(SERVERS_LABEL)) {
                    ks = KeyStroke.getKeyStroke(KeyEvent.VK_S, osMask);
                } else if (label.equals(FEEDS_LABEL)) {
                    ks = KeyStroke.getKeyStroke(KeyEvent.VK_2, mod);
                } else if (label.equals(SUBSCRIPTION_LABEL)) {
                    ks = KeyStroke.getKeyStroke(KeyEvent.VK_3, mod);
                }

                viewMenu.add(createMenuItem(label, ks, () -> {

                    showCustomPage(label, null);

                }));
            }

        }

        viewMenu.add(new JSeparator());

        viewMenu.add(createMenuItem(I18n.t("findItem"), KeyStroke.getKeyStroke(KeyEvent.VK_F, mod), () -> {
            if (Alhena.inlinePrompts && visiblePage().willFitPrompt(I18n.t("findDialogMsg"), false)) {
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

                visiblePage().showInputPrompt(I18n.t("findDialog"), I18n.t("findDialogMsg"), false, null, null, inputPromise);

                loop.enter(); // blocks here on the EDT, but events keep pumping — prompt stays interactive
                if (result[0] != null) {
                    visiblePage().textPane.resetSearch();
                    lastSearch = result[0];
                    visiblePage().textPane.find(result[0], false);

                }
            } else {
                String input = Util.inputDialog(this, I18n.t("findDialog"), I18n.t("findDialogMsg"), false, "", null);
                if (input != null) {
                    visiblePage().textPane.resetSearch();
                    lastSearch = input;
                    visiblePage().textPane.find(input, false);

                }
            }
        }));

        viewMenu.add(createMenuItem(I18n.t("findAgainItem"), KeyStroke.getKeyStroke(KeyEvent.VK_F3, 0), () -> {
            findAgain();
        }));

        viewMenu.add(new JSeparator());

        splitLeftItem = createMenuItem(I18n.t("splitLeftItem"), KeyStroke.getKeyStroke(KeyEvent.VK_E, (mod | KeyEvent.SHIFT_DOWN_MASK)), () -> {
            menuSplit(JSplitPane.HORIZONTAL_SPLIT, true);
        });
        viewMenu.add(splitLeftItem);

        splitRightItem = createMenuItem(I18n.t("splitRightItem"), KeyStroke.getKeyStroke(KeyEvent.VK_R, (mod | KeyEvent.SHIFT_DOWN_MASK)), () -> {
            menuSplit(JSplitPane.HORIZONTAL_SPLIT, false);
        });
        viewMenu.add(splitRightItem);

        splitTopItem = createMenuItem(I18n.t("splitTopItem"), KeyStroke.getKeyStroke(KeyEvent.VK_G, (mod | KeyEvent.SHIFT_DOWN_MASK)), () -> {
            menuSplit(JSplitPane.VERTICAL_SPLIT, true);
        });
        viewMenu.add(splitTopItem);

        splitBottomItem = createMenuItem(I18n.t("splitBottomItem"), KeyStroke.getKeyStroke(KeyEvent.VK_B, (mod | KeyEvent.SHIFT_DOWN_MASK)), () -> {
            menuSplit(JSplitPane.VERTICAL_SPLIT, false);
        });
        viewMenu.add(splitBottomItem);

        closeSplitItem = createMenuItem(I18n.t("closeSplitItem"), KeyStroke.getKeyStroke(KeyEvent.VK_X, (mod | KeyEvent.SHIFT_DOWN_MASK)), () -> {
            removeSplitView();

        });

        closeSplitItem.setEnabled(false);
        viewMenu.add(closeSplitItem);

        menuBar.add(viewMenu);

        addBookmarks();

        addWindowsMenu();

        aboutMenu = new JMenu(I18n.t("helpMenu"));
        aboutMenu.setMnemonic('H');
        if (!SystemInfo.isMacOS) {
            aboutMenu.add(createMenuItem(I18n.t("aboutItem"), null, () -> {
                Util.showAbout(GeminiFrame.this);

            }));
        }
        aboutMenu.add(createMenuItem(I18n.t("homeItem"), null, () -> {

            File file = Util.copyFromJar(Alhena.alhenaHome);
            URI fileUri = file.toURI();

            fetchURL(fileUri.toString(), false, null);

        }));

        aboutMenu.add(createMenuItem(I18n.t("changesItem"), null, () -> {
            fetchURL("gemini://ultimatumlabs.com/alhena_changes.gmi", false, null);
        }));

        aboutMenu.add(createMenuItem(I18n.t("faqItem"), null, () -> {
            fetchURL("gemini://ultimatumlabs.com/alhenafaq.gmi", false, null);
        }));

        aboutMenu.add(createMenuItem(I18n.t("detailsItem"), null, () -> {
            fetchURL("alhena:info", false, null);
        }));

        aboutMenu.add(createMenuItem(I18n.t("commandsItem"), null, () -> {
            fetchURL("alhena:", false, null);
        }));

        menuBar.add(aboutMenu);
        setJMenuBar(menuBar);
        JPanel statusBar = new JPanel(new BorderLayout());
        int offset = Alhena.isHaiku ? 25 : 5;
        statusBar.setBorder(new EmptyBorder(5, 5, 5, offset));
        statusBar.add(statusField, BorderLayout.CENTER);
        dateField = new JLabel(" ");
        statusBar.add(dateField, BorderLayout.EAST);

        add(statusBar, BorderLayout.SOUTH);

        if (windowBounds != null && Util.isOnAnyScreen(windowBounds)) {
            if (SystemInfo.isMacOS) {
                EventQueue.invokeLater(() -> {
                    setBounds(windowBounds);
                    setMinimumSize(new Dimension(320, 200));
                });
                setMinimumSize(new Dimension(0, 0));
            } else {
                setBounds(windowBounds);
                setMinimumSize(new Dimension(320, 200));
            }

        } else {
            setSize(1024, 600);
            setLocationRelativeTo(null);
            setMinimumSize(new Dimension(320, 200));
        }

        if (centerComp != null) {

            if (centerComp.comp instanceof Page page) {

                page.textPane.closed = false;
                page.setVisible(true);

                pageHistoryMap.put(getRootPage(page), centerComp.pageHistory1);

                add(page, BorderLayout.CENTER);

                EventQueue.invokeLater(() -> {

                    setVisible(true);
                    page.textPane.restoreFromCache();
                    page.textPane.requestFocusInWindow();
                    setTitle(createTitle(url, page.textPane.getFirstHeading()));
                    updateComboBox(url);
                });

            } else {
                SplitPanel sp = (SplitPanel) centerComp.comp;
                sp.setFrame(this);

                sp.setVisible(true);
                pageHistoryMap.put(getRootPage(sp.getLeftPage()), centerComp.pageHistory1);
                pageHistoryMap.put(getRootPage(sp.getRightPage()), centerComp.pageHistory2);

                sp.getLeftPage().textPane.closed = false;
                sp.getRightPage().textPane.closed = false;

                add(sp, BorderLayout.CENTER);
                EventQueue.invokeLater(() -> {
                    setVisible(true);
                    sp.getRightPage().textPane.restoreFromCache();
                    sp.getLeftPage().textPane.restoreFromCache();
                    sp.getLeftPage().textPane.requestFocusInWindow();
                    setTitle(createTitle(url, sp.getLeftPage().textPane.getFirstHeading()));
                    updateComboBox(url);
                    //setTitle(createTitle(url, sp.getLeftPage().textPane.getFirstHeading()));
                });

            }

        } else {
            Supplier<Page> r = () -> {
                boolean addToHistory = url != null || baseUrl != null;
                Page pb = newPage(baseUrl, null, addToHistory);
                add(pb, BorderLayout.CENTER);

                setVisible(true);

                // do this so alhena doesn't open behind the terminal when launching from command line on macos
                if (SystemInfo.isMacOS) {
                    setAlwaysOnTop(true);
                    toFront();
                    requestFocus();
                    setAlwaysOnTop(false);
                }

                return pb;
            };

            if (savedPage == null && url != null) {
                init(url, r.get(), scrollToHeading);
            } else {
                if (savedPage.containsKey("lpages")) {
                    restoreSplitView(savedPage);

                } else {
                    setPageInfo(savedPage, r.get());
                }
            }
        }
    }

    public void closeTab(int idx) {
        Object callbackObj = tabbedPane.getClientProperty("JTabbedPane.tabCloseCallback");
        if (callbackObj instanceof IntConsumer callback) {
            callback.accept(idx);

        }
    }

    public String setHotButtonToolTip() {
        switch (Alhena.hotButtonType) {
            case 1 ->
                hotButton.setToolTipText(I18n.t("hotButtonTip"));
            case 2 ->
                hotButton.setToolTipText(I18n.t("ureadFeedsTip"));
            default -> {
                String s = Alhena.hotFolder == null ? "" : Alhena.hotFolder;
                String m = MessageFormat.format(I18n.t("hotButtonFolder"), s);
                hotButton.setToolTipText(m);
            }
        }
        return hotButton.getToolTipText();
    }

    private void menuSplit(int splitType, boolean flip) {
        visiblePage().textPane.isNavigator = true;
        splitView("alhena:art", null, splitType, null, flip, null);
    }

    private void restoreSplitView(JsonObject savedPage) {

        SplitPanel sp = new SplitPanel(this, savedPage.getInteger("orientation"));
        JsonArray lpages = savedPage.getJsonArray("lpages");
        JsonArray rpages = savedPage.getJsonArray("rpages");
        JsonObject lpage = lpages.getJsonObject(0);
        JsonObject rpage = rpages.getJsonObject(0);

        Page lp = newPage(lpage.getString("url"), null, true);
        Page rp = newPage(rpage.getString("url"), null, true);
        sp.setLeftPage(lp);
        sp.setRightPage(rp);
        sp.setDividerLocation(savedPage.getInteger("div"));

        add(sp, BorderLayout.CENTER);
        setVisible(true);
        // do this so alhena doesn't open behind the terminal when launching from command line on macos
        if (SystemInfo.isMacOS) {
            setAlwaysOnTop(true);
            toFront();
            requestFocus();
            setAlwaysOnTop(false);
        }

        setPageInfo(lpage, lp);
        setPageInfo(rpage, rp);

        sp.setFocusedPage(lp);

        BiConsumer<Integer, JsonArray> bc = (idx, pages) -> {
            for (int i = 1; i < pages.size(); i++) {
                JsonObject pge = pages.getJsonObject(i);
                String purl = pge.getString("url");
                if (CUSTOM_LABELS.contains(purl)) {
                    InfoPageInfo pageInfo = new InfoPageInfo(purl, pge.getString("content"));
                    Boolean showing = pge.getBoolean("showing");
                    if (showing == null) {
                        showing = true;
                    }
                    showCustomPage(purl, false, pageInfo, true, showing, pge.getLong("fetchtime"), pge.getInteger("pos"), pge.getBoolean("nav", false));
                } else {
                    fetchURL(purl, null, false, pge, null);
                }
            }
            int currPageIdx = pages.size() - 1;
            while (idx < currPageIdx) {
                goBack();
                currPageIdx--;
            }
        };

        bc.accept(savedPage.getInteger("lidx"), lpages);

        sp.setFocusedPage(rp);
        bc.accept(savedPage.getInteger("ridx"), rpages);

        sp.getLeftPage().textPane.requestFocusInWindow();
    }

    public void configNavPanel(boolean reset) {
        if (reset) {
            navPanel.removeAll();
        }
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new java.awt.Insets(0, 5, 5, 0);
        navPanel.add(backButton, c);
        navPanel.add(forwardButton, c);
        if (!Alhena.compactTB) {
            navPanel.add(refreshButton, c);
        }

        GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(1, 6, 7, 4);

        navPanel.add(comboBox, gridBagConstraints);
        if (!Alhena.compactTB) {
            navPanel.add(hotButton, c);
            navPanel.add(outlineButton, c);
            navPanel.add(homeButton, c);

            GridBagConstraints c1 = new java.awt.GridBagConstraints();
            c1.insets = new java.awt.Insets(0, 5, 5, 5);
            navPanel.add(favButton, c1);
        }
        if (reset) {
            navPanel.revalidate();
        }
    }

    public void goForward() {
        Page vPage = visiblePage();
        Page groupPane = getRootPage(vPage);
        if (hasNext(groupPane)) {
            Page next = next(groupPane);
            String cUrl = next.textPane.getDocURLString();
            updateComboBox(cUrl);
            if (tabbedPane == null || tabbedPane.getSelectedComponent() instanceof SplitPanel) {
                invalidate();
                Container c = vPage.getParent();
                if (c instanceof SplitPanel splitPanel) {
                    next.setVisible(true);
                    splitPanel.replacePage(vPage, next);
                    if (Alhena.stateLoaded) {
                        next.textPane.restoreFromCache();
                    }
                } else {
                    remove(vPage);
                    next.setVisible(true);
                    add(next, BorderLayout.CENTER);
                    if (Alhena.stateLoaded) {
                        next.textPane.restoreFromCache();
                    }
                }

                revalidate();
            } else {
                int idx = tabbedPane.getSelectedIndex();
                tabbedPane.setComponentAt(idx, next);
                if (Alhena.stateLoaded) {
                    next.textPane.restoreFromCache();
                }
            }

            updatePageTheme(next);

            setTitle(createTitle(cUrl, next.textPane.getFirstHeading()));
            backButton.setEnabled(hasPrev(groupPane));
            forwardButton.setEnabled(hasNext(groupPane));
        }

        validate();
        repaint();
        visiblePage().textPane.requestFocusInWindow();
    }

    public void printIt(GeminiTextPane tPane) {
        PageFormat pf = job.defaultPage();
        job.setPrintable(new ViewBasedTextPanePrinter(tPane, pf), pf);
        if (job.printDialog()) {
            try {
                job.print();
                job = null;
            } catch (PrinterException ex) {
                ex.printStackTrace();
            }
        }
    }

    public void goBack() {
        Page vPage = visiblePage();
        Page rootPage = getRootPage(vPage);
        if (hasPrev(rootPage)) {
            Page prev = prev(rootPage);
            String cUrl = prev.textPane.getDocURLString();
            updateComboBox(cUrl);
            if (tabbedPane == null || tabbedPane.getSelectedComponent() instanceof SplitPanel) {
                invalidate();
                Container c = vPage.getParent();
                if (c instanceof SplitPanel splitPanel) {
                    prev.setVisible(true);
                    splitPanel.replacePage(vPage, prev);
                    if (Alhena.stateLoaded) {
                        prev.textPane.restoreFromCache();
                    }
                } else {
                    remove(vPage);
                    prev.setVisible(true);
                    add(prev, BorderLayout.CENTER);
                    if (Alhena.stateLoaded) {
                        prev.textPane.restoreFromCache();
                    }

                }
                revalidate();

            } else {
                int idx = tabbedPane.getSelectedIndex();
                tabbedPane.setComponentAt(idx, prev);
                if (Alhena.stateLoaded) {
                    prev.textPane.restoreFromCache();
                }

            }
            updatePageTheme(prev);

            setTitle(createTitle(cUrl, prev.textPane.getFirstHeading()));
            backButton.setEnabled(hasPrev(rootPage));
            forwardButton.setEnabled(hasNext(rootPage));

        }

        validate();
        repaint();
        visiblePage().textPane.requestFocusInWindow();
    }

    public void goTo(Page tp, int pIdx) {
        Page vPage = visiblePage();
        Page rootPage = getRootPage(tp);
        rootPage.setArrayIndex(pIdx);

        String cUrl = tp.textPane.getDocURLString();
        updateComboBox(cUrl);
        if (tabbedPane == null || tabbedPane.getSelectedComponent() instanceof SplitPanel) {
            invalidate();
            Container c = vPage.getParent();
            if (c instanceof SplitPanel splitPanel) {
                tp.setVisible(true);
                splitPanel.replacePage(vPage, tp);
                if (Alhena.stateLoaded) {
                    tp.textPane.restoreFromCache();
                }
            } else {
                remove(vPage);
                tp.setVisible(true);
                add(tp, BorderLayout.CENTER);
                if (Alhena.stateLoaded) {
                    tp.textPane.restoreFromCache();
                }

            }
            revalidate();

        } else {
            int idx = tabbedPane.getSelectedIndex();
            tabbedPane.setComponentAt(idx, tp);
            if (Alhena.stateLoaded) {
                tp.textPane.restoreFromCache();
            }

        }
        updatePageTheme(tp);

        setTitle(createTitle(cUrl, tp.textPane.getFirstHeading()));
        backButton.setEnabled(hasPrev(rootPage));
        forwardButton.setEnabled(hasNext(rootPage));

        validate();
        repaint();
        visiblePage().textPane.requestFocusInWindow();
    }

    public void findAgain() {
        if (lastSearch == null) {
            return;
        }
        visiblePage().textPane.find(lastSearch, false);

    }

    private void addWindowsMenu() {

        if (settingsMenu != null) {
            settingsMenu.removeAll();
        } else {
            settingsMenu = new JMenu(I18n.t("settingsMenu"));
            settingsMenu.addMenuListener(new MenuListener() {
                @Override
                public void menuSelected(MenuEvent e) {
                    addWindowsMenu();
                }

                @Override
                public void menuDeselected(MenuEvent e) {
                }

                @Override
                public void menuCanceled(MenuEvent e) {
                }
            });
            settingsMenu.setMnemonic('S');
            menuBar.add(settingsMenu);

        }

        JMenu darkThemeMenu = new JMenu(I18n.t("darkThemesItem"));

        JMenu lightThemeMenu = new JMenu(I18n.t("lightThemesItem"));
        ButtonGroup themeGroup = new ButtonGroup();
        String theme = UIManager.getLookAndFeel().getClass().toString();
        theme = theme.substring(theme.lastIndexOf('.') + 1);
        String finalTheme = theme;

        themes.entrySet()
                .stream()
                .sorted(Comparator.comparing(entry -> entry.getValue().label))
                .forEach(entry -> {
                    String key = entry.getKey();
                    ThemeInfo value = entry.getValue();

                    JMenu jm = value.isDark() ? darkThemeMenu : lightThemeMenu;

                    JRadioButtonMenuItem themeItem = new JRadioButtonMenuItem(value.label, key.equals(finalTheme));
                    themeGroup.add(themeItem);
                    jm.add(themeItem);
                    themeItem.addActionListener(al -> {

                        try {

                            DB.insertPref("theme", value.className());
                            Alhena.theme = value.className();
                            Alhena.updateFrames(false, false, true, false);

                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    });

                });
        settingsMenu.add(lightThemeMenu);
        settingsMenu.add(darkThemeMenu);

        int osMask = mod | KeyEvent.SHIFT_DOWN_MASK;
        settingsMenu.add(createMenuItem(I18n.t("fontItem"), KeyStroke.getKeyStroke(KeyEvent.VK_F, osMask), () -> {
            Font defFont = saveFont != null ? saveFont : new Font("SansSerif", Font.PLAIN, DEFAULT_FONT_SIZE);
            Font font = Util.getFont(GeminiFrame.this, defFont, true, true);
            if (font != null) {
                saveFont = font;

                proportionalFamily = font.getName();
                fontSize = font.getSize();
                Alhena.updateFrames(false, false, false, false);

                DB.insertPref("font", font.getName());
                DB.insertPref("fontfamily", proportionalFamily);
                DB.insertPref("fontsize", String.valueOf(fontSize));
                DB.insertPref("monofontsize", String.valueOf(monoFontSize));
            }

        }));
        String emojiPref = DB.getPref("emoji", null);
        emojiPref = emojiPref == null ? "google" : emojiPref;
        boolean macUseNoto = false;
        if (SystemInfo.isMacOS && emojiPref.equals("font")) {
            macUseNoto = Alhena.macUseNoto;
        }

        JMenu emojiMenu = new JMenu(I18n.t("emojiItem"));
        JRadioButtonMenuItem appleItem = new JRadioButtonMenuItem("Apple", emojiPref.equals("apple"));
        if (appleItem.isSelected()) {
            lastSelectedItem = appleItem;
        }
        appleItem.addActionListener(al -> setEmoji("apple", al, false));
        emojiMenu.add(appleItem);
        JRadioButtonMenuItem fbItem = new JRadioButtonMenuItem("Facebook", emojiPref.equals("facebook"));
        if (fbItem.isSelected()) {
            lastSelectedItem = fbItem;
        }
        fbItem.addActionListener(al -> setEmoji("facebook", al, false));
        emojiMenu.add(fbItem);
        JRadioButtonMenuItem googleItem = new JRadioButtonMenuItem("Google", emojiPref.equals("google"));
        if (googleItem.isSelected()) {
            lastSelectedItem = googleItem;
        }
        googleItem.addActionListener(al -> setEmoji("google", al, false));
        emojiMenu.add(googleItem);
        JRadioButtonMenuItem twitterItem = new JRadioButtonMenuItem("Twitter", emojiPref.equals("twitter"));
        if (twitterItem.isSelected()) {
            lastSelectedItem = twitterItem;
        }
        twitterItem.addActionListener(al -> setEmoji("twitter", al, false));
        emojiMenu.add(twitterItem);
        JRadioButtonMenuItem fontItem = new JRadioButtonMenuItem(I18n.t("fontItem"), emojiPref.equals("font") && !macUseNoto);
        if (fontItem.isSelected()) {
            lastSelectedItem = fontItem;
        }
        fontItem.addActionListener(al -> setEmoji("font", al, false));
        emojiMenu.add(fontItem);

        JRadioButtonMenuItem notoItem = null;
        if (SystemInfo.isMacOS) {
            notoItem = new JRadioButtonMenuItem("Noto", emojiPref.equals("font") && macUseNoto);
            if (notoItem.isSelected()) {
                lastSelectedItem = notoItem;
            }
            notoItem.addActionListener(al -> setEmoji("font", al, true));
            emojiMenu.add(notoItem);
        }

        ButtonGroup group = new ButtonGroup();
        group.add(appleItem);
        group.add(fbItem);
        group.add(googleItem);
        group.add(twitterItem);
        group.add(fontItem);
        if (notoItem != null) {
            group.add(notoItem);
        }

        settingsMenu.add(emojiMenu);

        settingsMenu.add(createMenuItem(I18n.t("layoutItem"), KeyStroke.getKeyStroke(KeyEvent.VK_L, osMask), () -> {
            JSlider slider = new JSlider(50, 100, (int) (GeminiTextPane.contentPercentage * 100f));

            slider.setMajorTickSpacing(10);
            slider.setMinorTickSpacing(5);
            slider.setPaintTicks(true);
            slider.setPaintLabels(true);

            slider.setPreferredSize(new Dimension(500, slider.getPreferredSize().height));

            JPanel tabPosPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            tabPosPanel.add(new JLabel(I18n.t("tabPosLabel")));
            String[] items = {I18n.t("tabPosTop"), I18n.t("tabPosBottom"), I18n.t("tabPosLeft"), I18n.t("tabPosRight")};
            JComboBox<String> tabPosCombo = new JComboBox<>(items);
            tabPosCombo.setEditable(false);
            tabPosCombo.setSelectedIndex(tabPosition);
            tabPosPanel.add(tabPosCombo);

            JCheckBox compactCB = new JCheckBox(I18n.t("compactCB"));
            compactCB.setSelected(Alhena.compactTB);

            JCheckBox lineWrapCB = new JCheckBox(I18n.t("lineWrapCB"));
            lineWrapCB.setSelected(GeminiTextPane.wrapPF);
            JCheckBox embedPFCB = new JCheckBox(I18n.t("scrollableCB"));
            JCheckBox imagePFCB = new JCheckBox(I18n.t("pfRenderCB"));
            imagePFCB.setSelected(GeminiTextPane.asciiImage);
            imagePFCB.addActionListener(al -> {
                lineWrapCB.setEnabled(!imagePFCB.isSelected() && !embedPFCB.isSelected());
            });

            JCheckBox showsbCB = new JCheckBox(I18n.t("scrollBarCB"));
            // showsbCB.setToolTipText("Display scrollbar when using scrollable pre-formatted text.");
            showsbCB.setSelected(GeminiTextPane.showSB);

            JCheckBox shadeCB = new JCheckBox(I18n.t("shadeCB"));
            shadeCB.setSelected(GeminiTextPane.shadePF);

            // embedPFCB.setToolTipText("If enabled, hold down 's' to horizontally sroll pre-formatted text.\nDisabling (legacy) can affect where gemtext wraps.");
            embedPFCB.setSelected(GeminiTextPane.embedPF);
            embedPFCB.addActionListener(e -> {
                boolean selected = embedPFCB.isSelected();
                showsbCB.setEnabled(selected);
                shadeCB.setEnabled(selected);
                lineWrapCB.setEnabled(!imagePFCB.isSelected() && !embedPFCB.isSelected());

            });
            lineWrapCB.setEnabled(!imagePFCB.isSelected() && !embedPFCB.isSelected());
            showsbCB.setEnabled(embedPFCB.isSelected());
            shadeCB.setEnabled(embedPFCB.isSelected());

            Object[] comps = {new JLabel(I18n.t("contentWidthLabel")), slider, new JLabel(" "), tabPosPanel, compactCB, lineWrapCB, imagePFCB,
                embedPFCB, showsbCB, shadeCB};
            Object res = Util.inputDialog2(GeminiFrame.this, "Layout", comps, null, false);

            if (res != null) {
                boolean compactTB = compactCB.isSelected();
                boolean updateToolbar = false;
                if (compactTB != Alhena.compactTB) {
                    DB.insertPref("compact", String.valueOf(compactTB));
                    Alhena.compactTB = compactTB;
                    updateToolbar = true;
                }
                tabPosition = tabPosCombo.getSelectedIndex();
                DB.insertPref("tabpos", String.valueOf(tabPosition));
                GeminiTextPane.asciiImage = imagePFCB.isSelected();
                DB.insertPref("asciipf", String.valueOf(GeminiTextPane.asciiImage));
                GeminiTextPane.wrapPF = lineWrapCB.isSelected();
                DB.insertPref("linewrappf", String.valueOf(GeminiTextPane.wrapPF));
                GeminiTextPane.contentPercentage = (float) slider.getValue() / 100f;
                DB.insertPref("contentwidth", String.valueOf(slider.getValue()));
                GeminiTextPane.embedPF = embedPFCB.isSelected();
                DB.insertPref("embedpf", String.valueOf(GeminiTextPane.embedPF));
                GeminiTextPane.showSB = showsbCB.isSelected();
                DB.insertPref("showsb", String.valueOf(GeminiTextPane.showSB));

                GeminiTextPane.shadePF = shadeCB.isSelected();
                DB.insertPref("shadepf", String.valueOf(GeminiTextPane.shadePF));
                Alhena.updateFrames(false, false, false, updateToolbar);
            }

        }));

        settingsMenu.add(createMenuItem(I18n.t("stylesItem"), KeyStroke.getKeyStroke(KeyEvent.VK_S, mod), () -> {
            Util.newStyle(GeminiFrame.this);

        }));

        settingsMenu.add(createMenuItem(I18n.t("mediaDialog"), null, () -> {
            JLabel txtLabel = new JLabel(I18n.t("mediaInfoTxt"));
            JPanel inlinePanel = new JPanel(new GridLayout(4, 1));
            JCheckBox vlcCB = new JCheckBox(I18n.t("vlcItem"), Alhena.allowVLC);
            inlinePanel.add(vlcCB);
            JCheckBox streamCB = new JCheckBox(I18n.t("streamingCB"), Alhena.streamVLC);
            streamCB.setEnabled(Alhena.allowVLC);
            JCheckBox bigVisCB = new JCheckBox("Big Visualizer", Alhena.bigVis);
            bigVisCB.setEnabled(Alhena.allowVLC);

            inlinePanel.add(streamCB);
            inlinePanel.add(bigVisCB);
            JPanel visPosPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JLabel visLabel = new JLabel(I18n.t("visCombo"));
            visPosPanel.add(visLabel);
            String[] items = {"Off", "Waveform", "Kaleidoscope", "Bands", "Oscilloscope", "Color Organ", "Ridgeline"};
            JComboBox<String> visCombo = new JComboBox<>(items);
            visCombo.setEditable(false);
            visCombo.setSelectedIndex(0); // TODO:
            visPosPanel.add(visCombo);
            inlinePanel.add(visPosPanel);
            visCombo.setEnabled(Alhena.allowVLC);
            visLabel.setEnabled(Alhena.allowVLC);

            String selectedVis = Alhena.audioVisualizer != null ? Alhena.audioVisualizer : "Off";
            if (selectedVis.equals("ColorOrgan")) { // ugh. backward compatibility
                selectedVis = "Color Organ";
            }
            visCombo.setSelectedItem(selectedVis);

            JLabel extLabel = new JLabel(I18n.t("mediaCmdTxt"));
            JTextField extField = new JTextField(50);
            extField.setEnabled(!Alhena.allowVLC);
            if (Alhena.playerCommand != null) {
                extField.setText(Alhena.playerCommand);
            }
            extLabel.setEnabled(!Alhena.allowVLC);
            vlcCB.addActionListener(e -> {
                boolean selected = vlcCB.isSelected();
                streamCB.setEnabled(selected);
                bigVisCB.setEnabled(selected);
                visCombo.setEnabled(selected);
                visLabel.setEnabled(selected);
                extField.setEnabled(!selected);
                extLabel.setEnabled(!selected);

            });
            Object[] comps = {txtLabel, new JLabel(" "), inlinePanel, new JLabel(" "), extLabel, extField};
            Object res = Util.inputDialog2(GeminiFrame.this, I18n.t("mediaDialog"), comps, null, false);
            if (res != null) {
                Alhena.allowVLC = vlcCB.isSelected();
                DB.insertPref("allowvlc", String.valueOf(Alhena.allowVLC));

                Alhena.streamVLC = streamCB.isSelected();
                DB.insertPref("streamvlc", String.valueOf(Alhena.streamVLC));

                Alhena.bigVis = bigVisCB.isSelected();
                DB.insertPref("bigvis", String.valueOf(Alhena.bigVis));

                setVisualizer((String) visCombo.getSelectedItem());
                String cmd = extField.getText();
                if (cmd != null) {
                    if (cmd.isBlank()) {
                        Alhena.playerCommand = null;
                    } else {
                        Alhena.playerCommand = cmd;
                    }
                    DB.insertPref("playercommand", Alhena.playerCommand);
                }
            }
        }));

        settingsMenu.add(createMenuItem(I18n.t("hotButton"), KeyStroke.getKeyStroke(KeyEvent.VK_H, osMask), () -> {
            JPanel inlinePanel = new JPanel(new GridLayout(4, 1));
            inlinePanel.add(new JLabel(I18n.t("hotButtonTxt")));
            JRadioButton top20CB = new JRadioButton(I18n.t("hotButtonCB"), Alhena.hotButtonType == 1);
            inlinePanel.add(top20CB);

            JRadioButton feedsCB = new JRadioButton(I18n.t("ureadFeedsRadio"), Alhena.hotButtonType == 2);
            inlinePanel.add(feedsCB);

            JPanel hotPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
            JRadioButton bmrkCB = new JRadioButton(I18n.t("bookmrkFolderLabel"), Alhena.hotButtonType == 0);
            hotPanel.add(bmrkCB);

            ButtonGroup bg = new ButtonGroup();
            bg.add(top20CB);
            bg.add(feedsCB);
            bg.add(bmrkCB);

            List<String> folders;
            try {
                folders = DB.bookmarkFolders();
            } catch (SQLException ex) {
                folders = new ArrayList<>();
                ex.printStackTrace();
            }

            if (folders.isEmpty()) {
                folders.add("ROOT");
            }

            String[] items = folders.toArray(String[]::new);
            JComboBox<String> bmrkCombo = new JComboBox<>(items);
            bmrkCombo.setEditable(false);
            bmrkCombo.setSelectedIndex(0); // TODO:
            hotPanel.add(bmrkCombo);
            inlinePanel.add(hotPanel);
            bmrkCombo.setEnabled(bmrkCB.isSelected());

            bmrkCombo.setSelectedItem(Alhena.hotFolder);
            String selItem = (String) bmrkCombo.getSelectedItem();
            if (selItem != null && !selItem.equals(Alhena.hotFolder)) {
                bmrkCombo.setSelectedIndex(-1);
            }

            bmrkCB.addActionListener(e -> {
                boolean selected = bmrkCB.isSelected();
                bmrkCombo.setEnabled(selected);
            });
            top20CB.addActionListener(e -> {
                boolean selected = top20CB.isSelected();
                bmrkCombo.setEnabled(!selected);

            });
            feedsCB.addActionListener(e -> {
                boolean selected = feedsCB.isSelected();
                bmrkCombo.setEnabled(!selected);
            });
            Object[] comps = {inlinePanel};
            Object res = Util.inputDialog2(GeminiFrame.this, I18n.t("hotButton"), comps, null, false);
            if (res != null) {
                if (top20CB.isSelected()) {
                    Alhena.hotButtonType = 1;
                } else if (feedsCB.isSelected()) {
                    Alhena.hotButtonType = 2;
                } else {
                    Alhena.hotButtonType = 0;
                    Alhena.hotFolder = (String) bmrkCombo.getSelectedItem();
                    if (Alhena.hotFolder == null) {
                        Alhena.hotButtonType = 1;
                        Util.infoDialog(GeminiFrame.this, I18n.t("infoLabel"), I18n.t("bmAlertkDialogTxt"));
                    }

                }
                setHotButtonToolTip();
                DB.insertPref("hotbuttontype", String.valueOf(Alhena.hotButtonType));
                DB.insertPref("hotfolder", Alhena.hotFolder);

            }
        }));

        settingsMenu.add(createMenuItem("ImageMagick", null, () -> {
            JPanel inlinePanel = new JPanel(new GridLayout(4, 1));
            inlinePanel.add(new JLabel("Enter path to ImageMagick executable"));

            JTextField pathField = new JTextField();
            if (Alhena.magickPath != null) {
                pathField.setText(Alhena.magickPath);
            }
            inlinePanel.add(pathField);
            inlinePanel.add(new JLabel("Enter comma-delimited list of image file extensions"));
            JTextField extField = new JTextField();
            if (Alhena.magickExtensions != null) {
                extField.setText(Alhena.magickExtensions);
            }
            inlinePanel.add(extField);

            Object[] comps = {inlinePanel};
            Object res = Util.inputDialog2(GeminiFrame.this, "ImageMagick", comps, null, false);
            if (res != null) {
                String pf = pathField.getText();
                if (!pf.isBlank()) {
                    if (!new File(pf).exists()) {
                        Util.infoDialog(this, "Not Found", "Invalid path to ImageMagick");
                        return;
                    }
                    Alhena.magickPath = pf;
                    String exts = extField.getText();
                    Alhena.magickExtensions = exts;

                    Alhena.addExtensions(exts);
                    DB.insertPref("magickpath", Alhena.magickPath);
                    DB.insertPref("magickext", Alhena.magickExtensions);

                } else {
                    DB.insertPref("magickpath", null);
                }
            }
        }));

        settingsMenu.add(new JSeparator());
        JCheckBoxMenuItem smoothItem = new JCheckBoxMenuItem(I18n.t("smoothScrollingItem"), Alhena.smoothScrolling);
        smoothItem.addItemListener(ae -> {

            boolean smoothScrolling = !Alhena.smoothScrolling; // toggle
            forEachPage(page -> {
                if (smoothScrolling) {
                    page.textPane.setupAdaptiveScrolling();
                } else {
                    page.textPane.removeAdaptiveScrolling();
                }

            });
            DB.insertPref("smoothscrolling", String.valueOf(smoothScrolling));
            Alhena.smoothScrolling = smoothScrolling;

        });

        JCheckBoxMenuItem emphasisItem = new JCheckBoxMenuItem(I18n.t("gemtextEmphasisItem"), Alhena.emphasisMarkers);
        emphasisItem.addItemListener(ae -> {

            Alhena.emphasisMarkers = !Alhena.emphasisMarkers;
            if (Alhena.emphasisMarkers && Alhena.emphasisWarning) {

                JCheckBox selCB = new JCheckBox(I18n.t("emphasisDoNotShowCB"));
                Object[] comps = {I18n.t("emphasisWarningTxt"), " ", selCB};
                Object r = Util.confirmDialog(GeminiFrame.this, I18n.t("emphasisWarningDialog"), comps, JOptionPane.YES_NO_OPTION, null, JOptionPane.WARNING_MESSAGE);
                if (r instanceof Integer result) {
                    if (result == JOptionPane.YES_OPTION) {
                        DB.insertPref("emphasismarkers", String.valueOf(Alhena.emphasisMarkers));
                        Alhena.updateFrames(false, false, false, false);
                        if (selCB.isSelected()) {
                            // will not be shown again
                            Alhena.emphasisWarning = false;
                            DB.insertPref("emphasiswarning", String.valueOf(false));
                        }

                    } else {
                        emphasisItem.setSelected(false);
                        Alhena.emphasisMarkers = false;
                    }
                }
            } else {
                DB.insertPref("emphasismarkers", String.valueOf(Alhena.emphasisMarkers));
                Alhena.updateFrames(false, false, false, false);
            }

        });

        JCheckBoxMenuItem browserItem = new JCheckBoxMenuItem(I18n.t("browserItem"), !Alhena.useBrowser);
        browserItem.addItemListener(ae -> {

            Alhena.useBrowser = !Alhena.useBrowser;

            DB.insertPref("browser", String.valueOf(Alhena.useBrowser));

        });

        JCheckBoxMenuItem fcItem = new JCheckBoxMenuItem(I18n.t("nativeChooserItem"), Alhena.systemFileChooser);
        fcItem.addItemListener(ae -> {

            Alhena.systemFileChooser = !Alhena.systemFileChooser;

            DB.insertPref("systemchooser", String.valueOf(Alhena.systemFileChooser));

        });

        JCheckBoxMenuItem restoreItem = new JCheckBoxMenuItem(I18n.t("restoreTabsItem"), Alhena.restoreTabs);
        restoreItem.addItemListener(ae -> {

            Alhena.restoreTabs = !Alhena.restoreTabs;

            DB.insertPref("restoretabs", String.valueOf(Alhena.restoreTabs));

        });

        JCheckBoxMenuItem inlinePromptsItem = new JCheckBoxMenuItem(I18n.t("inlinePromptsItem"), Alhena.inlinePrompts);
        inlinePromptsItem.addItemListener(ae -> {

            Alhena.inlinePrompts = !Alhena.inlinePrompts;

            DB.insertPref("inlineprompts", String.valueOf(Alhena.inlinePrompts));

        });

        JCheckBoxMenuItem gradientItem = new JCheckBoxMenuItem(I18n.t("gradientBGItem"), Alhena.gradientBG);
        gradientItem.addItemListener(ae -> {

            Alhena.gradientBG = !Alhena.gradientBG;

            DB.insertPref("gradiantbg", String.valueOf(Alhena.gradientBG));
            Alhena.updateFrames(false, false, false, false); // can't just repaint as page style needs updating

        });

        JCheckBoxMenuItem inlineItem = new JCheckBoxMenuItem(I18n.t("inlineItem"), Alhena.inlineImages);
        inlineItem.addItemListener(ae -> {

            Alhena.inlineImages = !Alhena.inlineImages;

            DB.insertPref("inlineimages", String.valueOf(Alhena.inlineImages));

        });

        JCheckBoxMenuItem favIconItem = new JCheckBoxMenuItem(I18n.t("favIconItem"), Alhena.favIcon);
        favIconItem.addItemListener(ae -> {

            Alhena.favIcon = !Alhena.favIcon;

            DB.insertPref("favicon", String.valueOf(Alhena.favIcon));

            visiblePage().textPane.repaint();

        });

        JCheckBoxMenuItem dataUrlItem = new JCheckBoxMenuItem(I18n.t("openDataUrlsItem"), Alhena.dataUrl);
        dataUrlItem.addItemListener(ae -> {

            Alhena.dataUrl = !Alhena.dataUrl;

            DB.insertPref("dataurl", String.valueOf(Alhena.dataUrl));

            Alhena.updateFrames(false, false, false, false);

        });

        JCheckBoxMenuItem linkIconItem = new JCheckBoxMenuItem(I18n.t("linkIconsItem"), Alhena.linkIcons);
        linkIconItem.addItemListener(ae -> {

            Alhena.linkIcons = !Alhena.linkIcons;

            DB.insertPref("linkicons", String.valueOf(Alhena.linkIcons));

            Alhena.updateFrames(false, false, false, false);

        });

        JCheckBoxMenuItem scrollSizeItem = new JCheckBoxMenuItem(I18n.t("bigScrollBarItem"), Alhena.bigScrollBar);
        scrollSizeItem.addItemListener(ae -> {

            Alhena.bigScrollBar = !Alhena.bigScrollBar;

            DB.insertPref("bigscrollbar", String.valueOf(Alhena.bigScrollBar));

            Alhena.updateFrames(false, false, false, false);

        });

        JCheckBoxMenuItem dragScrollItem = new JCheckBoxMenuItem(I18n.t("dragToScrollItem"), GeminiTextPane.dragToScroll);
        dragScrollItem.addItemListener(ae -> {

            GeminiTextPane.dragToScroll = !GeminiTextPane.dragToScroll;

            DB.insertPref("dragscroll", String.valueOf(GeminiTextPane.dragToScroll));

        });

        JCheckBoxMenuItem tabScrollItem = new JCheckBoxMenuItem(I18n.t("tabScrollItem"), Alhena.tabScrolling);
        tabScrollItem.addItemListener(ae -> {

            Alhena.tabScrolling = !Alhena.tabScrolling;
            if (tabbedPane != null) {
                if (Alhena.tabScrolling) {
                    addTabScrolling();
                } else {
                    for (MouseWheelListener l : tabbedPane.getMouseWheelListeners()) {
                        tabbedPane.removeMouseWheelListener(l);
                    }

                }
            }
            DB.insertPref("tabscroll", String.valueOf(Alhena.tabScrolling));

        });

        settingsMenu.add(emphasisItem);
        settingsMenu.add(inlineItem);

        settingsMenu.add(gradientItem);

        settingsMenu.add(favIconItem);
        settingsMenu.add(dataUrlItem);
        settingsMenu.add(linkIconItem);
        if (Alhena.browsingSupported) {
            settingsMenu.add(browserItem);
        }

        settingsMenu.add(fcItem);
        if (Alhena.isHaiku) {
            fcItem.setEnabled(false);
            Alhena.systemFileChooser = false;
        }
        settingsMenu.add(restoreItem);
        settingsMenu.add(inlinePromptsItem);
        settingsMenu.add(new JSeparator());
        settingsMenu.add(smoothItem);
        settingsMenu.add(scrollSizeItem);
        settingsMenu.add(dragScrollItem);
        settingsMenu.add(tabScrollItem);
        settingsMenu.add(new JSeparator());

        JMenuItem geminiItem = new JMenuItem(I18n.t("geminiProxyItem"));
        geminiItem.addActionListener(ae -> {

            String proxy = Util.inputDialog(GeminiFrame.this, I18n.t("geminiProxyItem"), I18n.t("geminiProxyDialogMsg"),
                    false, Alhena.geminiProxy == null ? "" : Alhena.geminiProxy, null);
            if (proxy != null) {
                if (proxy.isBlank()) {
                    Alhena.geminiProxy = null;
                } else {
                    Alhena.geminiProxy = proxy;
                }
                DB.insertPref("geminiproxy", Alhena.geminiProxy);
            }
        });

        JMenuItem proxyItem = new JMenuItem(I18n.t("httpProxyItem"));
        proxyItem.addActionListener(ae -> {

            String proxy = Util.inputDialog(GeminiFrame.this, I18n.t("httpProxyDialog"), I18n.t("httpProxyDialogMsg"),
                    false, Alhena.httpProxy == null ? "" : Alhena.httpProxy, null);
            if (proxy != null) {
                if (proxy.isBlank()) {
                    Alhena.httpProxy = null;
                } else {
                    Alhena.httpProxy = proxy;
                }
                DB.insertPref("httpproxy", Alhena.httpProxy);
            }
        });

        JMenuItem gopherItem = new JMenuItem(I18n.t("gopherProxyItem"));
        gopherItem.addActionListener(ae -> {

            String proxy = Util.inputDialog(GeminiFrame.this, I18n.t("gopherProxyDialog"), I18n.t("gopherProxyDialogMsg"),
                    false, Alhena.gopherProxy == null ? "" : Alhena.gopherProxy, null);
            if (proxy != null) {
                if (proxy.isBlank()) {
                    Alhena.gopherProxy = null;
                } else {
                    Alhena.gopherProxy = proxy;
                }
                DB.insertPref("gopherproxy", Alhena.gopherProxy);
            }
        });

        JMenuItem socksItem = new JMenuItem(I18n.t("socksItem"));
        socksItem.addActionListener(ae -> {
            JCheckBox selCB = new JCheckBox(I18n.t("socksFilterCB"));
            selCB.setSelected(Alhena.socksFilter);
            String proxy = Util.inputDialog(GeminiFrame.this, I18n.t("socksItem"), I18n.t("socksLabel"),
                    false, Alhena.socksProxy == null ? "" : Alhena.socksProxy, selCB);
            if (proxy != null) {
                if (proxy.isBlank()) {
                    Alhena.socksProxy = null;
                } else {
                    Alhena.socksProxy = proxy;
                }

                DB.insertPref("socksproxy", Alhena.socksProxy);
                if (Alhena.socksFilter != selCB.isSelected()) {
                    Alhena.socksFilter = !Alhena.socksFilter;
                    DB.insertPref("socksfilter", String.valueOf(Alhena.socksFilter));
                }
                Alhena.resetConnections();
            }
        });

        JMenuItem tlsItem = new JMenuItem("TLS");
        tlsItem.addActionListener(ae -> {
            JPanel inlinePanel = new JPanel(new GridLayout(2, 1));
            inlinePanel.add(new JLabel("<html>Choose a TLS provider. <b>Changes require restart.</b><br><br>Current Configuration:<br><br>"));

            JPanel cbPanel = new JPanel(new GridLayout(2, 1));
            JRadioButton javaCB = new JRadioButton("Java - PQ key exchange on Java 27+. No PQC status messages.", !Alhena.useBcTls);
            cbPanel.add(javaCB);

            JRadioButton bcCB = new JRadioButton("BouncyCastle - PQ key exchange and PQ server certificates on Java 21+. PQC status messages.", Alhena.useBcTls);
            cbPanel.add(bcCB);
            inlinePanel.add(cbPanel);

            ButtonGroup bg = new ButtonGroup();
            bg.add(javaCB);
            bg.add(bcCB);

            Object[] comps = {inlinePanel};
            Object res = Util.inputDialog2(GeminiFrame.this, "TLS Provider", comps, null, false);
            if (res != null) {
                //Alhena.useBcTls = bcCB.isSelected();
                boolean result = bcCB.isSelected();
                DB.insertPref("usebctls", String.valueOf(result));
                if (result != Alhena.useBcTls) {

                    Util.infoDialog(GeminiFrame.this, "Restart Required", "Restart Alhena for change to take effect.", JOptionPane.INFORMATION_MESSAGE);
                    //Alhena.exit(null);
                }

            }

        });
        JMenu proxyMenu = new JMenu(I18n.t("networkingMenu"));
        proxyMenu.add(tlsItem);
        proxyMenu.add(geminiItem);
        proxyMenu.add(proxyItem);
        proxyMenu.add(gopherItem);
        proxyMenu.add(socksItem);
        settingsMenu.add(proxyMenu);

        settingsMenu.add(new JSeparator());
        JMenuItem searchItem = new JMenuItem(I18n.t("searchUrlItem"));
        searchItem.addActionListener(ae -> {

            String sUrl = Util.inputDialog(GeminiFrame.this, I18n.t("searchUrlDialog"), I18n.t("searchUrlDialogMsg"),
                    false, Alhena.searchUrl == null ? "" : Alhena.searchUrl, null);
            if (sUrl != null) {
                if (sUrl.isBlank()) {
                    Alhena.searchUrl = null;
                } else {
                    Alhena.searchUrl = sUrl;
                }
                DB.insertPref("searchurl", Alhena.searchUrl);
            }
        });
        settingsMenu.add(searchItem);

    }

    private void setVisualizer(String name) {
        name = name.replace(" ", "");
        DB.insertPref("visualizer", name);
        Alhena.audioVisualizer = name;
    }

    public void setTabPos(int pos) {
        if (tabbedPane != null) {
            int newPos = switch (pos) {
                case 0 ->
                    JTabbedPane.TOP;
                case 1 ->
                    JTabbedPane.BOTTOM;
                case 2 ->
                    JTabbedPane.LEFT;
                default ->
                    JTabbedPane.RIGHT;
            };
            tabbedPane.setTabPlacement(newPos);
            addTabForwardingListener(newPos);
        }
    }

    private void addTabForwardingListener(int newPos) {
        mouseSelectedTab = false;
        GeminiTextPane.initializedTabs.clear();
        if (newPos == JTabbedPane.TOP || newPos == JTabbedPane.BOTTOM) {
            if (tabForwardingListener == null) {
                tabForwardingListener = new KeyAdapter() {
                    @Override
                    public void keyPressed(KeyEvent e) {
                        int key = e.getKeyCode();

                        if (e.isMetaDown() || e.isControlDown() || e.isAltDown()) {
                            return;
                        }

                        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT) {
                            return;
                        }
                        GeminiTextPane textPane = visiblePage().textPane;
                        if (textPane != null) {
                            textPane.dispatchEvent(e);
                            e.consume();
                        }
                    }
                };
                tabbedPane.addKeyListener(tabForwardingListener);
            }
        } else {
            if (tabForwardingListener != null) {
                tabbedPane.removeKeyListener(tabForwardingListener);
                tabForwardingListener = null;
            }
        }
    }

    public void editPage() {

        if (!titanEditorOpen) {
            Page vp = visiblePage();
            URI uri = vp.textPane.getURI();
            if (uri.getScheme() != null && uri.getScheme().equals("gemini")) {
                String port = uri.getPort() != -1 ? ":" + uri.getPort() : "";
                String query = uri.getRawQuery() == null ? "" : "?" + uri.getRawQuery();
                String editUrl = "titan://" + uri.getHost() + port + uri.getPath() + ";edit" + query;
                fetchURL(editUrl, false, null);
            }
        }
    }

    public void updateBookmarks() {
        bookmarkMenu.invalidate();
        addBookmarks();
        bookmarkMenu.validate();
    }

    public void updateWindowsMenu() {
        settingsMenu.invalidate();
        addWindowsMenu();
        settingsMenu.validate();
    }

    // change font after restore
    public void resetFont() {
        proportionalFamily = DB.getPref("fontfamily", "SansSerif");
        String fs = DB.getPref("fontsize", String.valueOf(DEFAULT_FONT_SIZE));
        fontSize = Integer.parseInt(fs);
        String mfs = DB.getPref("monofontsize", String.valueOf(DEFAULT_FONT_SIZE));
        monoFontSize = Integer.parseInt(mfs);
        String dbFont = DB.getPref("font", "SansSerif");
        saveFont = new Font(dbFont, Font.PLAIN, fontSize);
    }

    public static Map<String, String> emojiNameMap = Map.of("apple", "https://github.com/mochaman/alhena/releases/download/v5.3.5/sheet_apple_64.png",
            "facebook", "https://github.com/mochaman/alhena/releases/download/v5.3.5/sheet_facebook_64.png",
            "twitter", "https://github.com/mochaman/alhena/releases/download/v5.3.5/sheet_twitter_64.png",
            "google", "/sheet_google_64.png");

    // called on DB replace - will not be called for 'google' or 'font'
    // never called for sheets not installed
    public void setEmoji(String setName) {
        try {
            String url = emojiNameMap.get(setName);
            String fn = url.substring(url.lastIndexOf('/'));
            File emojiFile = new File(Alhena.alhenaHome + File.separatorChar + fn);
            BufferedImage sheetImage = ImageIO.read(emojiFile);
            GeminiTextPane.setSheetImage(sheetImage);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void setEmoji(String setName, ActionEvent ae, boolean macUseNoto) {
        JRadioButtonMenuItem selected = (JRadioButtonMenuItem) ae.getSource();
        String savedSet = DB.getPref("emoji", null);
        // why not a "noto" value for "emoji" pref? Backwards compatibility with previous versions (also other operating systems on restore)

        boolean savedMacNotoPref = Alhena.macUseNoto;
        if (!setName.equals(savedSet) || macUseNoto != savedMacNotoPref) {

            if (setName.equals("font")) {

                // use font
                GeminiTextPane.setSheetImage(null);
                DB.insertPref("emoji", setName);
                DB.insertPref("macusenoto", String.valueOf(macUseNoto));
                Alhena.macUseNoto = macUseNoto;
                Alhena.updateFrames(false, false, false, false);
                lastSelectedItem = selected;
            } else if (macUseNoto != savedMacNotoPref && setName.equals(savedSet)) {

                Alhena.updateFrames(false, false, false, false);
            } else {
                String url = emojiNameMap.get(setName);
                if (setName.equals("google")) {
                    GeminiTextPane.setSheetImage(Util.loadImage(url));
                    DB.insertPref("emoji", "google");
                    Alhena.updateFrames(false, false, false, false);
                    lastSelectedItem = selected;
                } else {
                    String fn = url.substring(url.lastIndexOf('/'));
                    File emojiFile = new File(Alhena.alhenaHome + File.separatorChar + fn);

                    if (!emojiFile.exists() || Util.getSetSize(setName) != emojiFile.length()) {

                        downloadSpriteSheet(url, emojiFile, setName, selected);
                    } else {
                        try {
                            GeminiTextPane.setSheetImage(ImageIO.read(emojiFile));
                            DB.insertPref("emoji", setName);
                            Alhena.updateFrames(false, false, false, false);
                            lastSelectedItem = selected;
                        } catch (IOException ex) {
                            lastSelectedItem.setSelected(true);
                            ex.printStackTrace();
                        }
                    }
                }
            }
        }

    }

    public void downloadSpriteSheet(String u, File outFile, String setName, JRadioButtonMenuItem selected) {
        visiblePage().setBusy(true);

        new Thread(() -> {

            boolean success = Util.downloadFile(u, outFile);
            if (success) {
                try {
                    BufferedImage setImage = ImageIO.read(outFile);
                    EventQueue.invokeLater(() -> {
                        visiblePage().setBusy(false);

                        DB.insertPref("emoji", setName);

                        GeminiTextPane.setSheetImage(setImage);
                        Alhena.updateFrames(false, false, false, false);
                        lastSelectedItem = selected;

                    });
                } catch (IOException ex) {
                    lastSelectedItem.setSelected(true);
                    ex.printStackTrace();
                }
            } else {
                lastSelectedItem.setSelected(true);
                EventQueue.invokeLater(() -> {
                    visiblePage().setBusy(false);
                    Util.infoDialog(GeminiFrame.this, I18n.t("spriteErrorDialog"), I18n.t("spriteErrorDialogMsg"), JOptionPane.ERROR_MESSAGE);
                });

            }

        }).start();
    }

    private DocumentListener dl;
    private JWindow popup;

    public boolean popupShowing() {
        return popup != null && popup.isShowing();
    }

    public void initComboBox() {
        if (popup != null) {
            popup.dispose();
        }
        popup = new JWindow(this);
        JList<String> suggestionList = new JList<>();
        suggestionList.setFocusable(false);
        popup.setFocusableWindowState(false);
        JScrollPane listSP = new JScrollPane(suggestionList);

        popup.add(listSP);

        JTextField textField = (JTextField) comboBox.getEditor().getEditorComponent();
        popup.setSize(textField.getWidth(), 400);
        popup.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {

                EventQueue.invokeLater(() -> {
                    listSP.getHorizontalScrollBar().setValue(0);
                    listSP.getVerticalScrollBar().setValue(0);
                });
            }
        });
        dl = new DocumentListener() {

            private void update() {
                if (!textField.hasFocus()) {
                    suggestionList.removeAll();
                    popup.dispose();
                    return;
                }
                String text = textField.getText();
                if (text.isEmpty()) {
                    suggestionList.removeAll();
                    popup.dispose();
                    return;
                }

                List<String> matches = DB.loadURLs(text);
                if (matches.isEmpty()) {
                    suggestionList.removeAll();
                    popup.dispose();
                    return;
                }

                suggestionList.setListData(matches.toArray(String[]::new));
                suggestionList.setSelectedIndex(0);

                Point p = textField.getLocationOnScreen();
                popup.setLocation(p.x, p.y + textField.getHeight());
                popup.setSize(textField.getWidth(), 400);

                popup.setVisible(true);
                textField.requestFocusInWindow();

            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                update();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                update();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                update();
            }

        };
        textField.getDocument().addDocumentListener(dl);
        suggestionList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    textField.setText(suggestionList.getSelectedValue());
                    popup.dispose();
                    suggestionList.removeAll();
                    comboBox.actionPerformed(new ActionEvent(comboBox, ActionEvent.ACTION_PERFORMED, null));
                }
            }
        });
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (Alhena.isHaiku && (e.getModifiersEx() & KeyEvent.META_DOWN_MASK) != 0) {
                    // workaround for haiku sending the key to textField even if consumed
                    visiblePage().textPane.requestFocusInWindow();

                }
                if (popup.isVisible()) {
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_DOWN -> {
                            int i = suggestionList.getSelectedIndex();
                            if (i < suggestionList.getModel().getSize() - 1) {
                                suggestionList.setSelectedIndex(i + 1);
                                suggestionList.ensureIndexIsVisible(i + 1);
                            }
                            e.consume();
                        }
                        case KeyEvent.VK_UP -> {
                            int i = suggestionList.getSelectedIndex();
                            if (i > 0) {
                                suggestionList.setSelectedIndex(i - 1);
                                suggestionList.ensureIndexIsVisible(i - 1);
                            }
                            e.consume();
                        }
                        case KeyEvent.VK_ENTER -> {
                            textField.setText(suggestionList.getSelectedValue());

                            popup.dispose();
                            suggestionList.removeAll();
                        }
                        case KeyEvent.VK_ESCAPE -> {

                            popup.dispose();
                            suggestionList.removeAll();
                        }
                        default -> {
                        }
                    }
                }
            }
        });
        textField.setFocusTraversalKeysEnabled(false);
        InputMap im = textField.getInputMap(JComponent.WHEN_FOCUSED);
        ActionMap am = textField.getActionMap();
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_TAB, 0), "tabOrAccept");
        am.put("tabOrAccept", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (popup.isVisible() && suggestionList.getSelectedValue() != null) {

                    // accept suggestion
                    textField.getDocument().removeDocumentListener(dl);
                    textField.setText(suggestionList.getSelectedValue());
                    textField.getDocument().addDocumentListener(dl);

                    popup.dispose();
                    suggestionList.removeAll();

                } else {
                    KeyboardFocusManager.getCurrentKeyboardFocusManager()
                            .focusNextComponent(textField);
                }
            }
        });
        im.put(KeyStroke.getKeyStroke(
                KeyEvent.VK_TAB, InputEvent.SHIFT_DOWN_MASK),
                "shiftTab");

        am.put("shiftTab", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!popup.isVisible()) {
                    KeyboardFocusManager.getCurrentKeyboardFocusManager()
                            .focusPreviousComponent(textField);
                }
            }
        });
        textField.addMouseListener(new ContextMenuMouseListener());
        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                EventQueue.invokeLater(() -> {
                    textField.selectAll();
                });
            }

            @Override
            public void focusLost(FocusEvent e) {
                EventQueue.invokeLater(() -> {
                    if (popup.isVisible()) {
                        popup.dispose();
                    }
                });
            }
        });
    }

    public void recolorIcons() {
        Color buttonForeground = UIManager.getColor("Button.foreground");
        if (buttonForeground != saveButtonFG) {
            saveButtonFG = buttonForeground;
            ImageIcon refreshIcon = Util.recolorIcon("/refresh.png", buttonForeground, 21, 21);
            refreshButton.setIcon(refreshIcon);
            ImageIcon leftIcon = Util.recolorIcon("/left.png", buttonForeground, 21, 21);
            backButton.setIcon(leftIcon);
            ImageIcon rightIcon = Util.recolorIcon("/right.png", buttonForeground, 21, 21);
            forwardButton.setIcon(rightIcon);
        }
    }

    public void setMenuItem(MenuItem mi) {
        this.mi = mi;
    }

    public MenuItem getMenuItem() {
        return mi;
    }

    // don't leak this from your constructor says IDE
    private void init(String url, Page page, String scrollToHeading) {
        addClickedLink(url);
        if (CUSTOM_LABELS.contains(url) && !url.equals(INFO_LABEL)) {
            EventQueue.invokeLater(() -> {
                showCustomPage(url, true, null, false, true, null, -1, false);
            });

        } else {
            if (scrollToHeading != null) {
                page.runWhenDone(() -> page.textPane.scrollToHeading(scrollToHeading));
            }
            Alhena.processURL(url, page, null, page, false);
        }
    }

    private void bookmarkPage(boolean newBookmark) {

        if (!newBookmark && visiblePage().textPane.getDocMode() == GeminiTextPane.INFO_MODE) {
            Util.infoDialog(this, I18n.t("invalidBookmarkDialog"), I18n.t("invalidBookmarkDialogMsg"));
            return;
        }

        JTextField labelField = new JTextField();
        labelField.addMouseListener(new ContextMenuMouseListener());
        JTextField urlField = new JTextField();
        urlField.addMouseListener(new ContextMenuMouseListener());
        urlField.setPreferredSize(new Dimension(400, urlField.getPreferredSize().height));
        if (!newBookmark) {
            String subject = visiblePage().textPane.getFirstHeading();

            if (subject != null) {
                labelField.setText(subject);
            }
            urlField.setText(visiblePage().getUrl());
            urlField.setCaretPosition(0);
        }

        JComboBox bmComboBox = new JComboBox();
        List<String> folders;
        try {
            folders = DB.bookmarkFolders();
        } catch (SQLException ex) {
            folders = new ArrayList<>();
        }

        if (!folders.contains("ROOT")) {
            folders.addFirst("ROOT");
        }
        for (String folder : folders) {
            bmComboBox.addItem(folder);
        }

        bmComboBox.setEditable(true);
        bmComboBox.getEditor().getEditorComponent().addMouseListener(new ContextMenuMouseListener());

        Object[] comps = new Object[6];
        comps[0] = I18n.t("bookmarkDialogLabel");
        comps[1] = labelField;
        comps[2] = I18n.t("bookmarkDialogUrl");
        comps[3] = urlField;
        comps[4] = I18n.t("bookmarkDialogFolder");
        comps[5] = bmComboBox;
        Object res = Util.inputDialog2(this, I18n.t("bookmarkDialog"), comps, null, false);
        if (res != null) {

            if (labelField.getText().trim().isEmpty() || ((String) bmComboBox.getSelectedItem()).trim().isEmpty() || urlField.getText().trim().isEmpty()) {
                Util.infoDialog(this, I18n.t("bookmarkRequiredDialog"), I18n.t("bookmarkRequiredDialogMsg"));
            } else {
                try {
                    DB.insertBookmark(labelField.getText().trim(), urlField.getText().trim(), ((String) bmComboBox.getSelectedItem()).trim(), null);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                bookmarkMenu.invalidate();
                addBookmarks();
                bookmarkMenu.validate();
            }
        }
    }

    private void addBookmarks() {
        try {
            List<Bookmark> bookmarks = DB.loadBookmarks();

            if (bookmarkMenu != null) {
                bookmarkMenu.removeAll();
            } else {
                bookmarkMenu = new JMenu(I18n.t("bookmarksMenu"));
                bookmarkMenu.setMnemonic('B');
                menuBar.add(bookmarkMenu);
            }
            bookmarkMenu.add(createMenuItem(I18n.t("newBookmarkItem"), KeyStroke.getKeyStroke(KeyEvent.VK_M, mod), () -> {
                bookmarkPage(true);
            }));
            bookmarkMenu.add(createMenuItem(I18n.t("bookmarkPageItem"), KeyStroke.getKeyStroke(KeyEvent.VK_D, mod), () -> {
                bookmarkPage(false);
            }));
            if (!bookmarks.isEmpty()) {
                bookmarkMenu.add(new JSeparator());
            }
            HashMap<String, JMenu> folders = new HashMap<>();
            bookmarks.forEach(bm -> {
                Runnable r;
                if (CUSTOM_LABELS.contains(bm.url())) {

                    r = () -> showCustomPage(bm.url(), null); // DO NOT LET INFO PAGE GET BOOKMARKED!!!
                } else {
                    r = () -> fetchURL(bm.url(), false, null);
                }
                if (bm.folder().equals("ROOT")) {

                    bookmarkMenu.add(createMenuItem(bm.label(), null, () -> {
                        r.run();
                    }));
                } else {
                    if (!folders.containsKey(bm.folder())) {
                        JMenu newFolder = new JMenu(bm.folder());
                        bookmarkMenu.add(newFolder);
                        folders.put(bm.folder(), newFolder);
                    }
                    folders.get(bm.folder()).add(createMenuItem(bm.label(), null, () -> {
                        r.run();
                    }));
                }
            });

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void fetchURL(String url, boolean searchInput, String scrollToHeading) {
        fetchURL(url, null, searchInput, null, scrollToHeading);
    }

    public void fetchURL(String url, File dataFile, boolean searchInput, JsonObject savedPage, String scrollToHeading) {

        if (CUSTOM_LABELS.contains(url)) {
            return;
        }
        Page currentPB = visiblePage(); // empty page (new tab/window)
        Page rootPage = getRootPage(currentPB);
        if (rootPage != null) {

            if (tabbedPane == null || tabbedPane.getSelectedComponent() instanceof SplitPanel) {

                Page pb = newPage(currentPB.textPane.getDocURLString(), null, false);
                boolean[] first = {true};
                // runnable executes after first block of data received
                Runnable r = () -> {
                    if (first[0]) {
                        first[0] = false;
                        // check to make sure user hasn't changed things in the interim
                        pb.setDataFile(null);
                        Page vp = visiblePage();
                        // need to go deeper as visiblePage() may return the return the "wrong" page in a split view
                        // depending on which side has focus when called
                        Container c = currentPB.getParent();
                        boolean visibleInSplitPanel = false;
                        if (c instanceof SplitPanel sp) {
                            Page lp = sp.getLeftPage();
                            Page rp = sp.getRightPage();
                            visibleInSplitPanel = (currentPB == lp || currentPB == rp) && (vp == lp || vp == rp);
                        }
                        Page histPage = addPageToHistory(getRootPage(currentPB), pb, currentPB == vp || visibleInSplitPanel);

                        if (tabbedPane != null && !(tabbedPane.getSelectedComponent() instanceof SplitPanel)) { // ugh - tab added in interim
                            int idx = tabbedPane.getSelectedIndex();

                            if (tabbedPane.getComponentAt(idx) == currentPB) { // make sure we're on the same tab
                                if (currentPB == vp) {
                                    // transfer busyness
                                    setBusy(false, currentPB);
                                    setBusy(true, histPage);
                                    tabbedPane.setComponentAt(idx, histPage);

                                    refreshNav(histPage);
                                    if (scrollToHeading != null) {
                                        histPage.runWhenDone(() -> histPage.textPane.scrollToHeading(scrollToHeading));
                                    }
                                } else {
                                    histPage.runWhenDone(() -> currentPB.setBusy(false));
                                }

                            } else { // think and refactor
                                if (currentPB == vp) {
                                    // transfer busyness
                                    setBusy(false, currentPB);
                                    setBusy(true, histPage);
                                    tabbedPane.setComponentAt(idx, histPage);
                                    if (scrollToHeading != null) {
                                        histPage.runWhenDone(() -> histPage.textPane.scrollToHeading(scrollToHeading));
                                    }
                                } else {
                                    histPage.runWhenDone(() -> currentPB.setBusy(false));
                                }
                            }
                            return;
                        }

                        if (currentPB == vp || visibleInSplitPanel) {

                            setBusy(false, currentPB);
                            setBusy(true, histPage);
                            invalidate();

                            if (c instanceof SplitPanel splitPanel) {
                                splitPanel.replacePage(currentPB, histPage);
                            } else {
                                remove(currentPB);
                                add(histPage, BorderLayout.CENTER);
                            }
                            revalidate();
                            refreshNav(histPage);
                            if (scrollToHeading != null) {
                                histPage.runWhenDone(() -> histPage.textPane.scrollToHeading(scrollToHeading));
                            }
                        } else {
                            histPage.runWhenDone(() -> currentPB.setBusy(false));
                        }
                        refreshNav(vp);

                    }

                };
                pb.runWhenLoading(r);
                pb.setDataFile(dataFile);
                if (savedPage == null) {
                    Alhena.processURL(url, pb, null, currentPB, searchInput);
                } else {
                    setPageInfo(savedPage, pb);
                }

            } else {
                int currentTabIdx = tabbedPane.getSelectedIndex();

                Page pb = newPage(currentPB.textPane.getDocURLString(), null, false);

                boolean[] first = {true};
                Runnable r = () -> {
                    if (first[0]) {
                        first[0] = false;
                        pb.setDataFile(null);
                        Page histPage = addPageToHistory(getRootPage(currentPB), pb, currentPB == visiblePage());
                        // check to make sure user hasn't changed things in the interim                        
                        if (tabbedPane == null) {
                            return; // tab removed in the interim
                        }
                        int idx = tabbedPane.getSelectedIndex();

                        if (currentTabIdx == idx) { // make sure we're on the same tab
                            if (currentPB == visiblePage()) {
                                // transfer busyness
                                setBusy(false, currentPB);
                                setBusy(true, histPage);
                                tabbedPane.setComponentAt(idx, histPage);

                                refreshNav(histPage);
                                if (scrollToHeading != null) {
                                    histPage.runWhenDone(() -> histPage.textPane.scrollToHeading(scrollToHeading));
                                }
                            } else {
                                histPage.runWhenDone(() -> currentPB.setBusy(false));
                            }

                        } else { // think and refactor
                            if (currentPB == visiblePage()) {
                                // transfer busyness
                                setBusy(false, currentPB);
                                setBusy(true, histPage);
                                tabbedPane.setComponentAt(currentTabIdx, histPage);
                                if (scrollToHeading != null) {
                                    histPage.runWhenDone(() -> histPage.textPane.scrollToHeading(scrollToHeading));
                                }
                            } else {
                                histPage.runWhenDone(() -> currentPB.setBusy(false));
                            }
                        }
                        String frameTitle = createTitle(histPage.textPane.getDocURLString(), histPage.textPane.getFirstHeading());
                        setTitle(frameTitle);

                    }
                };
                pb.runWhenLoading(r);
                pb.setDataFile(dataFile);
                if (savedPage == null) {
                    Alhena.processURL(url, pb, null, currentPB, searchInput);
                } else {
                    setPageInfo(savedPage, pb);
                }
            }
        } else {
            Page nPage = addPageToHistory(null, currentPB, true);
            nPage.setDataFile(dataFile);
            nPage.runWhenLoading(() -> nPage.setDataFile(null));
            if (savedPage == null) {
                Alhena.processURL(url, nPage, null, currentPB, searchInput);
            } else {
                setPageInfo(savedPage, nPage);
            }

        }
    }

    private void gopherLineWrapCheck(String url, JsonObject page, Page p) {
        String path = URI.create(url).getPath();

        if (!path.equals("/")) {
            char type = path.charAt(1);
            if (type == '0') {
                String content = page.getString("content");
                // this matches code in gopher() method in Alhena
                if (content.lines().anyMatch(line -> line.length() > 110)) {
                    p.textPane.setEditorKit(new StyledEditorKit());
                }
            }
        }
    }

    public void setPageInfo(JsonObject page, Page p) {

        String url = page.getString("url");

        try {
            String scheme = URI.create(url).getScheme();
            switch (scheme) {
                case "gophers" -> {
                    gopherLineWrapCheck(url, page, p);
                    p.setGopher(true, true);
                }
                case "gopher" -> {
                    gopherLineWrapCheck(url, page, p);
                    p.setGopher(true, false);
                }
                case "spartan" ->
                    p.setSpartan(true);
                case "nex" -> {
                    p.setNex(true);
                    String content = page.getString("content");
                    if (content.lines().anyMatch(line -> line.length() > 80)) {
                        p.textPane.setEditorKit(new StyledEditorKit());
                    }
                }
                default -> {
                }
            }
        } catch (Exception ex) {
            // ignore - one of the alhena: or cert urls
        }
        p.textPane.savedContentWidth = page.getFloat("contwidth");
        p.setFetchTime(page.getLong("fetchtime"));
        p.textPane.isNavigator = page.getBoolean("nav", false);

        Boolean showing = page.getBoolean("showing");
        if (showing == null || showing) {
            p.textPane.end(page.getString("content"), page.getBoolean("pfmode"), url, false);
            p.setScrollPos(page.getInteger("pos"));
        } else {
            p.textPane.cachePage(page.getString("content"), page.getBoolean("pfmode"), url, page.getInteger("pos"));
        }
        updateComboBox(url);

    }

    public record ThemeInfo(String className, String label, boolean isDark) {

    }

    public void refresh() {
        refresh(true);
    }

    public void refresh(boolean reposition) {
        Page visiblePage = visiblePage();

        visiblePage.textPane.getDocURL().ifPresent(cURL -> {
            visiblePage.textPane.resetLastClicked();
            visiblePage.setFetchTime(System.currentTimeMillis());
            switch (visiblePage.textPane.getDocMode()) {
                case GeminiTextPane.SUBSCRIPTION_MODE -> {
                    int sp = visiblePage.getScrollPos();
                    loadSubscriptions(visiblePage.textPane, visiblePage, null, true, -1);
                    // use invokeLater because loadFeed uses background thread that posts to EDT
                    if (reposition) {
                        EventQueue.invokeLater(() -> visiblePage.setScrollPos(sp));
                    }
                }
                case GeminiTextPane.FEED_MODE -> {
                    int sp = visiblePage.getScrollPos();
                    loadFeeds(visiblePage.textPane, visiblePage, null, true, -1);
                    // use invokeLater because loadFeed uses background thread that posts to EDT
                    if (visiblePage.textPane.showingAllFeeds) {
                        visiblePage.textPane.showingAllFeeds = false;
                    } else if (reposition) {
                        EventQueue.invokeLater(() -> visiblePage.setScrollPos(sp));
                    }
                }
                case GeminiTextPane.HISTORY_MODE ->
                    loadHistory(visiblePage.textPane, visiblePage, null, true, -1);
                case GeminiTextPane.BOOKMARK_MODE -> {
                    int sp = visiblePage.getScrollPos();
                    loadBookmarks(visiblePage.textPane, visiblePage, null, true, -1);
                    if (reposition) {
                        visiblePage.setScrollPos(sp);
                    }
                }
                case GeminiTextPane.CERT_MODE -> {
                    int sp = visiblePage.getScrollPos();
                    loadCerts(visiblePage.textPane, visiblePage, null, true, -1);
                    if (reposition) {
                        visiblePage.setScrollPos(sp);
                    }
                }
                case GeminiTextPane.SERVER_MODE ->
                    loadServers(visiblePage.textPane, visiblePage, null, true, -1);
                case GeminiTextPane.INFO_MODE -> {
                }
                case GeminiTextPane.STYLE_MODE ->
                    loadStyles(visiblePage.textPane, visiblePage, null, true, -1);
                case GeminiTextPane.DEFAULT_MODE -> {
                    if (!cURL.isEmpty()) {
                        int sp = visiblePage.getScrollPos();
                        visiblePage.setStart();
                        Alhena.processURL(cURL, visiblePage, null, visiblePage, false);
                        if (reposition) {
                            EventQueue.invokeLater(() -> visiblePage.setScrollPos(sp));
                        }
                    }
                }
                default -> {
                }

            }

        });
    }

    public void refreshFromCache(Page pb) {

        // on theme change this prevents media from being removed
        // problem is there are theme inconsistencies on these pages (notably media players)
        if (pb.textPane.imageOnly()) {
            return;
        }
        int sp = pb.getScrollPos();
        String url = pb.textPane.getDocURLString();
        CurrentPage res = pb.textPane.current();
        streamChunks(res.currentPage(), 100, url, res.pMode(), pb, sp);

    }

    public void streamChunks(StringBuilder b, int chunkSize, String url, boolean pfMode, Page vp, int pos) {
        if (b == null || b.isEmpty()) {
            return;
        }
        setBusy(true, vp);
        Thread.ofVirtual().start(() -> {
            int idx = 0;
            int totalLength = b.length();
            boolean isFirstChunk = true;

            while (idx < totalLength) {

                int targetEnd = Math.min(idx + chunkSize, totalLength);
                int endIdx = targetEnd;

                if (endIdx < totalLength) {
                    int nextNewline = b.indexOf("\n", endIdx);
                    if (nextNewline != -1) {
                        endIdx = nextNewline + 1;
                    } else {
                        endIdx = totalLength;
                    }
                }

                final int fIdx = idx;
                final int fEndIdx = endIdx;
                final boolean first = isFirstChunk;

                EventQueue.invokeLater(() -> {
                    String chunkText = b.substring(fIdx, fEndIdx);
                    if (first) {
                        vp.textPane.updatePage(chunkText, pfMode, url, false);
                    } else {
                        vp.textPane.addPage(chunkText);
                    }
                });

                isFirstChunk = false;
                idx = endIdx; // move pointer to the start of the next fresh line
            }
            EventQueue.invokeLater(() -> {
                Page groupPane = getRootPage(vp);
                vp.textPane.end();
                backButton.setEnabled(hasPrev(groupPane));
                forwardButton.setEnabled(hasNext(groupPane));
                vp.setScrollPos(pos);
                setBusy(false, vp);
            });
        });
    }

    public void showCustomPage(String label, InfoPageInfo info) {
        showCustomPage(label, false, info, false, true, null, -1, false);
    }

    public void showCustomPage(String label, boolean inPlace, InfoPageInfo info, boolean saved,
            boolean showing, Long fetchTime, int pos, boolean nav) { // probably need custom refresh button handling
        if (info != null && !saved) {
            label = INFO_LABEL; // hack
        }
        Page currentPB = visiblePage();

        Page rootPage = getRootPage(currentPB);
        if (rootPage != null && !inPlace) {

            if (tabbedPane == null) {

                Page pb = newPage(label, null, false);
                if (fetchTime != null) {
                    pb.setFetchTime(fetchTime);
                }
                pb.textPane.isNavigator = nav;
                pb.ignoreStart();
                boolean[] first = {true};
                Runnable r = () -> {
                    if (first[0]) {
                        first[0] = false;
                        Page histPage = addPageToHistory(getRootPage(currentPB), pb, currentPB == visiblePage());
                        if (currentPB == visiblePage()) { // in case something has changed in the interim
                            setBusy(false, currentPB);
                            setBusy(true, histPage);
                            invalidate();
                            Container c = currentPB.getParent();
                            if (c instanceof SplitPanel splitPanel) {
                                splitPanel.replacePage(currentPB, histPage);
                            } else {
                                remove(currentPB);
                                add(histPage, BorderLayout.CENTER);
                            }
                            revalidate();
                            refreshNav(histPage);
                        } else {
                            histPage.runWhenDone(() -> currentPB.setBusy(false));
                        }
                        refreshNav(visiblePage());
                    }

                };
                pb.runWhenLoading(r);
                if (label.equals(SUBSCRIPTION_LABEL)) {
                    loadSubscriptions(pb.textPane, pb, info, showing, pos);
                } else if (label.equals(FEEDS_LABEL)) {
                    loadFeeds(pb.textPane, pb, info, showing, pos);
                } else if (label.equals(HISTORY_LABEL)) {
                    loadHistory(pb.textPane, pb, info, showing, pos);
                } else if (label.equals(BOOKMARK_LABEL)) {
                    loadBookmarks(pb.textPane, pb, info, showing, pos);
                } else if (label.equals(CERT_LABEL)) {
                    loadCerts(pb.textPane, pb, info, showing, pos);
                } else if (label.equals(INFO_LABEL)) {
                    loadInfo(pb.textPane, info);
                } else if (label.equals(SERVERS_LABEL)) {
                    loadServers(pb.textPane, pb, info, showing, pos);
                } else if (label.equals(STYLES_LABEL)) {
                    loadStyles(pb.textPane, pb, info, showing, pos);
                }

            } else {
                int currentTabIdx = tabbedPane.getSelectedIndex();

                Page pb = newPage(label, null, false);
                if (fetchTime != null) {
                    pb.setFetchTime(fetchTime);
                }
                pb.textPane.isNavigator = nav;
                pb.ignoreStart();
                boolean[] first = {true};
                Runnable r = () -> {
                    if (first[0]) {
                        first[0] = false;
                        Page histPage = addPageToHistory(getRootPage(currentPB), pb, currentPB == visiblePage());
                        if (tabbedPane == null) {
                            return; // tab removed in the interim
                        }
                        int idx = tabbedPane.getSelectedIndex();

                        if (currentTabIdx == idx) {
                            if (currentPB == visiblePage()) {
                                setBusy(false, currentPB);
                                setBusy(true, histPage);

                                if (currentPB.getParent() instanceof SplitPanel sp) {
                                    sp.replacePage(currentPB, histPage);
                                } else {
                                    tabbedPane.setComponentAt(idx, histPage);
                                }
                                refreshNav(histPage);
                            } else {
                                histPage.runWhenDone(() -> currentPB.setBusy(false));
                            }
                        } else { // added in to replicated what is the main tab handling. custom pages load too fast to test???
                            if (currentPB == visiblePage()) {

                                setBusy(false, currentPB);
                                setBusy(true, histPage);
                                if (currentPB.getParent() instanceof SplitPanel sp) {
                                    sp.replacePage(currentPB, histPage);
                                } else {
                                    tabbedPane.setComponentAt(currentTabIdx, histPage);
                                }
                            } else {
                                histPage.runWhenDone(() -> currentPB.setBusy(false));
                            }

                        }

                    }
                };
                pb.runWhenLoading(r);

                if (label.equals(SUBSCRIPTION_LABEL)) {
                    loadSubscriptions(pb.textPane, pb, info, showing, pos);
                } else if (label.equals(FEEDS_LABEL)) {
                    loadFeeds(pb.textPane, pb, info, showing, pos);
                } else if (label.equals(HISTORY_LABEL)) {
                    loadHistory(pb.textPane, pb, info, showing, pos);
                } else if (label.equals(BOOKMARK_LABEL)) {
                    loadBookmarks(pb.textPane, pb, info, showing, pos);
                } else if (label.equals(CERT_LABEL)) {
                    loadCerts(pb.textPane, pb, info, showing, pos);
                } else if (label.equals(INFO_LABEL)) {
                    loadInfo(pb.textPane, info);
                } else if (label.equals(SERVERS_LABEL)) {
                    loadServers(pb.textPane, pb, info, showing, pos);
                } else if (label.equals(STYLES_LABEL)) {
                    loadStyles(pb.textPane, pb, info, showing, pos);
                }

            }
        } else {
            Page visiblePB = visiblePage(); // empty page (new tab/window)
            visiblePB.ignoreStart();
            Page nPage = !inPlace ? addPageToHistory(null, visiblePB, true) : visiblePB;
            if (fetchTime != null) {
                nPage.setFetchTime(fetchTime);
            }
            nPage.textPane.isNavigator = nav;

            if (label.equals(SUBSCRIPTION_LABEL)) {
                loadSubscriptions(nPage.textPane, null, info, showing, pos);
            } else if (label.equals(FEEDS_LABEL)) {
                loadFeeds(nPage.textPane, null, info, showing, pos);
            } else if (label.equals(HISTORY_LABEL)) {
                loadHistory(nPage.textPane, null, info, showing, pos);
            } else if (label.equals(BOOKMARK_LABEL)) {
                loadBookmarks(nPage.textPane, nPage, info, showing, pos);
            } else if (label.equals(CERT_LABEL)) {
                loadCerts(nPage.textPane, nPage, info, showing, pos);
            } else if (label.equals(INFO_LABEL)) {
                loadInfo(nPage.textPane, info);
            } else if (label.equals(SERVERS_LABEL)) {
                loadServers(nPage.textPane, null, info, showing, pos);
            } else if (label.equals(STYLES_LABEL)) {
                loadStyles(nPage.textPane, nPage, info, showing, pos);
            }
            setTitle(label);

        }

    }

    public String createTitle(String url, String firstHeading) {
        String shortTitle = DB.getUrlLabel(url);
        if (shortTitle == null) {

            shortTitle = firstHeading;

        }
        if (shortTitle == null || shortTitle.isBlank()) {
            shortTitle = url;
        }
        return shortTitle;
    }

    @Override
    public String getTitle() {
        if (SystemInfo.isMacOS) {
            return titleLabel.getText();
        }
        return super.getTitle();
    }

    @Override
    public void setTitle(String title) {
        title = Util.truncate(title, 70);

        if (SystemInfo.isMacOS) {
            titleLabel.setText(title);
        } else {
            super.setTitle(title);
        }
        if (mi != null) {

            mi.setLabel(title);
        }
        if (tabbedPane != null) {
            int idx = tabbedPane.getSelectedIndex();
            if (idx != -1) {

                tabbedPane.setTitleAt(idx, abbrev(title));
            }
        }
    }

    private void loadBookmarks(GeminiTextPane textPane, Page p, InfoPageInfo info, boolean showing, int pos) {
        try {
            if (tabbedPane != null) { // TODO: might not do anything (see runnable that makes visible)

                tabbedPane.setTitleAt(tabbedPane.getSelectedIndex(), BOOKMARK_LABEL);
            }
            if (info != null) {
                if (showing) {
                    textPane.end(info.content, false, BOOKMARK_LABEL, false);
                    if (pos != -1) {
                        p.setScrollPos(pos);
                    }
                } else {
                    textPane.cachePage(info.content, false, BOOKMARK_LABEL, pos);
                }
            } else {
                List<Bookmark> bookmarks = DB.loadBookmarks();
                if (!bookmarks.isEmpty()) {
                    textPane.updatePage(I18n.t("bookmarksHeading"), false, BOOKMARK_LABEL, true);

                    LinkedHashMap<String, ArrayList<Bookmark>> folders = new LinkedHashMap<>();
                    bookmarks.forEach(bm -> {
                        if (!folders.containsKey(bm.folder())) {
                            folders.put(bm.folder(), new ArrayList<>());
                        }
                        folders.get(bm.folder()).add(bm);

                    });

                    folders.entrySet().stream().forEach(entry -> {
                        if (!entry.getKey().equals("ROOT")) {
                            textPane.addPage("\n##" + entry.getKey() + "\n");
                        } else {
                            textPane.addPage("\n");
                        }
                        entry.getValue().stream().forEach(bm -> {
                            textPane.addPage("=> " + bm.id() + ":" + bm.url() + " " + bm.label() + "\n");
                        });

                    });
                    textPane.end();

                } else {
                    textPane.end(I18n.t("emptyBookmarksHeading"), false, BOOKMARK_LABEL, true);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void loadCerts(GeminiTextPane textPane, Page p, InfoPageInfo info, boolean showing, int pos) {
        try {
            if (tabbedPane != null) { // TODO: might not do anything (see runnable that makes visible)

                tabbedPane.setTitleAt(tabbedPane.getSelectedIndex(), CERT_LABEL);
            }
            if (info != null) {
                if (showing) {
                    textPane.end(info.content, false, CERT_LABEL, false);
                    if (pos != -1) {
                        p.setScrollPos(pos);
                    }
                } else {
                    textPane.cachePage(info.content, false, CERT_LABEL, pos);
                }
            } else {
                List<DBClientCertInfo> certs = DB.loadCerts();
                if (!certs.isEmpty()) {
                    textPane.updatePage(I18n.t("clientCertsHeading"), false, CERT_LABEL, true);

                    LinkedHashMap<Boolean, ArrayList<DBClientCertInfo>> types = new LinkedHashMap<>();
                    certs.forEach(c -> {
                        if (!types.containsKey(c.active())) {
                            types.put(c.active(), new ArrayList<>());
                        }
                        types.get(c.active()).add(c);

                    });

                    Stream.of(true, false) // process in order
                            .filter(types::containsKey) // Ensure key exists
                            .forEach(active -> {
                                String label = active ? I18n.t("clientCertsActiveLabel") : I18n.t("clientCertsInactiveLabel");
                                textPane.addPage("\n## " + label + " Certs\n\n");

                                types.get(active).forEach(cert -> {
                                    try {
                                        X509Certificate xc = (X509Certificate) Alhena.loadCertificate(cert.cert());
                                        X500Principal principal = xc.getSubjectX500Principal();
                                        textPane.addPage("=> " + cert.id() + "," + cert.active() + ":" + cert.domain() + " " + cert.domain() + " [" + principal.getName() + "]\n");
                                    } catch (Exception ex) {
                                        ex.printStackTrace();
                                    }

                                });
                            });

                    textPane.end();

                } else {
                    textPane.end(I18n.t("emptyClientCertsHeading"), false, CERT_LABEL, true);

                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void loadStyles(GeminiTextPane textPane, Page p, InfoPageInfo info, boolean showing, int pos) {
        try {
            if (tabbedPane != null) { // TODO: might not do anything (see runnable that makes visible)

                tabbedPane.setTitleAt(tabbedPane.getSelectedIndex(), STYLES_LABEL);
            }
            if (info != null) {
                if (showing) {
                    textPane.end(info.content, false, STYLES_LABEL, false);
                    if (pos != -1) {
                        p.setScrollPos(pos);
                    }
                } else {
                    textPane.cachePage(info.content, false, STYLES_LABEL, pos);
                }
            } else {
                List<PageStyleInfo> styles = DB.loadStyles();
                if (!styles.isEmpty()) {
                    textPane.updatePage(I18n.t("styleText"), false, STYLES_LABEL, true);

                    LinkedHashMap<String, ArrayList<PageStyleInfo>> types = new LinkedHashMap<>();
                    styles.forEach(psi -> {

                        if (!types.containsKey(psi.scope())) {
                            types.put(psi.scope(), new ArrayList<>());
                        }
                        types.get(psi.scope()).add(psi);

                    });
                    Map<String, String> typeMap = new LinkedHashMap<>();
                    typeMap.put("GLOBAL", "globalLabel");
                    typeMap.put("SCHEME", "schemeLabel");
                    typeMap.put("DOMAIN", "domainLabel");
                    typeMap.put("URL", "urlLabel");
                    typeMap.keySet().stream()
                            //Stream.of("GLOBAL", "SCHEME", "DOMAIN", "URL") // process in order
                            .filter(types::containsKey) // Ensure key exists
                            .forEach(type -> {

                                textPane.addPage("\n## " + I18n.t(typeMap.get(type)) + "\n");
                                types.get(type).forEach(style -> {
                                    String theme = style.theme();
                                    textPane.addPage("\n=> " + style.id() + ":" + style.id() + " [" + style.scopeValue() + "][" + theme + "]\n");

                                });
                            });

                    textPane.end();

                } else {
                    textPane.end(I18n.t("noStylesText"), false, CERT_LABEL, true);

                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void loadInfo(GeminiTextPane textPane, InfoPageInfo info) {

        if (tabbedPane != null) { // TODO: might not do anything (see runnable that makes visible)

            tabbedPane.setTitleAt(tabbedPane.getSelectedIndex(), info.title);
        }

        textPane.end(info.content, true, INFO_LABEL, false);
        textPane.setDocURL(info.title);

        // problem: end already sets comboBox
        updateComboBox(new ComboItem(info.title, () -> {
            return info;
        }));
        setTitle(info.title);

    }

    // lazy way to signal whether to load full history
    public volatile boolean allHistory;

    private void loadHistory(GeminiTextPane textPane, Page p, InfoPageInfo info, boolean showing, int pos) {
        setBusy(true, p);

        if (tabbedPane != null) { // TODO: might not do anything (see runnable that makes visible)

            tabbedPane.setTitleAt(tabbedPane.getSelectedIndex(), HISTORY_LABEL);
        }
        if (info != null) {
            if (showing) {
                textPane.end(info.content, false, HISTORY_LABEL, false);
                if (pos != -1) {
                    p.setScrollPos(pos);
                }
            } else {
                textPane.cachePage(info.content, false, HISTORY_LABEL, pos);
            }
        } else {
            textPane.updatePage(I18n.t("historyHeading"), false, HISTORY_LABEL, true);
            Thread.ofVirtual().start(() -> {
                int[] count = {0};
                try {
                    count[0] = DB.loadHistory(textPane, allHistory);

                } catch (SQLException ex) {
                    ex.printStackTrace();
                }

                EventQueue.invokeLater(() -> {
                    if (count[0] == 0) {
                        textPane.addPage(I18n.t("nothingToSeeLabel"));
                    } else {
                        setTmpStatus(count[0] + " links");
                    }

                    if (p != null) {

                        p.loading();
                    }
                    allHistory = false;
                    textPane.end();
                });

            });
        }
    }

    public boolean loadAllFeeds = false;

    private void loadFeeds(GeminiTextPane textPane, Page p, InfoPageInfo info, boolean showing, int pos) {
        setBusy(true, p);

        if (tabbedPane != null) { // TODO: might not do anything (see runnable that makes visible)

            tabbedPane.setTitleAt(tabbedPane.getSelectedIndex(), FEEDS_LABEL);
        }
        if (info != null) {
            if (showing) {
                textPane.end(info.content, false, FEEDS_LABEL, false);
                if (pos != -1) {
                    p.setScrollPos(pos);
                }
            } else {
                textPane.cachePage(info.content, false, FEEDS_LABEL, pos);
            }
        } else {
            String heading = loadAllFeeds ? I18n.t("allFeedsHeader") : I18n.t("unreadFeedsHeader");
            textPane.updatePage(heading + I18n.t("feedsHeader"), false, FEEDS_LABEL, true);
            Thread.ofVirtual().start(() -> {
                //new Thread(() -> {
                int[] count = {0};
                try {
                    count[0] = DB.loadFeeds(textPane, loadAllFeeds);
                    loadAllFeeds = false;

                } catch (SQLException ex) {
                    ex.printStackTrace();
                }

                EventQueue.invokeLater(() -> {
                    if (count[0] == 0) {
                        textPane.addPage(I18n.t("nothingToSeeLabel"));
                    } else {
                        setTmpStatus(count[0] + " links");
                    }

                    if (p != null) {

                        p.loading();
                    }
                    textPane.end();
                });

            });
        }
    }

    private void loadSubscriptions(GeminiTextPane textPane, Page p, InfoPageInfo info, boolean showing, int pos) {
        setBusy(true, p);

        if (tabbedPane != null) { // TODO: might not do anything (see runnable that makes visible)

            tabbedPane.setTitleAt(tabbedPane.getSelectedIndex(), SUBSCRIPTION_LABEL);
        }
        if (info != null) {
            if (showing) {
                textPane.end(info.content, false, SUBSCRIPTION_LABEL, false);
                if (pos != -1) {
                    p.setScrollPos(pos);
                }
            } else {
                textPane.cachePage(info.content, false, SUBSCRIPTION_LABEL, pos);
            }
        } else {
            //String heading = loadAllFeeds ? "# All Feeds\n" : "# Unread Feeds\n";
            textPane.updatePage(I18n.t("subsHeader"), false, SUBSCRIPTION_LABEL, true);
            Thread.ofVirtual().start(() -> {
                //new Thread(() -> {
                int[] count = {0};
                try {
                    count[0] = DB.loadSubscriptions(textPane);

                } catch (SQLException ex) {
                    ex.printStackTrace();
                }

                EventQueue.invokeLater(() -> {
                    if (count[0] == 0) {
                        textPane.addPage(I18n.t("nothingToSeeLabel"));
                    } else {
                        setTmpStatus(count[0] + " links");
                    }

                    if (p != null) {

                        p.loading();
                    }
                    textPane.end();
                });

            });
        }
    }

    private Timer dateTimer;

    public void setDateField(String msg) {
        // only call on EDT!
        if (dateTimer != null) {
            dateField.setText(msg);
            if (dateTimer.isRunning()) {
                dateTimer.restart();
            } else {
                dateTimer.start();
            }

        } else {

            dateField.setText(msg);
            dateTimer = new Timer(10000, event -> {

                dateField.setText(" ");
            });
            dateTimer.setRepeats(false);
            dateTimer.start();
        }
    }

    public void setTmpStatus(String msg) {
        Runnable r = () -> {

            setStatus(msg);
            Timer timer = new Timer(5000, event -> {
                if (statusField.getText().equals(msg)) {
                    setStatus(" ");
                }
            });
            timer.setRepeats(false);
            timer.start();
        };
        if (!EventQueue.isDispatchThread()) {
            EventQueue.invokeLater(r);
        } else {
            r.run();
        }
    }

    private void loadServers(GeminiTextPane textPane, Page p, InfoPageInfo info, boolean showing, int pos) {
        setBusy(true, p);

        if (tabbedPane != null) { // TODO: might not do anything (see runnable that makes visible)

            tabbedPane.setTitleAt(tabbedPane.getSelectedIndex(), SERVERS_LABEL);
        }
        if (info != null) {
            if (showing) {
                textPane.end(info.content, false, SERVERS_LABEL, false);
                if (pos != -1) {
                    p.setScrollPos(pos);
                }
            } else {
                textPane.cachePage(info.content, false, SERVERS_LABEL, pos);
            }
        } else {
            textPane.updatePage(I18n.t("serversHeading"), false, SERVERS_LABEL, true);
            Thread.ofVirtual().start(() -> {
                int[] count = {0};
                try {
                    count[0] = DB.loadServers(textPane);

                } catch (SQLException ex) {
                    ex.printStackTrace();
                }

                EventQueue.invokeLater(() -> {
                    if (count[0] == 0) {
                        textPane.addPage(I18n.t("nothingToSeeLabel"));
                    } else {
                        setTmpStatus(count[0] + " servers");
                    }

                    if (p != null) {

                        p.loading();
                    }
                    textPane.end();
                });

            });
        }
    }

    public void deleteBookmark(Component f, String id) {
        int bmId = Integer.parseInt(id);
        try {
            Bookmark bm = DB.getBookmark(bmId);
            Object res = Util.confirmDialog(f, I18n.t("deleteBookmarkDialog"), I18n.t("deleteBookmarkDialogMsg") + bm.label(), JOptionPane.YES_NO_OPTION, null, JOptionPane.WARNING_MESSAGE);
            if (res instanceof Integer result) {
                if (result == JOptionPane.YES_OPTION) {
                    DB.deleteBookmark(bmId);
                    refresh(true);
                    Alhena.updateFrames(true, false, false, false);

                }

            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }

    public record InfoPageInfo(String title, String content) {

    }

    public void exportCert(int id, GeminiTextPane textPane) {
        try {
            ClientCertInfo certInfo = DB.getClientCertInfo(id);
            String lf = certInfo.cert().endsWith("\n") ? "" : "\n";
            String pem = certInfo.cert() + lf + certInfo.privateKey();

            showCustomPage(INFO_LABEL, new InfoPageInfo(certInfo.domain().substring(0, certInfo.domain().indexOf("/")).replace(':', '-') + "." + certInfo.id() + ".pem", pem));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deleteCert(int id) {
        try {
            ClientCertInfo certInfo = DB.getClientCertInfo(id);
            X509Certificate xc = (X509Certificate) Alhena.loadCertificate(certInfo.cert());
            X500Principal principal = xc.getSubjectX500Principal();
            Object res = Util.confirmDialog(this, I18n.t("deleteCertDialog"), I18n.t("deleteCertDialogMsg") + certInfo.domain() + " [" + principal.getName() + "]", JOptionPane.YES_NO_OPTION, null, JOptionPane.WARNING_MESSAGE);
            if (res instanceof Integer result) {
                if (result == JOptionPane.YES_OPTION) {

                    DB.deleteClientCert(id);
                    Alhena.closeNetClient(certInfo);

                    refresh();
                    //Util.infoDialog(this, "Delete", "Certificate deleted");

                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    public void toggleCert(int id, boolean active, String url) {
        try {
            URI uri = URI.create(url);
            String prunedUrl = uri.getHost() + ":" + Util.getPort(uri) + uri.getPath();
            DB.toggleCert(id, active, prunedUrl, false);
            ClientCertInfo certInfo = DB.getClientCertInfo(id);
            Alhena.closeNetClient(certInfo);
            refresh();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deleteFromHistory(String url, boolean prompt) {
        String match = null;
        if (prompt) {
            match = Util.inputDialog(this, I18n.t("deleteHistoryDialog"), I18n.t("deleteHistoryDialogMsg"), false);
            if (match == null || match.isBlank()) {
                return;

            } else {
                String message = MessageFormat.format(I18n.t("deleteHistoryConfirmDialogMsg"), match);
                Object res = Util.confirmDialog(this, I18n.t("deleteHistoryConfirmDialog"), message, JOptionPane.YES_NO_OPTION, null, JOptionPane.WARNING_MESSAGE);
                if (res instanceof Integer result) {
                    if (result == JOptionPane.NO_OPTION) {
                        return;
                    }
                }
            }

        }
        try {
            int rowCount = DB.deleteHistory(url, match);
            refresh();
            String verbiage = rowCount == 1 ? I18n.t("linkLabel") + " " : " " + rowCount + " " + I18n.t("linksLabel") + " ";
            Util.infoDialog(this, I18n.t("linksDeleteDialog"), verbiage + I18n.t("linksDeleteDialogMsg"));

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }

    public void clearHistory() {
        try {
            Object res = Util.confirmDialog(this, I18n.t("clearHistoryDialog"), I18n.t("clearHistoryDialogMsg"), JOptionPane.YES_NO_OPTION, null, JOptionPane.WARNING_MESSAGE);
            if (res instanceof Integer result) {
                if (result == JOptionPane.YES_OPTION) {
                    int rowCount = DB.deleteHistory();
                    refresh();
                    String verbiage = rowCount == 0 ? I18n.t("noLinksLabel") + " " : rowCount == 1 ? I18n.t("linkLabel") + " " : rowCount + " " + I18n.t("linksLabel") + " ";
                    Util.infoDialog(this, I18n.t("clearHistoryResultDialog"), verbiage + I18n.t("clearHistoryResultDialogMsg"));

                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void updateBookmark(Component f, String id) {
        int bmId = Integer.parseInt(id);
        try {
            Bookmark bm = DB.getBookmark(bmId);
            JTextField labelField = new JTextField();

            labelField.addMouseListener(new ContextMenuMouseListener());
            labelField.setText(bm.label());

            JTextField urlField = new JTextField();
            urlField.addMouseListener(new ContextMenuMouseListener());
            urlField.setPreferredSize(new Dimension(400, urlField.getPreferredSize().height));
            urlField.setText(bm.url());
            urlField.setCaretPosition(0);

            JComboBox bmComboBox = new JComboBox();

            List<String> folders;
            try {
                folders = DB.bookmarkFolders();
            } catch (SQLException ex) {
                folders = new ArrayList<String>();
            }

            if (!folders.contains("ROOT")) {
                folders.addFirst("ROOT");
            }
            for (String folder : folders) {
                bmComboBox.addItem(folder);
            }
            bmComboBox.setSelectedItem(bm.folder());

            bmComboBox.setEditable(true);

            bmComboBox.getEditor().getEditorComponent().addMouseListener(new ContextMenuMouseListener());

            Object[] comps = new Object[6];
            comps[0] = I18n.t("bookmarkDialogLabel");
            comps[1] = labelField;
            comps[2] = I18n.t("bookmarkDialogUrl");
            comps[3] = urlField;
            comps[4] = I18n.t("bookmarkDialogFolder");
            comps[5] = bmComboBox;
            Object res = Util.inputDialog2(this, I18n.t("newLabel"), comps, null, false);
            if (res != null) {
                if (!labelField.getText().trim().isEmpty() && !((String) bmComboBox.getSelectedItem()).trim().isEmpty() && !urlField.getText().trim().isEmpty()) {
                    DB.updateBookmark(bmId, labelField.getText(), (String) bmComboBox.getSelectedItem(), urlField.getText());
                }
                refresh();
                Alhena.updateFrames(true, false, false, false);
                //EventQueue.invokeLater(() -> refresh());
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }

    public void createCert(URI uri) {
        //int port = uri.getPort() == -1 ? 1965 : uri.getPort();
        String prunedUrl = uri.getHost() + ":" + Util.getPort(uri) + uri.getPath();
        Page page = visiblePage();
        boolean success = Alhena.certRequired(null, uri, page, page.getCert(), null);
        if (success) {
            try {
                ClientCertInfo ci = DB.getClientCertInfo(prunedUrl);

                Alhena.closeNetClient(DB.getClientCertInfo(prunedUrl)); //lazy
                String message = MessageFormat.format(I18n.t("createCertDialogMsg"), uri);
                Util.infoDialog(this, I18n.t("createCertDialog"), message);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            refresh();
        }
    }

    public void importPem(URI uri, File f) {
        String host = uri.getHost();
        if (host == null || !uri.getScheme().equals("gemini")) {
            Util.infoDialog(this, I18n.t("invalidLabel"), I18n.t("invalidSchemeDialogMsg"));
            return;
        }
        if (f == null) {
            FileNameExtensionFilter filter = new FileNameExtensionFilter("PEM files (*.pem)", "pem");
            f = Util.getFile(this, null, true, I18n.t("selectPEMDialog"), filter, false);
        }

        if (f != null) {
            try {
                PemData pemData = Util.extractPemParts(f.getAbsolutePath());
                if (pemData.cert() == null || pemData.key() == null) {
                    Util.infoDialog(this, I18n.t("pemFormatDialog"), I18n.t("pemFormatDialogMsg"));
                } else {
                    //int port = uri.getPort() == -1 ? 1965 : uri.getPort();
                    String prunedUrl = uri.getHost() + ":" + Util.getPort(uri) + uri.getPath();

                    boolean exists = DB.loadCerts().stream().anyMatch(c -> c.cert().equals(pemData.cert()) && c.domain().equals(prunedUrl));
                    if (exists) {
                        Util.infoDialog(this, I18n.t("duplicatePEMDialog"), I18n.t("duplicatePEMDialogMsg") + " " + uri, JOptionPane.WARNING_MESSAGE);
                    } else {
                        ClientCertInfo ci = DB.getClientCertInfo(prunedUrl);
                        if (ci != null) {
                            DB.toggleCert(ci.id(), false, prunedUrl, false); // set existing for host to inactive

                        }

                        DB.insertClientCert(prunedUrl, pemData.cert(), pemData.key(), true, null);

                        Alhena.closeNetClient(DB.getClientCertInfo(prunedUrl)); //lazy
                        String message = MessageFormat.format(I18n.t("pemAddedDialogMsg"), uri);
                        Util.infoDialog(this, I18n.t("pemAddedDialog"), message);
                        refresh();
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

    }

    public void openDir() {
        File file = Util.getFile(this, null, true, I18n.t("openDirDialog"), null, true);
        if (file != null && file.exists()) {
            try {
                URI fileUri = file.toURI();
                fetchURL(fileUri.toString(), false, null);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public void openFile(File file) {

        if (file == null) {
            file = Util.getFile(this, null, true, I18n.t("selectFileDialog"), null, false);
        }

        if (file != null && file.exists()) {
            try {
                URI fileUri = file.toURI();
                fetchURL(fileUri.toString(), false, null);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

    }

    public void savePage(GeminiTextPane textPane, StringBuilder sb, int currentMode) {
        String suggestedName;
        if (currentMode == GeminiTextPane.INFO_MODE) {
            suggestedName = ((ComboItem) comboBox.getSelectedItem()).url;
        } else {
            suggestedName = DB.getUrlLabel(textPane.getDocURLString());
            if (suggestedName != null) {
                suggestedName = suggestedName.replace(' ', '_') + ".gmi";
            }
            if (suggestedName == null) {
                suggestedName = textPane.getFirstHeading();
                if (suggestedName != null) {
                    suggestedName = suggestedName.replace(' ', '_') + ".gmi";
                }
            }
            if (suggestedName == null) {
                suggestedName = "geminipage.gmi";
            }
        }
        FileNameExtensionFilter filter = new FileNameExtensionFilter("gemini files (*.gmi, *.pem)", "gmi", "pem");
        File saveFile = Util.getFile(this, suggestedName, false, I18n.t("saveFileDialog"), filter, false);
        if (saveFile != null) {
            setBusy(true, textPane);

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(saveFile))) {

                if (currentMode != GeminiTextPane.BOOKMARK_MODE && currentMode != GeminiTextPane.CERT_MODE) {
                    bw.write(sb.toString());
                } else {
                    sb.toString().lines().forEach(line -> {
                        if (line.startsWith("=>")) {
                            line = "=> " + line.substring(line.indexOf(":") + 1);
                        }
                        try {
                            bw.write(line + "\n");
                        } catch (IOException ex) {
                            ex.printStackTrace();
                        }
                    });

                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            setBusy(false, textPane);
        }
    }

    public void toggleView(GeminiTextPane textPane, boolean isPlainText) {
        textPane.getHighlighter().removeAllHighlights();
        String url = textPane.getDocURLString();
        CurrentPage res = textPane.current();
        visiblePage().ignoreStart();
        streamChunks(res.currentPage(), 100, url, isPlainText, visiblePage(), -1);
    }

    public void viewServerCert(GeminiTextPane textPane, URI uri) {
        String host = uri.getHost();

        Optional<Page> page = Optional.ofNullable(SwingUtilities.getAncestorOfClass(Page.class, textPane))
                .map(component -> (Page) component);
        X509Certificate pageCert = page.get().getCert();
        if (pageCert == null) {
            Util.infoDialog(GeminiFrame.this, I18n.t("noCertDialog"), I18n.t("noCertDialogMsg"));
        } else {
            InfoPageInfo pageInfo = new InfoPageInfo("servercert: " + host, pageCert.toString());
            showCustomPage(INFO_LABEL, pageInfo);
        }

    }

    private void addTabScrolling() {
        tabbedPane.addMouseWheelListener(e -> { // Only respond if the mouse is over the tab headers
            int tabIndex = tabbedPane.getUI().tabForCoordinate(tabbedPane, e.getX(), e.getY());
            if (tabIndex >= 0) {
                int tabCount = tabbedPane.getTabCount();
                int currentIndex = tabbedPane.getSelectedIndex();
                int rotation = e.getWheelRotation();
                int nextIndex = (currentIndex + rotation + tabCount) % tabCount;
                tabbedPane.setSelectedIndex(nextIndex);
            }
        });
    }

    public void removeSplitView() {
        if (tabbedPane == null) {
            SplitPanel sp = (SplitPanel) visiblePage().getParent();
            Page remainingPage;
            if (visiblePage() == sp.getLeftPage()) {
                remainingPage = sp.getRightPage();
                lastTabInfo = new LastTabInfo(sp.getLeftPage(), pageHistoryMap.get(getRootPage(sp.getLeftPage())), null);
                shutdownPage(sp.getLeftPage(), false);
            } else {
                remainingPage = sp.getLeftPage();
                lastTabInfo = new LastTabInfo(sp.getRightPage(), pageHistoryMap.get(getRootPage(sp.getRightPage())), null);
                shutdownPage(sp.getRightPage(), false);
            }
            closeTabItem.setEnabled(true);
            remove(sp);
            add(remainingPage, BorderLayout.CENTER);
            revalidate();
            splitViewChanged(remainingPage);
            remainingPage.textPane.requestFocusInWindow();
            remainingPage.textPane.isNavigator = false;

        } else {
            SplitPanel sp = (SplitPanel) visiblePage().getParent();
            int idx = tabbedPane.getSelectedIndex();
            String title = tabbedPane.getTitleAt(idx);
            Page remainingPage;
            if (visiblePage() == sp.getLeftPage()) {
                remainingPage = sp.getRightPage();
                lastTabInfo = new LastTabInfo(sp.getLeftPage(), pageHistoryMap.get(getRootPage(sp.getLeftPage())), null);
                shutdownPage(sp.getLeftPage(), false);
            } else {
                remainingPage = sp.getLeftPage();
                lastTabInfo = new LastTabInfo(sp.getRightPage(), pageHistoryMap.get(getRootPage(sp.getRightPage())), null);
                shutdownPage(sp.getRightPage(), false);
            }
            closeTabItem.setEnabled(true);
            sp.remove(remainingPage);
            tabbedPane.remove(idx);
            tabbedPane.insertTab(title, null, newPage("", null, false), null, idx);
            tabbedPane.setSelectedIndex(idx);
            tabbedPane.setComponentAt(idx, remainingPage);

            splitViewChanged(remainingPage);
            remainingPage.requestFocusInWindow();
            remainingPage.textPane.isNavigator = false;

        }
    }

    public void splitView(String url, JsonObject saveSplitView, int orientation, String scrollToHeading, boolean flip, File file) {
        addClickedLink(url);
        if (visiblePage().getParent() instanceof SplitPanel sp) {
            GeminiTextPane ltp = sp.getLeftPage().textPane;
            // can't rely on getFocusedPage() because if a link is clicked quickly there is a temp focus change
            Page focusedPage = ltp.isClicked ? sp.getLeftPage() : sp.getRightPage();

            boolean destRight = focusedPage == sp.getLeftPage();
            Page destPage = destRight ? sp.getRightPage() : sp.getLeftPage();
            Page origPage = destPage == sp.getRightPage() ? sp.getLeftPage() : sp.getRightPage();
            sp.setFocusedPage(destPage);
            destPage.textPane.requestFocusInWindow();
            String resolvedURI;
            if (url.startsWith("alhena:")) {
                resolvedURI = url;
            } else {
                resolvedURI = Util.resolveURI(origPage.textPane.getURI(), url);
            }
            if (CUSTOM_LABELS.contains(url)) {
                showCustomPage(url, null);
            } else {
                fetchURL(resolvedURI, file, false, null, scrollToHeading);
                //fetchURL(resolvedURI, false, scrollToHeading);
            }

        } else if (tabbedPane != null) {
            int idx = tabbedPane.getSelectedIndex();
            Page p = (Page) tabbedPane.getComponentAt(idx);
            String title = tabbedPane.getTitleAt(idx);
            Dimension size = p.getSize();
            tabbedPane.remove(idx);

            tabbedPane.insertTab(title, null, newPage("", null, false), null, idx);
            tabbedPane.setSelectedIndex(idx);

            SplitPanel sp = new SplitPanel(this, orientation);

            // sp.setLeftPage(p);
            String du = p.textPane.getDocURLString();

            Page pb = newPage(du, null, true);

            pb.setThemeId(currentThemeId);
            if (flip) {
                sp.setLeftPage(pb);
                sp.setRightPage(p);
            } else {
                sp.setLeftPage(p);
                sp.setRightPage(pb);
            }

            tabbedPane.setComponentAt(idx, sp);

            if (saveSplitView == null) {
                int span = orientation == JSplitPane.VERTICAL_SPLIT ? size.height : size.width;
                sp.setDividerLocation((int) (span / 2));
                if (scrollToHeading != null) {
                    pb.runWhenDone(() -> pb.textPane.scrollToHeading(scrollToHeading));
                }
                pb.setDataFile(file);
                Alhena.processURL(url, pb, null, p, false);
            } else {
                JsonArray rpages = saveSplitView.getJsonArray("rpages");
                JsonArray lpages = saveSplitView.getJsonArray("lpages");
                JsonObject rpage = rpages.getJsonObject(0);
                setPageInfo(rpage, pb);

                sp.setFocusedPage(p);

                BiConsumer<Integer, JsonArray> bc = (idx2, pages) -> {
                    for (int i = 1; i < pages.size(); i++) {
                        JsonObject pge = pages.getJsonObject(i);
                        String purl = pge.getString("url");
                        if (CUSTOM_LABELS.contains(purl)) {
                            InfoPageInfo pageInfo = new InfoPageInfo(purl, pge.getString("content"));
                            Boolean showing = pge.getBoolean("showing");
                            if (showing == null) {
                                showing = true;
                            }
                            showCustomPage(purl, false, pageInfo, true, showing, pge.getLong("fetchtime"), pge.getInteger("pos"), pge.getBoolean("nav", false));
                        } else {
                            fetchURL(purl, null, false, pge, scrollToHeading);
                        }
                    }
                    int currPageIdx = pages.size() - 1;
                    while (idx2 < currPageIdx) {
                        goBack();
                        currPageIdx--;
                    }
                };

                bc.accept(saveSplitView.getInteger("lidx"), lpages);

                sp.setFocusedPage(pb);
                bc.accept(saveSplitView.getInteger("ridx"), rpages);
                sp.setFocusedPage(p);

                Page leftPage = sp.getLeftPage();
                sp.setFocusedPage(leftPage);
                leftPage.textPane.requestFocusInWindow();
                if (leftPage.textPane.getDocURLString() != null) {
                    // if another tab is immediately selected, the request focus doesn't happen - set title here manually
                    String frameTitle = createTitle(leftPage.textPane.getDocURLString(), leftPage.textPane.getFirstHeading());
                    setTitle(frameTitle);

                }
                sp.setDividerLocation(saveSplitView.getInteger("div"));
            }

        } else {
            Page p = visiblePage();
            Dimension size = p.getSize();
            invalidate();
            Container c = p.getParent();
            c.remove(p);
            SplitPanel sp = new SplitPanel(this, orientation);
            // sp.setLeftPage(p);
            String du = p.textPane.getDocURLString();
            Page pb = newPage(du, null, true);
            pb.setThemeId(currentThemeId);
            if (flip) {
                sp.setLeftPage(pb);
                sp.setRightPage(p);
            } else {
                sp.setLeftPage(p);
                sp.setRightPage(pb);
            }
            c.add(sp, BorderLayout.CENTER);
            pb.requestFocusInWindow();
            int span = orientation == JSplitPane.VERTICAL_SPLIT ? size.height : size.width;
            sp.setDividerLocation((int) (span / 2));
            //sp.setDividerLocation((int) (width / 2));
            revalidate();
            if (scrollToHeading != null) {
                pb.runWhenDone(() -> pb.textPane.scrollToHeading(scrollToHeading));
            }
            pb.setDataFile(file);
            Alhena.processURL(url, pb, null, p, false);

        }
    }

    public void splitViewChanged(Page page) {
        GeminiTextPane textPane = page.textPane;

        textPane.getDocURL().ifPresentOrElse(title1 -> {

            selectComboBoxItem(title1);

        }, () -> {
            selectComboBoxItem("");
        });

        Page rootPage = getRootPage(visiblePage());
        if (rootPage != null) { // NOT 100% ON THIS
            backButton.setEnabled(hasPrev(rootPage));
            forwardButton.setEnabled(hasNext(rootPage));
        } else {
            backButton.setEnabled(false);
            forwardButton.setEnabled(false);
        }
        if (textPane.getDocURLString() != null) {
            String frameTitle = createTitle(textPane.getDocURLString(), textPane.getFirstHeading());
            setTitle(frameTitle);

        }

    }

    private int prevIndex;
    private boolean ignoreTabChange;
    private KeyListener tabForwardingListener = null;
    public boolean mouseSelectedTab;

    public void newTab(String url, JsonObject savedPage, Component restoreComponent, String scrollToHeading) {
        newTab(url, savedPage, restoreComponent, scrollToHeading, false);
    }

    public void newTab(String url, JsonObject savedPage, Component restoreComponent, String scrollToHeading, boolean afterActive) {
        addClickedLink(url);
        if (tabbedPane == null) {
            invalidate();
            tabbedPane = new JTabbedPane();
            if (Alhena.tabScrolling) {
                addTabScrolling();
            }
            int newPos = switch (tabPosition) {
                case 0 ->
                    JTabbedPane.TOP;
                case 1 ->
                    JTabbedPane.BOTTOM;
                case 2 ->
                    JTabbedPane.LEFT;
                default ->
                    JTabbedPane.RIGHT;
            };
            tabbedPane.setTabPlacement(newPos);
            addTabForwardingListener(newPos);

            tabbedPane.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    tabbedPane.requestFocusInWindow();
                    mouseSelectedTab = true;
                    maybeShowPopup(e);
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    maybeShowPopup(e);
                }

                private void maybeShowPopup(MouseEvent e) {
                    if (!e.isPopupTrigger()) {
                        return;
                    }
                    mouseSelectedTab = false;

                    int tabIndex = tabbedPane.indexAtLocation(e.getX(), e.getY());
                    if (tabIndex < 0) {
                        return; // clicked on empty area, not a tab
                    }
                    JPopupMenu popup = new JPopupMenu();
                    JMenuItem closeTabItem = new JMenuItem(I18n.t("closeTabItem"));
                    closeTabItem.addActionListener(al -> {
                        closeTab(tabIndex);
                    });
                    popup.add(closeTabItem);

                    JMenuItem closeTabsItem = new JMenuItem(I18n.t("closeOtherItem"));
                    closeTabsItem.addActionListener(al -> {
                        for (int i = tabbedPane.getTabCount() - 1; i >= 0; i--) {
                            if (i != tabIndex) {
                                closeTab(i);
                            }
                        }
                    });
                    popup.add(closeTabsItem);

                    JMenuItem closeLeftItem = new JMenuItem(I18n.t("closeLeftItem"));
                    closeLeftItem.addActionListener(al -> {
                        for (int i = tabIndex - 1; i >= 0; i--) {
                            closeTab(i);
                        }

                    });
                    popup.add(closeLeftItem);

                    JMenuItem closeRightItem = new JMenuItem(I18n.t("closeRightItem"));
                    closeRightItem.addActionListener(al -> {
                        for (int i = tabbedPane.getTabCount() - 1; i > tabIndex; i--) {
                            closeTab(i);
                        }

                    });
                    popup.add(closeRightItem);

                    JMenuItem newFrameItem = new JMenuItem(I18n.t("moveToWindowItem"));
                    newFrameItem.addActionListener(al -> {
                        closeTab(tabIndex);
                        String url;
                        Component c = lastTabInfo.comp;
                        if (c instanceof Page p) {
                            url = p.getUrl();
                        } else {
                            url = ((SplitPanel) c).getLeftPage().getUrl();
                        }
                        Alhena.newWindow(url, url, null, null, null, lastTabInfo);
                        lastTabInfo = null;

                    });
                    popup.add(newFrameItem);

                    popup.show(e.getComponent(), e.getX(), e.getY());
                }
            });

            tabbedPane.putClientProperty(FlatClientProperties.TABBED_PANE_TAB_CLOSABLE, true);

            tabbedPane.putClientProperty("JTabbedPane.tabCloseCallback",
                    (IntConsumer) tabIndex -> {
                        // close tab here

                        if (tabbedPane.getTabCount() == 2) {
                            prevIndex = 0;
                            GeminiFrame.this.invalidate();
                            ignoreTabChange = true;

                            Component csi = tabbedPane.getComponentAt(tabIndex); // tab we're closing
                            if (csi instanceof Page wp) {
                                Component wc = wp.getWrappedComp();
                                if (wc != null) {
                                    csi = wc;
                                }
                            }
                            if (csi instanceof Page page) {
                                lastTabInfo = new LastTabInfo(page, pageHistoryMap.get(getRootPage(page)), null);
                                shutdownPage(page, true);

                            } else {
                                SplitPanel sp = (SplitPanel) csi;

                                lastTabInfo = new LastTabInfo(sp, pageHistoryMap.get(getRootPage(sp.getLeftPage())), pageHistoryMap.get(getRootPage(sp.getRightPage())));
                                shutdownPage(sp.getLeftPage(), true);
                                shutdownPage(sp.getRightPage(), true);

                            }
                            closeTabItem.setEnabled(true);
                            tabbedPane.remove(tabIndex);

                            Component c = tabbedPane.getSelectedComponent();
                            tabbedPane.remove(c);
                            GeminiFrame.this.remove(tabbedPane);
                            tabForwardingListener = null;
                            tabbedPane = null;
                            GeminiTextPane.initializedTabs.clear();
                            if (c instanceof Page wp) {
                                Component wc = wp.getWrappedComp();
                                if (wc != null) {
                                    c = wc;
                                }
                            }
                            c.setVisible(true);
                            GeminiFrame.this.add(c, BorderLayout.CENTER);

                            Page page = c instanceof Page ? (Page) c : ((SplitPanel) c).getFocusedPage();
                            if (page.getParent() instanceof SplitPanel sp) {
                                sp.getRightPage().textPane.restoreFromCache();
                                sp.getLeftPage().textPane.restoreFromCache();

                            } else {
                                page.textPane.restoreFromCache();
                            }
                            String frameTitle = createTitle(page.textPane.getDocURLString(), page.textPane.getFirstHeading());
                            if (frameTitle != null) {
                                setTitle(frameTitle);
                                selectComboBoxItem(page.textPane.getDocURLString());
                            } else {
                                setTitle(I18n.t("newTabLabel"));
                                selectComboBoxItem("");
                            }

                            Page rootPage = getRootPage(page);
                            if (rootPage != null) { // NOT 100% ON THIS
                                backButton.setEnabled(hasPrev(rootPage));
                                forwardButton.setEnabled(hasNext(rootPage));
                            } else {
                                backButton.setEnabled(false);
                                forwardButton.setEnabled(false);
                            }
                            GeminiFrame.this.validate();
                            ignoreTabChange = false;
                        } else {
                            GeminiTextPane.removeAndShift(tabIndex);
                            // prevent tab change from firing if closing a tab which is not the currently selected tab
                            if (tabIndex != tabbedPane.getSelectedIndex()) {
                                ignoreTabChange = true;
                                if (tabIndex < prevIndex) {
                                    prevIndex--;
                                }
                            }

                            Component c = tabbedPane.getComponentAt(tabIndex);
                            if (c instanceof Page wp) {
                                Component wc = wp.getWrappedComp();
                                if (wc != null) {
                                    c = wc;
                                }
                            }
                            if (c instanceof Page page) {
                                lastTabInfo = new LastTabInfo(page, pageHistoryMap.get(getRootPage(page)), null);
                                shutdownPage(page, true);

                            } else { // SplitPanel
                                SplitPanel sp = (SplitPanel) c;

                                lastTabInfo = new LastTabInfo(sp, pageHistoryMap.get(getRootPage(sp.getLeftPage())), pageHistoryMap.get(getRootPage(sp.getRightPage())));
                                shutdownPage(sp.getLeftPage(), true);
                                shutdownPage(sp.getRightPage(), true);

                            }
                            closeTabItem.setEnabled(true);
                            tabbedPane.remove(tabIndex);
                            ignoreTabChange = false;
                        }
                    });

            Page pb = visiblePage();
            String ft = createTitle(pb.textPane.getDocURLString(), pb.textPane.getFirstHeading());
            if (pb.getParent() instanceof SplitPanel) {
                remove(pb.getParent());
                tabbedPane.addTab(abbrev(ft), pb.getParent());
            } else {
                remove(pb);
                tabbedPane.addTab(abbrev(ft), pb);
            }

            selectComboBoxItem("");

            tabbedPane.addChangeListener(ce -> {

                if (ignoreTabChange) {
                    return;
                }

                Page page = visiblePage();

                if (page == null) {
                    return;
                }
                if (prevIndex != tabbedPane.getTabCount()) {
                    Component previousTab = tabbedPane.getComponentAt(prevIndex);
                    Page emptyPage = new Page(null, this, null, currentThemeId);
                    emptyPage.setWrappedComp(previousTab);
                    emptyPage.skipAddNotify();
                    tabbedPane.setComponentAt(prevIndex, emptyPage);

                }
                Component wc = page.getWrappedComp();
                if (wc != null) {
                    boolean updateUI;
                    if (wc instanceof SplitPanel sp) {
                        updateUI = sp.getLeftPage().getThemeId() != currentThemeId;
                        page = sp.getFocusedPage();
                    } else {
                        page = (Page) wc;
                        updateUI = page.getThemeId() != currentThemeId;

                    }

                    tabbedPane.setComponentAt(tabbedPane.getSelectedIndex(), wc);
                    // update l&f since component has been removed from hierarchy
                    if (updateUI) {
                        if (wc instanceof SplitPanel sp) {
                            SwingUtilities.updateComponentTreeUI(sp);
                            SwingUtilities.updateComponentTreeUI(sp.getLeftPage());
                            SwingUtilities.updateComponentTreeUI(sp.getRightPage());

                        } else {

                            SwingUtilities.updateComponentTreeUI(page);
                        }
                    }
                    //page.textPane.requestFocusInWindow();
                }
                page.textPane.resetLGP();
                if (!page.busy() && getGlassPane().isShowing()) {
                    showGlassPane(false);
                } else if (page.busy() && !getGlassPane().isShowing()) {
                    showGlassPane(true);
                }

                GeminiTextPane textPane = page.textPane;

                if (Alhena.stateLoaded) {
                    if (page.getParent() instanceof SplitPanel sp) {
                        sp.getRightPage().textPane.restoreFromCache();
                        sp.getLeftPage().textPane.restoreFromCache();

                    } else {
                        textPane.restoreFromCache();
                    }
                }

                textPane.getDocURL().ifPresentOrElse(title1 -> {

                    selectComboBoxItem(title1);

                }, () -> {
                    selectComboBoxItem("");
                });
                if (page.getThemeId() != currentThemeId) {
                    Page visP = visiblePage();

                    if (visP.getParent() instanceof SplitPanel sp) {
                        refreshFromCache(sp.getLeftPage());
                        refreshFromCache(sp.getRightPage());
                    } else {
                        refreshFromCache(visP);

                    }
                    page.setThemeId(currentThemeId);
                }

                Page rootPage = getRootPage(visiblePage());

                if (rootPage != null) { // NOT 100% ON THIS
                    backButton.setEnabled(hasPrev(rootPage));
                    forwardButton.setEnabled(hasNext(rootPage));
                } else {
                    backButton.setEnabled(false);
                    forwardButton.setEnabled(false);
                }
                if (textPane.getDocURLString() != null) {
                    String frameTitle = createTitle(textPane.getDocURLString(), textPane.getFirstHeading());
                    setTitle(frameTitle);

                } else {
                    setTitle("New Tab");
                }
                // update for next event
                prevIndex = tabbedPane.getSelectedIndex();
            });

            add(tabbedPane, BorderLayout.CENTER);

            revalidate();

        }

        if (restoreComponent != null) {
            if (restoreComponent instanceof Page page) {
                tabbedPane.addTab("  ", page);
                tabbedPane.setSelectedComponent(page);
                if (page.getThemeId() != currentThemeId) {
                    SwingUtilities.updateComponentTreeUI(page);
                    updatePageTheme(page);
                }

            } else {
                SplitPanel sp = (SplitPanel) restoreComponent;
                boolean updateUI = sp.getLeftPage().getThemeId() != currentThemeId;
                tabbedPane.addTab("  ", sp);
                tabbedPane.setSelectedComponent(sp);
                if (updateUI) {
                    SwingUtilities.updateComponentTreeUI(sp);
                    updatePageTheme(sp.getLeftPage());
                    updatePageTheme(sp.getRightPage());
                }
            }

        } else {
            Page currentPage = visiblePage();
            String du = currentPage.textPane.getDocURLString();
            Page pb = newPage(du, null, true);
            pb.setThemeId(currentThemeId);
            int insertAt = tabbedPane.getTabCount();
            if (afterActive) {
                insertAt = tabbedPane.getSelectedIndex() + 1;
                GeminiTextPane.insertAndShift(insertAt);
                if (insertAt <= prevIndex) {
                    prevIndex++;
                }
            }
            tabbedPane.insertTab("  ", null, pb, null, insertAt);
            tabbedPane.setSelectedComponent(pb);

            if (savedPage == null) {
                if (scrollToHeading != null) {
                    pb.runWhenDone(() -> pb.textPane.scrollToHeading(scrollToHeading));
                }
                Alhena.processURL(url, pb, null, currentPage, false);
            } else {
                setPageInfo(savedPage, pb);
            }
        }

    }

    private void updatePageTheme(Page page) {
        if (page.getThemeId() != currentThemeId) {
            SwingUtilities.updateComponentTreeUI(page);
            page.setThemeId(currentThemeId);
            refreshFromCache(page);
        }
    }

    public void populateHistNav(JMenu menu) {

        Page vp = visiblePage();
        ArrayList<Page> pList = pageHistoryMap.get(getRootPage(vp));

        int idx = 0;
        ButtonGroup bg = new ButtonGroup();
        for (Page tp : pList) {
            String frameTitle = createTitle(tp.textPane.getDocURLString(), tp.textPane.getFirstHeading());
            JRadioButtonMenuItem mi1 = new JRadioButtonMenuItem(frameTitle, tp == vp);
            int i = idx;
            mi1.addActionListener(al -> {
                goTo(tp, i);
            });
            bg.add(mi1);
            menu.add(mi1);
            idx++;
        }

    }

    public void refreshNav(Page page) {
        Page vPane = page == null ? visiblePage() : page;
        //Page vPane = visiblePage();
        Page rootPage = getRootPage(vPane);

        backButton.setEnabled(hasPrev(rootPage));
        forwardButton.setEnabled(hasNext(rootPage));
        refreshButton.setEnabled(vPane.textPane.getDocURL().isPresent());

    }

    private void restoreLastTab() {
        if (lastTabInfo != null) {
            if (lastTabInfo.comp instanceof Page page) {
                page.textPane.closed = false;
                pageHistoryMap.put(getRootPage(page), lastTabInfo.pageHistory1);
                newTab(null, null, page, null);

            } else {
                SplitPanel sp = (SplitPanel) lastTabInfo.comp;
                sp.getLeftPage().textPane.closed = false;
                sp.getRightPage().textPane.closed = false;
                pageHistoryMap.put(getRootPage(sp.getLeftPage()), lastTabInfo.pageHistory1);
                pageHistoryMap.put(getRootPage(sp.getRightPage()), lastTabInfo.pageHistory2);
                newTab(null, null, sp, null);

            }
            lastTabInfo = null;

            closeTabItem.setEnabled(false);
        }
    }

    private void shutdownPage(Page page, boolean closeLinks) {
        page.textPane.closed = true;

        ArrayList<Page> hPageList = pageHistoryMap.get(getRootPage(page));

        for (Page p : hPageList) {
            p.setFrame(null);
            if (closeLinks) {
                p.textPane.closePlayerLinks();
            } else {
                p.textPane.closePlayers();
            }
        }

        pageHistoryMap.remove(getRootPage(page));

    }

    // should only call on macos when last window closed but app left running
    public void free() {

        if (tabbedPane != null) {
            tabbedPane.removeAll();
        }
        Component centerComponent = ((BorderLayout) getContentPane().getLayout()).getLayoutComponent(BorderLayout.CENTER);
        tabbedPane = null;
        remove(centerComponent);
        pageHistoryMap.clear();
    }

    public void setStatus(String msg) {
        statusField.setText(msg);
    }

    public HashMap<KeyStroke, Runnable> actionMap = new HashMap<>();

    private JMenuItem createMenuItem(String text, KeyStroke keyStroke, Runnable r) {
        JMenuItem menuItem = new JMenuItem(text);
        actionMap.put(keyStroke, r);
        menuItem.addActionListener(al -> {
            r.run();
        });

        if (keyStroke != null) {
            menuItem.setAccelerator(keyStroke);
        }

        return menuItem;
    }

    // this can probably go in it's current form
    public void setBusy(boolean busy, Component c) {

        Runnable r = () -> {
            Page page;
            if (c instanceof Page) {
                page = (Page) c;
            } else {
                page = (Page) SwingUtilities.getAncestorOfClass(Page.class, c);
            }
            if (page != null) {
                page.setBusy(busy);
            }

        };

        if (EventQueue.isDispatchThread()) {
            r.run();
        } else {
            EventQueue.invokeLater(r);
        }
    }

    @Override
    public void setGlassPane(Component comp) {
        super.setGlassPane(comp);
    }

    // only call on EDT
    public void showGlassPane(boolean visible) {
        if (!(getGlassPane() instanceof GeminiGlassPane)) {
            setGlassPane(new GeminiGlassPane(this));
        }
        //validate();
        // get the existing blocking glass pane
        GeminiGlassPane bgp = (GeminiGlassPane) getGlassPane();
        //bgp.setPainter(painter);
        bgp.setVisible(visible);
        if (visible) {
            bgp.start();
        } else {
            bgp.stop();
        }
        bgp.repaint();
    }

    private record ComboItem(String url, Supplier<InfoPageInfo> supplier) {

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof ComboItem ci) {
                return ci.url.equals(url);
            }
            return false;

        }

        @Override
        public int hashCode() {
            return url.hashCode();
        }

        @Override
        public String toString() {
            return url;
        }
    }

    public void updateComboBox(String s) {
        updateComboBox(new ComboItem(s, null));
    }

    private void updateComboBox(ComboItem origURL) {

        EventQueue.invokeLater(() -> {
            JTextField textField = (JTextField) comboBox.getEditor().getEditorComponent();

            textField.getDocument().removeDocumentListener(dl);

            ActionListener[] il = comboBox.getActionListeners();

            for (ActionListener i : il) {
                comboBox.removeActionListener(i);
            }

            ComboItem foundItem = null;
            int i;

            for (i = 0; i < comboBox.getItemCount(); i++) {
                if (comboBox.getItemAt(i).equals(origURL)) {
                    foundItem = (ComboItem) comboBox.getItemAt(i);
                    break;
                }
            }

            if (foundItem != null) {
                comboBox.removeItemAt(i);
                comboBox.insertItemAt(foundItem, 0);
                comboBox.setSelectedItem(foundItem);
            } else {
                comboBox.insertItemAt(origURL, 0);
                comboBox.setSelectedItem(origURL);
            }

            for (ActionListener j : il) {
                comboBox.addActionListener(j);
            }

            textField.getDocument().addDocumentListener(dl);
            setDateField(I18n.t("retrievedText") + " " + dateFormat.format(new Date(visiblePage().getFetchTime())));
            setSplitState();
        });
    }
    private DateFormat dateFormat = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT, Locale.getDefault());

    public void selectComboBoxItem(String s) {
        selectComboBoxItem(new ComboItem(s, null));
    }

    private void selectComboBoxItem(ComboItem item) {
        JTextField textField = (JTextField) comboBox.getEditor().getEditorComponent();
        textField.getDocument().removeDocumentListener(dl);

        ActionListener[] il = comboBox.getActionListeners();
        for (ActionListener i : il) {
            comboBox.removeActionListener(i);
        }
        comboBox.setSelectedItem(item);

        for (ActionListener i : il) {
            comboBox.addActionListener(i);
        }

        textField.getDocument().addDocumentListener(dl);
        if (visiblePage() != null) {
            setDateField(I18n.t("retrievedText") + " " + dateFormat.format(new Date(visiblePage().getFetchTime())));
            setSplitState();
        }

    }

    private void setSplitState() {
        if (SwingUtilities.getAncestorOfClass(SplitPanel.class, visiblePage().textPane) == null) {
            splitRightItem.setEnabled(true);
            splitBottomItem.setEnabled(true);
            splitTopItem.setEnabled(true);
            splitLeftItem.setEnabled(true);
            closeSplitItem.setEnabled(false);
        } else {
            splitRightItem.setEnabled(false);
            splitBottomItem.setEnabled(false);
            splitTopItem.setEnabled(false);
            splitLeftItem.setEnabled(false);
            closeSplitItem.setEnabled(true);
        }
    }

    public Page visiblePage() {
        Page vPage;
        Component centerComponent = ((BorderLayout) getContentPane().getLayout()).getLayoutComponent(BorderLayout.CENTER);
        if (centerComponent instanceof JTabbedPane) {
            Component selected = tabbedPane.getSelectedComponent();
            if (selected == null) {
                vPage = null;
            } else if (selected instanceof Page page) {
                vPage = page;
            } else {
                vPage = ((SplitPanel) selected).getFocusedPage();
            }
        } else if (centerComponent instanceof SplitPanel splitPanel) {
            vPage = splitPanel.getFocusedPage();
        } else {

            vPage = (Page) centerComponent;
        }

        return vPage;

    }

    public final String abbrev(String t) {
        if (t.contains("://")) {
            t = t.substring(t.indexOf("://") + 3);
        } else if (t.contains(":/")) {
            t = t.substring(t.indexOf(":/") + 2); // file:/
        }
        int maxChars = Alhena.compactTB ? 10 : 30;
        t = Util.truncate(t, maxChars);

        return t;
    }

    public static String getArt() {

        String doc = Util.readResourceAsString("/art.gmi");
        List<String> blocks = new ArrayList<>();
        Pattern pattern = Pattern.compile("```(.*?)```", Pattern.DOTALL);
        Matcher matcher = pattern.matcher(doc);

        while (matcher.find()) {
            blocks.add(matcher.group(1)); // Trim to remove extra spaces or newlines
        }

        int randomIdx = new Random().nextInt(blocks.size());
        return blocks.get(randomIdx);

    }

    public void focusOnAddressBar() {
        comboBox.requestFocusInWindow();
    }

    public void clickHotButton() {
        hotButton.doClick();
    }

    public void clickOutlineButton() {
        outlineButton.doClick();
    }

    public record LastTabInfo(Component comp, ArrayList<Page> pageHistory1, ArrayList<Page> pageHistory2) {

    }

    public LastTabInfo getLastTabInfo() {
        return lastTabInfo;
    }

    public void setLastTabInfo(LastTabInfo tabInfo) {
        if (tabInfo != null) {
            if (tabInfo.comp instanceof Page page) {

                page.setFrame(GeminiFrame.this);
            } else {
                ((SplitPanel) tabInfo.comp).setFrame(GeminiFrame.this);
                ((SplitPanel) tabInfo.comp).getLeftPage().setFrame(GeminiFrame.this);
                ((SplitPanel) tabInfo.comp).getRightPage().setFrame(GeminiFrame.this);
            }

            lastTabInfo = tabInfo;
        }
    }

}
