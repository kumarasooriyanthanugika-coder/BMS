package filehandling;

import java.io.*;

public class FileManager {

    private static final String FILE_NAME = "accounts.txt";

    // Save line to accounts.txt
    public static void saveLine(String line) {

        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(line);
            bw.newLine();

            bw.close();

        } catch (IOException e) {
            System.out.println("File Save Error: " + e.getMessage());
        }
    }

    // Read accounts.txt
    public static BufferedReader readFile() {

        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                file.createNewFile();
            }

            return new BufferedReader(new FileReader(file));

        } catch (IOException e) {
            System.out.println("File Read Error: " + e.getMessage());
            return null;
        }
    }

    // Clear accounts.txt
    public static void clearFile() {

        try {
            FileWriter fw = new FileWriter(FILE_NAME, false);
            fw.write("");
            fw.close();

        } catch (IOException e) {
            System.out.println("File Clear Error: " + e.getMessage());
        }
    }

    // Save line to any file
    public static void saveLineToFile(String fileName, String line) {

        try {
            FileWriter fw = new FileWriter(fileName, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(line);
            bw.newLine();

            bw.close();

        } catch (IOException e) {
            System.out.println("File Save Error: " + e.getMessage());
        }
    }

    // Read any file
    public static BufferedReader readSpecificFile(String fileName) {

        try {
            File file = new File(fileName);

            if (!file.exists()) {
                file.createNewFile();
            }

            return new BufferedReader(new FileReader(file));

        } catch (IOException e) {
            System.out.println("File Read Error: " + e.getMessage());
            return null;
        }
    }

    // Clear any file
    public static void clearSpecificFile(String fileName) {

        try {
            FileWriter fw = new FileWriter(fileName, false);

            fw.write("");
            fw.close();

        } catch (IOException e) {
            System.out.println("File Clear Error: " + e.getMessage());
        }
    }
}