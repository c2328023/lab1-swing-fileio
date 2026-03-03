import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProjectFormPanel extends JPanel {

    private JTextField txtProjectName, txtTeamLeader, txtStartDate;
    private JComboBox<String> comboTeamSize, comboProjectType;
    private JButton btnSave, btnClear;

    public ProjectFormPanel() {

        setLayout(new GridLayout(6, 2, 10, 10));


        add(new JLabel("Project Name:"));
        txtProjectName = new JTextField();
        add(txtProjectName);


        add(new JLabel("Team Leader:"));
        txtTeamLeader = new JTextField();
        add(txtTeamLeader);


        add(new JLabel("Team Size:"));
        String[] sizes = {"1-3", "4-6", "7-10", "10+"};
        comboTeamSize = new JComboBox<>(sizes);
        add(comboTeamSize);


        add(new JLabel("Project Type:"));
        String[] types = {"Web", "Mobile", "Desktop", "API"};
        comboProjectType = new JComboBox<>(types);
        add(comboProjectType);


        add(new JLabel("Start Date (DD/MM/YYYY):"));
        txtStartDate = new JTextField();
        add(txtStartDate);


        btnSave = new JButton("Save");
        btnClear = new JButton("Clear");
        add(btnSave);
        add(btnClear);




        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = txtProjectName.getText();
                String leader = txtTeamLeader.getText();
                String size = (String) comboTeamSize.getSelectedItem();
                String type = (String) comboProjectType.getSelectedItem();
                String date = txtStartDate.getText();


                if (name.trim().isEmpty() || leader.trim().isEmpty() || date.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }


                try (BufferedWriter writer = new BufferedWriter(new FileWriter("projects.txt", true))) {

                    String recordTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

                    writer.write("=== Project Entry ===\n");
                    writer.write("Project Name : " + name + "\n");
                    writer.write("Team Leader  : " + leader + "\n");
                    writer.write("Team Size    : " + size + "\n");
                    writer.write("Project Type : " + type + "\n");
                    writer.write("Start Date   : " + date + "\n");
                    writer.write("Record Time  : " + recordTime + "\n");
                    writer.write("======\n\n");

                    JOptionPane.showMessageDialog(null, "Project saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "File saving error!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });


        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtProjectName.setText("");
                txtTeamLeader.setText("");
                txtStartDate.setText("");
                comboTeamSize.setSelectedIndex(0);
                comboProjectType.setSelectedIndex(0);
            }
        });
    }
}