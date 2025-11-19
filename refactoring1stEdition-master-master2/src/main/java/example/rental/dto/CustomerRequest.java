package example.rental.dto;

import example.rental.model.Rental;
import lombok.Data;
import java.util.List;

@Data
public class CustomerRequest {
    private String name;
    private List<Rental> rentals;
}