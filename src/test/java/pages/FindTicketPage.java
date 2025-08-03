package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;


public class FindTicketPage {

    private final String TITLE_TEXT = "Тут покупают дешёвые авиабилеты";

    SelenideElement showHotelsOption = $("input[type=\"checkbox\"]");
    private SelenideElement title =  $(".header__title"),
                            originInput =  $(byAttribute("data-test-id", "origin-input")),
                            originCode = $(byText("MIL")),
                            destinationInput = $(byAttribute("data-test-id", "destination-input")),
                            destinationCode = $(byText("BUD"));



    public FindTicketPage openSite(String baseUrl) {
        open(baseUrl);
        title.shouldHave(text(TITLE_TEXT));
        return this;
    }


    public FindTicketPage ticketFormSetValues(String originCity, String destinationCity) {

        showHotelsOption.parent().click();
        originInput.clear();
        originInput.setValue(originCity);
        originCode.click();
        destinationInput.click();
        destinationInput.setValue(destinationCity);
        destinationCode.click();

        return this;
    }


}