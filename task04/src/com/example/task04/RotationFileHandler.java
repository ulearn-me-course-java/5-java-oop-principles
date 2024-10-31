package com.example.task04;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Calendar;

public class RotationFileHandler implements MessageHandler {
    private int currentHour = -1;
    private FileWriter fileWriter;
    @Override
    public void log(String message) {
        Calendar date = Calendar.getInstance();
        int hour = date.get(Calendar.HOUR_OF_DAY);


        if (hour != currentHour) {
            currentHour = hour;
            String fileName = currentHour + ".txt";
            try {
                fileWriter = new FileWriter(fileName, true);
            } catch (Exception ex) {
                System.out.println("Error");
            }
        }


        if (fileWriter != null) {
            try {
                fileWriter.write(message + "\n"); // Записываем сообщение
                fileWriter.flush(); // Сбрасываем буфер, чтобы записать данные на диск
            } catch (Exception ex) {
                System.out.println("Error");
            }
        }
    }
}
