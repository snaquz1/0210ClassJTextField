import javax.swing.*;
import java.awt.event.*;
import java.io.IOException;

public class dlg extends JDialog {
    private JPanel contentPane;
    private JTextField Edit;
    private JButton BRun;


    public dlg() {
        Runtime rt = Runtime.getRuntime();
        setContentPane(contentPane);
        setModal(true);

        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        // call onCancel() on ESCAPE
        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
        BRun.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                var text = Edit.getText();
                switch (text){
                    case "Word":
                        try {
                            rt.exec("C:/Program Files/Microsoft Office/root/Office16/WINWORD.EXE");
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                        break;
                    case "Power Point":
                        try {
                            rt.exec("C:/Program Files/Microsoft Office/root/Office16/POWERPNT.EXE");
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                        break;
                    case "Excel":
                        try {
                            rt.exec("C:/Program Files/Microsoft Office/root/Office16/EXCEL.EXE");
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                        break;
                    default:
                        JOptionPane.showMessageDialog(Edit, "Ошибка ввода", "Ошибка", 2);
                        break;
                }

            }
        });
    }

    private void onOK() {
        // add your code here
        dispose();
    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void main(String[] args) {
        dlg dialog = new dlg();
        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }
}
