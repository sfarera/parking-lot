package com.design.parkinglot;

import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class ParkingLotApplication {

    public static void main(String[] args) {

        new SpringApplicationBuilder(ParkingLotApplication.class)
                .web(WebApplicationType.SERVLET)
                .run(args);
    }
}