import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class testFile {
    public static void main(String[] args) {
        // check if file exists
        Path path = Paths.get("C:\\code\\ommph\\src\\Geom.java");
        if (Files.exists(path)) {
            System.out.println(path.toString() + " exists");
        } else {
            System.out.println(path.toString() + " does not exist");
        }

        // check directory exists
        Path path1 = Paths.get("C:\\code\\ommph\\src");
        if (Files.exists(path1)) {
            System.out.println(path1.toString() + " exists");
        } else {
            System.out.println(path1.toString() + " does not exist");
        }

        // check directory exists
        Path path2 = Paths.get("C:\\code\\ommph\\src2");
        if (Files.exists(path2)) {
            System.out.println(path2.toString() + " exists");
        } else {
            System.out.println(path2.toString() + " does not exist");
        }

        // // create dir that already exists
        // try {
        //     Files.createDirectories(path1);
        // } catch (IOException e) {
        //     // Auto-generated catch block
        //     e.printStackTrace();
        // } 

        // KIV
        // catch (FileAlreadyExistsException f) {
        //     f.printStackTrace();
        // }
        // Files.createDirectories(path1);

        // // try create dir that does not exist
        // Path path11 = Paths.get("C:\\code\\newdir");
        // try {
        //     Files.createDirectories(path11);
        //     System.out.println(path11.toString() + " created");
        // } catch (IOException e) {
        //     // Auto-generated catch block
        //     e.printStackTrace();
        // } 

        // try create nested dir that does not exist
        Path path12 = Paths.get("C:\\code\\newdir\\newsubdir");
        try {
            Files.createDirectories(path12);
            System.out.println(path12.toString() + " created");
        } catch (IOException e) {
            // Auto-generated catch block
            e.printStackTrace();
        } 

        
    }
}
