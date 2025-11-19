package example.rental.service;

import example.rental.dto.CustomerRequest;
import example.rental.model.MovieType;
import example.rental.model.Rental;
import org.springframework.stereotype.Service;

@Service
public class RentalService {

    public String generateStatement(CustomerRequest customer) {
        double totalAmount = 0;
        int frequentRenterPoints = 0;
        StringBuilder result = new StringBuilder("Rental Record for " + customer.getName() + "\n");

        for (Rental each : customer.getRentals()) {
            double thisAmount = calculateAmount(each);
            frequentRenterPoints += calculateFrequentRenterPoints(each);

            // show figures for this rental
            result.append("\t")
                    .append(each.getMovie().getTitle())
                    .append("\t")
                    .append(thisAmount)
                    .append("\n");

            totalAmount += thisAmount;
        }

        // add footer lines
        result.append("Amount owed is ").append(totalAmount).append("\n");
        result.append("You earned ").append(frequentRenterPoints).append(" frequent renter points");

        return result.toString();
    }

    private double calculateAmount(Rental rental) {
        double amount = 0;
        switch (rental.getMovie().getPriceCode()) {
            case REGULAR -> {
                amount += 2;
                if (rental.getDaysRented() > 2)
                    amount += (rental.getDaysRented() - 2) * 1.5;
            }
            case NEW_RELEASE -> amount += rental.getDaysRented() * 3;
            case CHILDRENS -> {
                amount += 1.5;
                if (rental.getDaysRented() > 3)
                    amount += (rental.getDaysRented() - 3) * 1.5;
            }
        }
        return amount;
    }

    private int calculateFrequentRenterPoints(Rental rental) {
        int points = 1;
        // add bonus for a two day new release rental
        if ((rental.getMovie().getPriceCode() == MovieType.NEW_RELEASE) && rental.getDaysRented() > 1) {
            points++;
        }
        return points;
    }
}