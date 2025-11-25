
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Path;
import java.nio.file.Paths;

public class RandomAccessFileEx {

    static File workingDirectory = new File(System.getProperty("user.dir"));
    // Used different slashes since I am on Mac
    static Path file = Paths.get(workingDirectory.getPath() + "/src/input.txt");

    static final String FILEPATH = file.toString();

    public static void main(String[] args) {

        try {
            writeToFile(FILEPATH, "I Rock!", 0);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private static byte[] readFromFile(String filePath, int position, int size)
            throws IOException {

        RandomAccessFile file = new RandomAccessFile(filePath, "r");
        file.seek(position);
        byte[] bytes = new byte[size];
        file.read(bytes);
        file.close();
        return bytes;

    }

    private static void writeToFile(String filePath, String data, int position)
            throws IOException {

        RandomAccessFile file = new RandomAccessFile(filePath, "rw");
        file.seek(position);
        file.write(data.getBytes());
        file.close();

    }
}
