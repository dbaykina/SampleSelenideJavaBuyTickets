package pages;

import com.codeborne.selenide.SelenideElement;
import pages.Components.CalendarComponent;

import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byAttribute;
import static com.codeborne.selenide.Selenide.$;

public class BestDestinationOfferPage {

    CalendarComponent calendarComponent = new CalendarComponent();
    private final String TITLE_TEXT= "Самые дешёвые билеты";

    private SelenideElement title =  $(byAttribute("data-test-id", "title")),
                            startDateInput = $(byAttribute("data-test-id", "start-date-value"));

    public BestDestinationOfferPage setDateTicketForm (String date) {
        title.shouldHave(text(TITLE_TEXT));
        startDateInput.click();
        calendarComponent.setDate(date);
        return this;

    }


}


