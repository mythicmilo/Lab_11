import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class RecursiveLister extends JFrame
{
    JPanel mainPnl, ctrlPnl, displayPnl;
    JButton quitBtn, listBtn;
    JTextArea displayTA;
    JScrollPane scroller;
    JLabel titleLbl;

    public RecursiveLister()
    {
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());
        add(mainPnl);

        titleLbl = new JLabel("Recursive File Lister");
        titleLbl.setHorizontalAlignment(SwingConstants.CENTER);
        mainPnl.add(titleLbl, BorderLayout.NORTH);

        createDisplayPanel();
        createControlPanel();

        setTitle("Recursive File Lister");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void createDisplayPanel()
    {
        displayPnl = new JPanel();
        displayTA = new JTextArea(25, 25);
        displayTA.setMargin(new Insets(5, 5, 5, 5));
        displayTA.setEditable(false);
        scroller = new JScrollPane(displayTA);

        displayPnl.add(scroller);
        mainPnl.add(displayPnl, BorderLayout.CENTER);
    }

    public void createControlPanel()
    {
        ctrlPnl = new JPanel();
        listBtn = new JButton("List Files");
        listBtn.addActionListener((ActionEvent ae) -> {
            displayTA.setText("");
            pickDirectory();
        });
        quitBtn = new JButton("Quit");
        quitBtn.addActionListener((ActionEvent ae) -> {
            int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit?", "Confirm Quit", JOptionPane.YES_NO_OPTION);
            if (response == JOptionPane.YES_OPTION)
            {
                System.exit(0);
            }
        });

        ctrlPnl.add(listBtn);
        ctrlPnl.add(quitBtn);
        mainPnl.add(ctrlPnl, BorderLayout.SOUTH);
    }

    public void pickDirectory()
    {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        File workingDirectory = new File(System.getProperty("user.dir"));
        chooser.setCurrentDirectory(workingDirectory);
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
        {
            selectedFile = chooser.getSelectedFile();
            listFiles(selectedFile, 0);
        }
    }

    public void listFiles(File file, int indent)
    {
        String spacing = " ".repeat(indent * 5);
        displayTA.append(spacing + "> " + file.getName() + "\n");
        if (file.isDirectory())
        {
            for (File f : file.listFiles())
            {
                listFiles(f, indent + 1);
            }
        }
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> new RecursiveLister());
    }
}
