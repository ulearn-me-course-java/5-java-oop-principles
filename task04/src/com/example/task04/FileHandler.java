package com.example.task04;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class FileHandler implements MessageHandler{

    private String path;
    public FileHandler(String path){
        this.path = path;
    }
    public void log(String message){
        try{
            BufferedWriter writer = new BufferedWriter(new FileWriter(path, true));
            writer.write(message);
            writer.newLine();
            writer.close();
        }
        catch (Exception ex) {
            System.out.println("Error");
        }
    }
}
