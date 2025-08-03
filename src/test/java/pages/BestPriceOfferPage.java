package pages;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byAttribute;
import static com.codeborne.selenide.Selenide.$;


public class BestPriceOfferPage {

    private final String TITLE_TEXT= "Лучшие цены";
    private SelenideElement title = $("h2[data-test-id='text']"),
                            showTicketsButton = $(byAttribute("data-test-id", "show-all-tickets-button"));

    public BestPriceOfferPage checkPageText() {
        title.shouldHave(text(TITLE_TEXT));
        return this;

    }

    public BestPriceOfferPage showAllTickets() {
        showTicketsButton.click();
        return this;
    }


}


