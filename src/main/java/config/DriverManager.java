package config;
import com.codeborne.selenide.Configuration;

public class DriverManager {
    public static void setupDriver() {
        Configuration.timeout = ConfigLoader.getInt("timeout");
        Configuration.headless = true;
    }
}