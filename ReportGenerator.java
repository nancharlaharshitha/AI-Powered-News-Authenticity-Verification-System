package src;

import java.io.FileWriter;
import java.io.IOException;

public class ReportGenerator {

    public static void saveReport(String news,
                                  String result,
                                  int score) {

        try {

            FileWriter writer =
                new FileWriter("reports/report.txt", true);
            writer.write("================================\n");

            writer.write("NEWS:\n");

            writer.write(news + "\n\n");

            writer.write("PREDICTION: " + result + "\n");

            writer.write("CONFIDENCE SCORE: " + score + "%\n");

            writer.write("================================\n\n");

            writer.close();

            System.out.println("Report Saved Successfully");

        }
        catch(IOException e) {

            System.out.println("Error Saving Report");
        }
    }
}
