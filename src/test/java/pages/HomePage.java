package pages;

import org.openqa.selenium.By;
import setUp.GenericPage;

public class HomePage extends GenericPage {

    private final By header = By.cssSelector("#app > div.stickyClass.n11getirLogo");
    private final By announcementSection = By.cssSelector("#app > div.orderComps > div.announcement-countdown");
    private final By mainContent = By.cssSelector("#app > div.orderComps > div:nth-child(10) > div > div > div > div.horizontal-overflow > div.horizontal-overflow__body > div > div.swiper-wrapper");
    private final By footer = By.cssSelector("#app > footer");

    public HomePage() {
        super();

    }

    public boolean isHeaderDisplayed() {
        waitForPageLoadComplete();

        return isDisplayed(header);
    }

    public boolean isAnnouncementDisplayed() {
        waitForPageLoadComplete();

        return isDisplayed(announcementSection);
    }
    public boolean isContentDisplayed() {
        waitForPageLoadComplete();

        return isDisplayed(mainContent);
    }
    public boolean isFooterDisplayed() {
        waitForPageLoadComplete();

        return isDisplayed(footer);
    }
}
