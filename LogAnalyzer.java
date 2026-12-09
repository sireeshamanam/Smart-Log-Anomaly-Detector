
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.ArrayList;

public class LogAnalyzer {

    public static void main(String[] args) {

        HashMap<String, Integer> errorCount = new HashMap<>();

        ArrayList<Boolean> window = new ArrayList<>();

        int totalEntries = 0;
        int totalErrors = 0;

        int windowSize = 4;
        int threshold = 3;

        boolean spikeDetected = false;
        int spikeStart = 0;
        int spikeErrorCount = 0;

        try {
            BufferedReader br = new BufferedReader(
                new FileReader("sample.log"));

            String line;

            while ((line = br.readLine()) != null) {

                totalEntries++;

                System.out.println(line);

                boolean isError = line.startsWith("ERROR:");

                if (isError) {

                    totalErrors++;

                    String error = line.substring(7);

                    if (errorCount.containsKey(error)) {
                        errorCount.put(error, errorCount.get(error) + 1);
                    } else {
                        errorCount.put(error, 1);
                    }
                }

                window.add(isError);

                if (window.size() > windowSize) {
                    window.remove(0);
                }

                if (window.size() == windowSize) {

                    int currentErrors = 0;

                    for (boolean value : window) {
                        if (value) {
                            currentErrors++;
                        }
                    }

                    if (!spikeDetected && currentErrors >= threshold) {

                        spikeDetected = true;
                        spikeStart = totalEntries - windowSize + 1;
                        spikeErrorCount = currentErrors;
                    }
                }
            }

            br.close();

            System.out.println("\n========== LOG REPORT ==========");

            System.out.println("Total Log Entries: " + totalEntries);
            System.out.println("Total Errors: " + totalErrors);

            System.out.println("\nRepeated Errors:");

            for (String error : errorCount.keySet()) {
                System.out.println(error + " : " + errorCount.get(error));
            }

            System.out.println("\nError Spike Analysis:");

            if (spikeDetected) {
                System.out.println("Error spike detected!");
                System.out.println("Log entries: " + spikeStart +
                    " to " + (spikeStart + windowSize - 1));
                System.out.println("Errors in this window: " +
                    spikeErrorCount);
            } else {
                System.out.println("No error spike detected.");
            }

            System.out.println("================================");

        } catch (IOException e) {
            System.out.println("File not found!");
        }
    }
}


