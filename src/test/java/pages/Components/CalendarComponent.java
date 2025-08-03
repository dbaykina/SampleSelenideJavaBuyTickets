package pages.Components;
import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Selectors.byAttribute;
import static com.codeborne.selenide.Selenide.$;


public class CalendarComponent {

    public void setDate (String date) {

        $(byAttribute("data-test-id", "exact-calendar")).should(appear);
        $(byAttribute("data-test-id", date)).click();
        $(byAttribute("data-test-id", "text")).click();

    }

}

