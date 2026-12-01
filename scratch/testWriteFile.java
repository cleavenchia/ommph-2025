import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.Map;
import java.util.Properties;

public class testWriteFile {
    public static void main(String[] args) throws IOException {
        String content = "Hello, Java file writing!";
        String fileName = "scratch/output.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(content);
            System.out.println("Content written to " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }

        // append: FileWriter(fileName, true)
        String content2 = "\nHello, Java file writing again!";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(content2);
            System.out.println("Content written to " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }

        // write hashmap
        // iterate over keys
        Map<String, DynamicTypeValue> rectOMCpMap = DefaultParams.rectOMCDefaultParams();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            for (Map.Entry<String, DynamicTypeValue> entry : rectOMCpMap.entrySet()) {
                writer.newLine(); // Add a new line after each entry
                writer.write(entry.getKey() + " = " + entry.getValue().description());
                
            }
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

}
