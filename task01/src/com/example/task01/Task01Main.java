package com.example.task01;

public class Task01Main {
    public static void main(String[] args) {

        Logger logger = new Logger("Location");
        logger.log(Level.INFO, "User Connect from IP: %s, Country: %s, City: %s", "175.147.123.55", "Russia", "Chelyaba");


    }
}
