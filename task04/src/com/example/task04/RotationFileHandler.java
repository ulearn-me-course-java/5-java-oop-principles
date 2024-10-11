package com.example.task04;

import java.util.Date;

public class RotationFileHandler implements MessageHandler
{
    @Override
    public void log(String message){
        Date date = new Date();
        String fileName = Integer.toString(date.getHours());

        MessageHandler messageHandler = new FileHandler(fileName);
    }
}