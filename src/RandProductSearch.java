import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Path;
import java.nio.file.Paths;

public class RandProductSearch extends JFrame {
    JPanel MainPnl, DisplayPnl, BtnPnl, TitlePnl;
    JLabel TitleLbl;
    JTextArea SearchArea;
    JScrollPane ScrollPane;
    JButton SearchBtn, QuitBtn;

    public static void main(String[] args) {
        new RandProductSearch();
    }

    RandProductSearch() {
        super("RandProductSearch");
        MainPnl = new JPanel();
        MainPnl.setLayout(new BorderLayout());
        add(MainPnl);

        createDisplayPnl();
        createTitlePnl();
        createBtnPnl();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 600);
        setVisible(true);

        searchData();
    }

    private void createBtnPnl() {
        BtnPnl = new JPanel();
        BtnPnl.setLayout(new GridLayout(1, 2));
        SearchBtn = new JButton("Search");
        QuitBtn = new JButton("Quit");
        BtnPnl.add(SearchBtn);
        BtnPnl.add(QuitBtn);
        MainPnl.add(BtnPnl, BorderLayout.SOUTH);
        QuitBtn.addActionListener(_ -> System.exit(0));
        SearchBtn.addActionListener(_ -> searchData());
    }

    private void searchData() {
        SearchArea.setText("");
        String searchText = JOptionPane.showInputDialog("Enter a partial products name to search for a product");
        String fileData = new String(readFromFile());
        String[] products = fileData.split("\\n");
        for(String product : products) {
            if(product.substring(8, 43).contains(searchText)) {
                SearchArea.append(getTrimmedData(product) + "\n");
            }
        }
    }

    public String getTrimmedData(String data){
        String[] untrimmedData = data.split(",");
        for(int i = 0; i < untrimmedData.length; i++){
            untrimmedData[i] = untrimmedData[i].trim();
        }
        return untrimmedData[0] + ", " + untrimmedData[1] + ", " + untrimmedData[2] + ", " + untrimmedData[3];
    }

    private static byte[] readFromFile() {
        File workingDirectory = new File(System.getProperty("user.dir"));
        // Used different slashes since I am on Mac
        Path filePath = Paths.get(workingDirectory.getPath() + "/src/ProductTestData.txt");

        final String FILEPATH = filePath.toString();

        try {
            RandomAccessFile file = new RandomAccessFile(FILEPATH, "r");
            file.seek(0);
            byte[] bytes = new byte[Math.toIntExact(file.length())];
            file.read(bytes);
            file.close();
            return bytes;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return new byte[0];
    }

    private void createTitlePnl() {
        TitlePnl = new JPanel();
        TitleLbl = new JLabel("RandProductSearch");
        TitleLbl.setFont(new Font(Font.MONOSPACED, Font.BOLD, 30));
        TitlePnl.add(TitleLbl);
        MainPnl.add(TitlePnl, BorderLayout.NORTH);
    }

    private void createDisplayPnl() {
        DisplayPnl = new JPanel();
        SearchArea = new JTextArea(20,50);
        SearchArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        SearchArea.setEditable(false);
        ScrollPane = new JScrollPane(SearchArea);
        DisplayPnl.add(ScrollPane);
        MainPnl.add(DisplayPnl, BorderLayout.CENTER);
    }
}
