import java.io.*;
import java.util.*;

public class DataProcessor {
    // Satisfies: Data Input for various formats (CSV) [cite: 1]
    public List<Double> loadCSV(String filePath) throws IOException {
        List<Double> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                try {
                    // Satisfies: Data cleaning and organization 
                    data.add(Double.parseDouble(line.trim()));
                } catch (NumberFormatException e) {
                    continue; // Skip noise/headers
                }
            }
        }
        return data;
    }
}