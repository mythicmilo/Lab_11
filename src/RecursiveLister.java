import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class RecursiveLister extends JFrame
{
    JPanel mainPnl, ctrlPnl, displayPnl;
    JButton quitBtn, listBtn;
    JTextArea displayTA;
    JScrollPane scroller;
    JLabel titleLbl;
    int spacing = 0;
    final int REVERSE_INDENT = 1;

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
            //Pick directory
            displayTA.setText("");
            pickDirectory();
            //Within ^: Check for all files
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
            String filePath = selectedFile.toString();
            Path dirPath = Paths.get(filePath);

            String dirName = dirPath.getFileName().toString();
            displayTA.append(dirName + "\n");
            checkDirectory(dirPath);
        }
    }

    public void checkDirectory(Path dirPath)
    {
        if (checkForFiles(dirPath))
        {
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(dirPath))
            {
                stream.forEach(path -> {
                    String pathName = path.getFileName().toString();
                    displayTA.append("-> " + pathName + "\n");
                    checkDirectory(path);
                });
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }
            spacing = spacing - REVERSE_INDENT;
        }
    }

    public boolean checkForFiles(Path path)
    {
        boolean fileFlag = false;
        if (Files.isDirectory(path))
        {
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(path))
            {
                fileFlag = stream.iterator().hasNext();
                spacing++;
                for (int i = 0; i < spacing; i++)
                {
                    displayTA.append("   ");
                }
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }
        }
        else
        {
            for (int i = 0; i < spacing; i++)
            {
                displayTA.append("   ");
            }
        }
        return fileFlag;
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> new RecursiveLister());
    }
}
