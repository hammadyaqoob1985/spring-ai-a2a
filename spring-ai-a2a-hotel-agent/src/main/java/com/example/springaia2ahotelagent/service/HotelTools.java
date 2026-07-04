package com.example.springaia2ahotelagent.service;

import org.slf4j.Logger;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;

@Service
public class HotelTools {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(HotelTools.class);

    private final RestClient restClient;

    public HotelTools() {
        this.restClient = RestClient.create();
    }


    public record HotelInfo(String hotelName, String address, String postalCode, Integer pricePerNight, Double rating) {
    }


    @Tool(description = "Return hotel details given city")
    public HotelInfo getHotels(@ToolParam(description = "The city") String city) {

        logger.info("Check hotels in {}", city);
     return new HotelInfo( "Spring Hotel", "123 Spring St, " + city, "12345", 150, 4.5);
    }
}
