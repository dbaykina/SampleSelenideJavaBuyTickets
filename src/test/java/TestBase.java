import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import pages.BestDestinationOfferPage;
import pages.BestPriceOfferPage;
import pages.Components.CalendarComponent;
import pages.FindTicketPage;
import pages.TicketResultPage;


import static com.codeborne.selenide.WebDriverRunner.setWebDriver;


public class TestBase {
    FindTicketPage findTicketPage = new FindTicketPage();
    TicketResultPage ticketResultPage = new TicketResultPage();
    BestPriceOfferPage bestPriceOfferPage = new BestPriceOfferPage();
    BestDestinationOfferPage bestDestinationOfferPage = new BestDestinationOfferPage();




    @BeforeAll
    static void beforeAll() {

       // Configuration.baseUrl = "https://www.aviasales.ru/";
        Configuration.browserSize = "1920x1080";
        Configuration.holdBrowserOpen = true;
    }
}
