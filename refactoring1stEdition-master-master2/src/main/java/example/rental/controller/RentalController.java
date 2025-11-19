package example.rental.controller;

import example.rental.dto.CustomerRequest;
import example.rental.service.RentalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rentals")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

    @PostMapping(value = "/statement", produces = MediaType.TEXT_PLAIN_VALUE)
    public String getStatement(@RequestBody CustomerRequest customerRequest) {
        return rentalService.generateStatement(customerRequest);
    }
}