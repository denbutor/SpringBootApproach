package example;

import example.rental.Customer;
import example.rental.Rental;
import org.junit.Test;

import java.util.Collections;
import java.util.List;

import static example.Movie.MovieType.*;
import static org.junit.Assert.assertEquals;

public class CustomerTest {

    @Test
    public void testStatementRegularMovieUnderTwoDays() {
        Movie movie = new Movie("Regular Movie", REGULAR);
        Rental rental = new Rental(movie, 2);
        Customer customer = new Customer("Test User", List.of(rental));

        String result = customer.statement();

        String expected = "Rental Record for Test User\n" +
                "\tRegular Movie\t2.0\n" +
                "Amount owed is 2.0\n" +
                "You earned 1 frequent renter points";

        assertEquals(expected, result);
    }

    @Test
    public void testStatementRegularMovieOverTwoDays() {
        Movie movie = new Movie("Regular Movie", REGULAR);
        Rental rental = new Rental(movie, 3); // 3 дні
        Customer customer = new Customer("Test User", List.of(rental));

        String result = customer.statement();

        String expected = "Rental Record for Test User\n" +
                "\tRegular Movie\t3.5\n" +
                "Amount owed is 3.5\n" +
                "You earned 1 frequent renter points";

        assertEquals(expected, result);
    }

    @Test
    public void testStatementNewReleaseOneDay() {
        Movie movie = new Movie("New Release", NEW_RELEASE);
        Rental rental = new Rental(movie, 1);
        Customer customer = new Customer("Test User", List.of(rental));

        String result = customer.statement();

        String expected = "Rental Record for Test User\n" +
                "\tNew Release\t3.0\n" +
                "Amount owed is 3.0\n" +
                "You earned 1 frequent renter points";

        assertEquals(expected, result);
    }

    @Test
    public void testStatementNewReleaseBonusPoints() {
        Movie movie = new Movie("New Release", NEW_RELEASE);
        Rental rental = new Rental(movie, 2); // 2 дні
        Customer customer = new Customer("Test User", List.of(rental));

        String result = customer.statement();

        String expected = "Rental Record for Test User\n" +
                "\tNew Release\t6.0\n" +
                "Amount owed is 6.0\n" +
                "You earned 2 frequent renter points";

        assertEquals(expected, result);
    }

    @Test
    public void testStatementChildrensMovieUnderThreeDays() {
        Movie movie = new Movie("Childrens Movie", CHILDRENS);
        Rental rental = new Rental(movie, 3);
        Customer customer = new Customer("Test User", List.of(rental));

        String result = customer.statement();

        String expected = "Rental Record for Test User\n" +
                "\tChildrens Movie\t1.5\n" +
                "Amount owed is 1.5\n" +
                "You earned 1 frequent renter points";

        assertEquals(expected, result);
    }

    @Test
    public void testStatementChildrensMovieOverThreeDays() {
        Movie movie = new Movie("Childrens Movie", CHILDRENS);
        Rental rental = new Rental(movie, 4); // 4 дні
        Customer customer = new Customer("Test User", List.of(rental));

        String result = customer.statement();

        String expected = "Rental Record for Test User\n" +
                "\tChildrens Movie\t3.0\n" +
                "Amount owed is 3.0\n" +
                "You earned 1 frequent renter points";

        assertEquals(expected, result);
    }

    @Test
    public void testStatementMultipleRentals() {
        Movie regular = new Movie("Regular", REGULAR);
        Movie newRelease = new Movie("New", NEW_RELEASE);
        Movie childrens = new Movie("Child", CHILDRENS);

        List<Rental> rentals = List.of(
                new Rental(regular, 1),     // 2.0, 1 бал
                new Rental(newRelease, 2),  // 6.0, 2 бали
                new Rental(childrens, 4)    // 3.0, 1 бал
        );
        Customer customer = new Customer("John Doe", rentals);

        String result = customer.statement();

        String expected = "Rental Record for John Doe\n" +
                "\tRegular\t2.0\n" +
                "\tNew\t6.0\n" +
                "\tChild\t3.0\n" +
                "Amount owed is 11.0\n" +
                "You earned 4 frequent renter points";

        assertEquals(expected, result);
    }

    @Test
    public void testStatementNoRentals() {
        Customer customer = new Customer("Empty User", Collections.emptyList());

        String result = customer.statement();

        String expected = "Rental Record for Empty User\n" +
                "Amount owed is 0.0\n" +
                "You earned 0 frequent renter points";

        assertEquals(expected, result);
    }
}