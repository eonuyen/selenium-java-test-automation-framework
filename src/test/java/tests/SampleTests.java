package tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.HomePage;
import setUp.SetupTest;
import setUp.TestListener;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(TestListener.class)
public class SampleTests extends SetupTest {
    @Test
    public void homePageLoadTest() {
        HomePage homePage = new HomePage();

        assertThat(homePage.isHeaderDisplayed())
                .as("Header should be visible")
                .isTrue();

        assertThat(homePage.isAnnouncementDisplayed())
                .as("Announcement section should be visible")
                .isTrue();

        assertThat(homePage.isContentDisplayed())
                .as("Main content should be visible")
                .isTrue();

        assertThat(homePage.isFooterDisplayed())
                .as("Footer should be visible")
                .isTrue();
    }
}
