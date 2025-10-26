// Get the current working directory using Path
import java.nio.file.Paths;

public class GetCurrentWorkingDirectoryPath {

    public static void main(String[] args) {

        String path = Paths.get("").toAbsolutePath().toString();
        System.out.println("Working Directory = " + path);

    }
}

