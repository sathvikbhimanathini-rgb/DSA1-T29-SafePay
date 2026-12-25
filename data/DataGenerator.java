import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Random;

public class DataGenerator {

    public static void main(String[] args) {

        Random random = new Random(42);

        try {
            PrintWriter writer = new PrintWriter(
                new FileWriter("transactions.csv")
            );

            writer.println("TransactionID,Sender,Receiver,Amount,Timestamp");

            // Sample transactions
            writer.println("T001,UPI001,UPI002,500,2026-12-01 10:00");
            writer.println("T002,UPI003,UPI004,1500,2026-12-01 10:05");
            writer.println("T003,UPI004,UPI005,2000,2026-12-01 10:10");
            writer.println("T004,UPI005,UPI006,2500,2026-12-01 10:15");
            writer.println("T005,UPI006,UPI004,3000,2026-12-01 10:20");

            // Duplicate payment
            writer.println("T006,UPI001,UPI002,500,2026-12-01 10:00");

            // Suspicious account transaction
            writer.println("T007,UPI999,UPI010,5000,2026-12-01 10:25");

            // Generate random transactions
            for (int i = 8; i <= 100; i++) {

                String sender = "UPI" + String.format("%03d",
                    random.nextInt(20) + 1);

                String receiver = "UPI" + String.format("%03d",
                    random.nextInt(20) + 1);

                int amount = random.nextInt(10000) + 100;

                int minutes = random.nextInt(1440);

                String timestamp = String.format(
                    "2026-12-01 %02d:%02d",
                    minutes / 60,
                    minutes % 60
                );

                writer.println("T" + String.format("%03d", i)
                    + "," + sender
                    + "," + receiver
                    + "," + amount
                    + "," + timestamp);
            }

            writer.close();

            System.out.println("100 transactions generated successfully!");

        } catch (IOException e) {
            System.out.println("Error generating dataset: " + e.getMessage());
        }
    }
}
