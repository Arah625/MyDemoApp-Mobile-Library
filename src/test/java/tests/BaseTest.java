package tests;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import lh.auto.screen.nativecontext.Catalog;
import org.autoutils.appiumserver.AppiumServerManager;
import org.autoutils.driver.ConfigManager;
import org.autoutils.driver.DriverSessionManager;
import org.autoutils.driver.MobileDriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.net.MalformedURLException;
import java.net.URL;

public class BaseTest {

    protected AppiumServerManager appiumServerManager;
    protected AppiumDriver mobileDriver;
    protected Catalog catalog;


//    /**
//     * Setup method using TestNG parameters (for manual control via testng.xml)
//     *
//     * @param platform        The platform (ANDROID or IOS) provided via TestNG parameter.
//     * @param device          The device name or ID, provided via TestNG parameter (e.g., emulator-5556).
//     * @param appiumServerUrl The Appium server URL, provided via TestNG parameter.
//     * @throws MalformedURLException In case of an invalid Appium URL.
//     */
//    @BeforeMethod
//    @Parameters({"platform", "device", "appiumServerUrl"})
//    public void setUp(String platform, String device, @Optional("http://127.0.0.1:4723") String appiumServerUrl) throws MalformedURLException, URISyntaxException {
//
//        // Create driver options for both platforms
//        XCUITestOptions iosOptions = new XCUITestOptions();
//
//        // Set device capability (common for both Android and iOS)
//        iosOptions.setDeviceName(device);
//
//        // Use the MobileDriverFactory to get the correct driver based on the platform
//        URL appiumUrl = new URI(appiumServerUrl).toURL();
//
//        // Use platform directly from TestNG without fallback
//        mobileDriver = MobileDriverManager.getMobileDriver(platform, androidOptions(device), iosOptions, appiumUrl);
//        commonSetup();
//    }

    /**
     * Setup method using a properties file (for autoconfiguration)
     *
     * @param configFilePath The path to the properties file. Default is provided.
     * @throws MalformedURLException In case of an invalid Appium URL.
     */
    @BeforeMethod
    @Parameters({"configFilePath"})  // Load properties file path as an optional parameter
    public void setUp(@Optional("src/main/resources/application.properties") String configFilePath) {

        // Initialize and start the Appium server
        appiumServerManager = new AppiumServerManager();
        appiumServerManager.startServer(); // Start Appium Server automatically

        // Load properties file
        ConfigManager.loadProperties(configFilePath);

        // Retrieve platform, device, and Appium server URL from the properties file
        String platform = ConfigManager.getPlatform();
        String device = ConfigManager.getDevice();


        // Create driver options for both platforms
        XCUITestOptions iosOptions = new XCUITestOptions();
        iosOptions.setDeviceName(device);

        // Use the MobileDriverFactory to get the correct driver based on the platform from the properties file
        URL appiumUrl = appiumServerManager.getAppiumServerUrl();
        mobileDriver = MobileDriverManager.getMobileDriver(androidOptions(device), iosOptions, appiumUrl);
        // Set up catalog
        commonSetup();
    }

//    @BeforeMethod(alwaysRun = true)
//    public void setUp() throws Exception {
//        // 1) Build your options the same way you do today (no hardcoding required)
//
//
//        // 2) Appium server URL (your provider or system property)
//        URL appiumServerUrl = new URL(System.getProperty("appium.url", "http://127.0.0.1:4723"));
//        String device = ConfigManager.getProperty("device");
//        String platform = ConfigManager.getPlatform();
//
//        mobileDriver = MobileDriverManager.getMobileDriver(platform, androidOptions(device),iosOptions(device), appiumServerUrl);
//        commonSetup();
//    }

    /**
     * Provides Android driver options.
     *
     * @param deviceName The name of the Android device.
     * @return UiAutomator2Options for Android driver setup.
     */
    private UiAutomator2Options androidOptions(String deviceName) {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(deviceName);
        options.setApp("C:\\Users\\Chrystian\\Downloads\\Android-MyDemoAppRN.1.3.0.build-244.apk");
        options.setCapability("chromedriver_autodownload", true);
        return options;
    }

    private void commonSetup() {
        catalog = new Catalog(mobileDriver);
    }

    /**
     * Tear down method to quit the driver after the test execution.
     */
    @AfterMethod
    public void tearDown() {
        DriverSessionManager.quitAllDrivers();
        appiumServerManager.stopServer();
    }
}
