package pages;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.time.Duration;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

    public class TicketResultPage {

        private final String headerText= "Ищем авиабилеты";

        private final SelenideElement ticketItem = $(byAttribute("data-test-id", "ticket-preview")),
                                      filtersMenu =  $(byAttribute("data-selene-widget", "side_filters")),
                                      searchTitle =  $(   ".search-countdown__title");
        ElementsCollection ticketsList = $$(byAttribute("data-test-id", "ticket-preview"));



    public TicketResultPage AllTicketsFound () {

        searchTitle.shouldHave(text(headerText));
        ticketItem.shouldBe(visible, Duration.ofSeconds(30));
        ticketsList.shouldHave(sizeGreaterThan(0));
        //если билетов нет , то ??
        return this;
    }

    public TicketResultPage filterFlights () {
        filtersMenu.shouldBe(visible, Duration.ofSeconds(30));
       // $(byXpath("//*[@id='search-results']//a[contains(text(),'selenide.org')]")).click();
        $(byXpath("/div[contains(@value,’Авиакомпании’)]")).click();
       // By.xpath("/div[contains(@value,’Авиакомпании’)]");
       // filtersMenu.$(byAttribute("data-test-id", "filter-group-airlines_side_group")).$(byAttribute("data-test-id", "text")).click();
      //  filtersMenu.$(byAttribute("data-test-id", "filter-group-airlines_side_group")).$(byText("Авиакомпании")).click();
        //filtersMenu.$(byAttribute("data-test-id", "filter-group-airlines_side_group")).$(byAttribute("role", "button")).click();
     //$(div[data-test-id='filter-group-airlines_side_group'] > div).click(); “div[attr=‘value’] div.class")
        //тут не могу кликнуть на авиакомпании
      //  $(byAttribute("div[@data-test-id='filter-group-airlines_side_group'] div”));
       // $("input[type=\"checkbox\"]").parent().click();
       //$(".filter-group-airlines_side_group").click();
       // filtersMenu.$(byText("Авиакомпании")).[@data-test-id='filter-group-airlines_side_group']$(byText("Ryanair"));
       // $(byText("Авиакомпании")).parent().click();
       //появилась выпадашка
       // $(byText("Ryanair")).click();
        //data-test-id="ticket-preview". - блоки с карточками тикетов
       // ticketsList.shouldHave(sizeGreaterThan(0));

        //квзять все элементы с заголовком из коллекуии посчиать сколкьо их
        // из коллекции ак то перебрать элементы из коллекции
        // и проверить что каждый элемент рианаир
        // $$("").shouldHave(exactTexts("Alfa", "Beta", "Gamma"));

        return this;
    }
    }

/*
// List<String> actualItems

public List<String> showResults () {
    // все elements from the page
    return resultsList.stream()
            .map(el -> el.getText().toLowerCase())
            .collect(Collectors.toList());
}

// отфильтрвыываем всю верстку и беерм толкь с нужным текстом
public List<String> showResultsWithText (String text) {
    return resultsList.stream()
            .filter(item -> item.contains(text))
            .collect(Collectors.toList());
}
и смотрим что кол во отфильтрованных = общему колчиесвву


$$("<cssSelector>") to get a list (collection) of elements in Selenide.
List<WebElement> productName = $$("<cssSelector>")




    //to catch all web elements into list
    List<WebElement> myList=driver.findElements(By.className("accordion-toggle"));

    //myList contains all the web elements
    //if you want to get all elements text into array list
    List<String> all_elements_text=new ArrayList<>();

    for(int i=0; i<myList.size(); i++){

        //loading text of each element in to array all_elements_text
        all_elements_text.add(myList.get(i).getText());

        //to print directly
        System.out.println(myList.get(i).getText());

        https://stackoverflow.com/questions/34892868/how-we-store-weblist-element-into-array-using-selenium-webdriver

    }






 */
