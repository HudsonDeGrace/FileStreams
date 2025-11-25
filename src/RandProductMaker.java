import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Path;
import java.nio.file.Paths;

public class RandProductMaker extends JFrame {
    JPanel MainPnl, BtnPnl, TitlePnl, FieldsPnl, RecordsPnl, ContentPnl;
    JLabel TitleLbl, NameLbl, DescriptionLbl, IDLbl, CostLbl;
    JTextField NameTF, DescriptionTF, IDTF, CostTF, recordsTF;
    JButton AddBtn, QuitBtn;

    int records;

    RandProductMaker() {
        super("RandProductMaker");

        MainPnl = new JPanel();
        MainPnl.setLayout(new BorderLayout(50,50));
        add(MainPnl);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(550, 400);
        setVisible(true);

        createBtnPnl();
        createTitlePnl();
        createContentPnl();
        createFieldsPnl();
        createRecordsPnl();
    }

    private void createContentPnl() {
        ContentPnl = new JPanel();
        ContentPnl.setLayout(new BorderLayout());
        MainPnl.add(ContentPnl, BorderLayout.CENTER);
    }

    private void createRecordsPnl() {
        RecordsPnl = new JPanel();
        recordsTF = new JTextField(15);
        recordsTF.setEditable(false);
        recordsTF.setBorder(BorderFactory.createTitledBorder("Number of records"));
        RecordsPnl.add(recordsTF);
        ContentPnl.add(RecordsPnl, BorderLayout.NORTH);
    }

    private void createFieldsPnl() {
        FieldsPnl = new JPanel();
        FieldsPnl.setLayout(new FlowLayout());
        FieldsPnl.setBorder(BorderFactory.createLineBorder(Color.black, 2));
        NameLbl = new JLabel("Name:");
        NameTF = new JTextField(10);
        DescriptionLbl = new JLabel("Description:");
        DescriptionTF = new JTextField(10);
        IDLbl = new JLabel("ID:");
        IDTF = new JTextField(10);
        CostLbl = new JLabel("Cost:");
        CostTF = new JTextField(10);
        FieldsPnl.add(NameLbl);
        FieldsPnl.add(NameTF);
        FieldsPnl.add(DescriptionLbl);
        FieldsPnl.add(DescriptionTF);
        FieldsPnl.add(IDLbl);
        FieldsPnl.add(IDTF);
        FieldsPnl.add(CostLbl);
        FieldsPnl.add(CostTF);
        ContentPnl.add(FieldsPnl, BorderLayout.CENTER);
    }

    private void createTitlePnl() {
        TitlePnl = new JPanel();
        TitleLbl = new JLabel("RandProductMaker");
        TitlePnl.add(TitleLbl);
        TitleLbl.setFont(new Font(Font.MONOSPACED, Font.BOLD, 30));
        MainPnl.add(TitlePnl, BorderLayout.NORTH);
    }

    private void createBtnPnl() {
        BtnPnl = new JPanel();
        BtnPnl.setLayout(new GridLayout(1, 2));
        AddBtn = new JButton("Add");
        QuitBtn = new JButton("Quit");
        BtnPnl.add(AddBtn);
        BtnPnl.add(QuitBtn);
        MainPnl.add(BtnPnl, BorderLayout.SOUTH);
        QuitBtn.addActionListener(_ -> System.exit(0));
        AddBtn.addActionListener(_ -> writeToFile());
    }

    private void writeToFile() {
        File workingDirectory = new File(System.getProperty("user.dir"));
        // Used different slashes since I am on Mac
        Path filePath = Paths.get(workingDirectory.getPath() + "/src/ProductTestData.txt");

        final String FILEPATH = filePath.toString();

        boolean correctData = false;
        if(NameTF.getText().length() <= 35){
            correctData = true;
        }else{
            JOptionPane.showMessageDialog(null, "Please enter a valid name (35 characters or less)");
        }
        if(DescriptionTF.getText().length() <= 75){
            correctData = true;
        }else{
            JOptionPane.showMessageDialog(null, "Please enter a valid description (75 characters or less)");
        }
        if(IDTF.getText().length() <= 6){
            correctData = true;
        }else{
            JOptionPane.showMessageDialog(null, "Please enter a valid ID (6 characters or less)");
        }

        if (correctData) {
            Product product = new Product(NameTF.getText(), DescriptionTF.getText(), IDTF.getText(), Double.parseDouble(CostTF.getText()));
            String data = product.toCSV();
            data = data + "\n";
            records++;
            try {
                RandomAccessFile file = new RandomAccessFile(FILEPATH, "rw");
                file.seek(file.length());
                file.write(data.getBytes());
                file.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            recordsTF.setText(String.valueOf(records));
            NameTF.setText("");
            DescriptionTF.setText("");
            IDTF.setText("");
            CostTF.setText("");
        }

    }
}
