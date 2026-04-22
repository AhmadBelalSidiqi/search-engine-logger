package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SearchEngineLogger {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss ");
        LocalDateTime dateTime = LocalDateTime.now();
        String launch = dateTime.format(fmt)+"Launch";
        try {
            FileWriter writer = new FileWriter("src/main/resources/UserLog.txt",true);
            BufferedWriter buffer = new BufferedWriter(writer);
            buffer.append(launch);
            buffer.newLine();
            boolean programrunning = true;
            while (programrunning) {
                System.out.println("Enter a search term (x to exit): ");
                String userInput = scanner.nextLine();
                if (userInput.equalsIgnoreCase("x")){
                    buffer.append(LocalDateTime.now().format(fmt)+" exit");
                    buffer.newLine();
                    programrunning=false;
                } else {
                    buffer.append(LocalDateTime.now().format(fmt)+" "+userInput);
                    buffer.newLine();
                }

            }
            buffer.flush();
            buffer.close();

        } catch (IOException e) {
            System.out.println("IO Exception ");
        }


    }
}