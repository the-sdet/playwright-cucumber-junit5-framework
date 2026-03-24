package io.github.the_sdet.pages;

import com.microsoft.playwright.Page;
import lombok.Getter;

import java.time.Duration;
import java.util.List;

/**
 * Handles login page elements and actions on them
 *
 * @author Pabitra Swain (pabitra.swain.work@gmail.com)
 */
@Getter
public class LoginPage extends BasePage {
    public LoginPage(Page page) {
        super(page);
    }

    String logo = ".login_logo";
    String username = "#user-name";
    String password = "#password";
    String loginBtn = "#login-button";
    String homepageHeading = "//span[@data-test='title' and contains(text(), 'Product')]";
    String inventoryItems = ".inventory_item_name ";

    public boolean isLogoDisplayed() {
        return isVisible(logo);
    }

    public void login(String username, String password) {
        fillText(this.username, username);
        fillText(this.password, password);
        click(loginBtn);
    }

    public boolean isHomePage() {
        try {
            waitForElementToBeVisible(homepageHeading, Duration.ofSeconds(5));
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    public List<String> getInventoryItems() {
        return getElementsTextContent(inventoryItems);
    }

}