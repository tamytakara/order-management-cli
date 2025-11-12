package org.example.service;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CliCommandsService {
    private final Scanner scanner;

    public CliCommandsService(){
        this.scanner = new Scanner(System.in);
    }

    public void printLine(String message){
        System.out.println(message);
    }

    public void printBlankLine(){
        System.out.println("");
    }

    public int readInt(String message, int min, int max){
        while (true) {
            System.out.println(message);
            try {
                int v = scanner.nextInt();
                if (v >= min && v <= max) return v;
                System.out.println("Invalid value. Try again");
            } catch (InputMismatchException e) {
                System.out.println("Not a number. Try again");
                scanner.next();
            } catch (NoSuchElementException e) {
                System.out.println(e.getMessage());
                scanner.next();
            }
        }
    }

    public double readDouble(String message, double min, double max){
        while (true) {
            System.out.println(message);
            try {
                double v = scanner.nextDouble();
                if (v >= min && v <= max) return v;
                System.out.println("Invalid value. Try again");
            } catch (InputMismatchException e) {
                System.out.println("Not a number. Try again");
                scanner.next();
            }catch (NoSuchElementException e) {
                System.out.println(e.getMessage());
                scanner.next();
            }
        }
    }

    public String readString(String message) {
        while (true) {
            System.out.println(message);
            try {
                String v = scanner.nextLine().trim();
                if (!v.isEmpty()) return v;
                System.out.println("Invalid value. Try again");
            } catch (InputMismatchException e) {
                System.out.println("Happened an error! Please, try again");
                scanner.next();
            }catch (NoSuchElementException e) {
                System.out.println(e.getMessage());
                scanner.next();
            }
        }
    }

}
