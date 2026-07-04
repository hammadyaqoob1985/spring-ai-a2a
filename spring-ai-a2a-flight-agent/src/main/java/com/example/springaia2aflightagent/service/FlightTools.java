package com.example.springaia2aflightagent.service;

import org.slf4j.Logger;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;

@Service
public class FlightTools {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(FlightTools.class);

    private final RestClient restClient;

    public FlightTools() {
        this.restClient = RestClient.create();
    }


    public record FlightInfo(LocalDateTime departTime, LocalDateTime arriveTime, String flightNumber, String airline) {
    }


    @Tool(description = "Return flight details given the departure city and arrival city")
    public FlightInfo getFlights(@ToolParam(description = "The departure city") String departureCity,
                                          @ToolParam(description = "The arrival city") String arrivalCity) {

        logger.info("Check flights from {} to {}", departureCity, arrivalCity);
     return new FlightInfo(LocalDateTime.now().plusHours(2), LocalDateTime.now().plusHours(5), "AI123", "Spring Airlines");
    }
}
