package api.common;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.Cookies;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Cookie;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SessionCookiesManager {

    public static final ThreadLocal<Cookies> cookies = new ThreadLocal<>();

    public static void setCookies(Cookies cookiesInstance) {
    }

    public static void setCookies(WebDriver driver) {
    }

    public static Cookies getCookies() {
    }

    public static void remove() {
    }
}
