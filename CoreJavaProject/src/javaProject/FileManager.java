package javaProject;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "records.txt";

    public static void saveRecords(ArrayList<Record> records) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(FILE_NAME))) {

            for (Record r : records) {

                bw.write(
                        r.getId() + "," +
                        r.getName() + "," +
                        r.getContactNumber() + "," +
                        r.getCategory() + "," +
                        r.getStatus());

                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error Saving File");
        }
    }

    public static ArrayList<Record> loadRecords() {

        ArrayList<Record> records =
                new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return records;
        }

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                records.add(
                        new Record(
                                Integer.parseInt(data[0]),
                                data[1],
                                data[2],
                                data[3],
                                data[4]
                        )
                );
            }

        } catch (Exception e) {
            System.out.println("Error Reading File");
        }

        return records;
    }
}
