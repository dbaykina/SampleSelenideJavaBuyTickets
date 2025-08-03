import org.junit.jupiter.api.Test;
public class BuyTicketTests  extends TestBase {



    //вынести календарь переменные проверить что все жлементы массива риан аир 

@Test

void buyTickets () {
   String baseURL = "https://www.aviasales.ru/";


    String originCity = "Милан";
    String destinationCity = "Будапешт";
    String date = "date-29.12.2024";

    findTicketPage.openSite(baseURL).ticketFormSetValues(originCity,destinationCity); //date
    bestDestinationOfferPage.setDateTicketForm(date);
    bestPriceOfferPage.checkPageText().showAllTickets();
    ticketResultPage.AllTicketsFound().filterFlights();7