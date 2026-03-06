package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.FlightsPage;
import pages.PurchasePage;

public class FlightsBooking extends BaseTest {

    @Test
    public void bookFlightTest() throws InterruptedException {

        HomePage home = new HomePage(driver);
        home.selectCities();
        home.clickFindFlights();

        FlightsPage flight = new FlightsPage(driver);
        flight.selectFlight();

        PurchasePage purchase = new PurchasePage(driver);
        purchase.enterPassengerDetails();
        
        System.out.println("Flight booking is completed successfully");
    }
}
