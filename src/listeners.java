import javax.swing.*;
import java.awt.event.*;

class but1Listener implements ActionListener {
    JTextField txt1,txt2,txt3,txt4,txt5,txt6;
    JTextArea lab8;
    public but1Listener(JTextField txt1, JTextField txt2, JTextField txt3, JTextField txt4, JTextField txt5, JTextField txt6, JTextArea lab8) {
        this.txt1 = txt1;
        this.txt2 = txt2;
        this.txt3 = txt3;
        this.txt4 = txt4;
        this.txt5 = txt5;
        this.txt6 = txt6;
        this.lab8 = lab8;

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (txt1.getText().isEmpty()) {
            txt1.setText("0");
        }
        if (txt2.getText().isEmpty()) {
            txt2.setText("0");
        }
        if (txt3.getText().isEmpty()) {
            txt3.setText("0");
        }
        if (txt4.getText().isEmpty()) {
            txt4.setText("0");
        }
        if (txt5.getText().isEmpty()) {
            txt5.setText("0");
        }
        if (txt6.getText().isEmpty()) {
            txt6.setText("0");
        }
        Triangle t = new Triangle(
                Double.parseDouble(txt1.getText() ),
                Double.parseDouble(txt2.getText() ),
                Double.parseDouble(txt3.getText() ),
                Double.parseDouble(txt4.getText() ),
                Double.parseDouble(txt5.getText() ),
                Double.parseDouble(txt6.getText() ));
        lab8.setText(t.start() );

    }
}
class but2Listener implements ActionListener {
    JTextField txt1,txt2,txt3,txt4,txt5,txt6;
    JTextArea ar1;

    public but2Listener(JTextField txt1, JTextField txt2, JTextField txt3, JTextField txt4, JTextField txt5, JTextField txt6, JTextArea ar1) {
        this.txt1 = txt1;
        this.txt2 = txt2;
        this.txt3 = txt3;
        this.txt4 = txt4;
        this.txt5 = txt5;
        this.txt6 = txt6;
        this.ar1 = ar1;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        txt1.setText("");
        txt2.setText("");
        txt3.setText("");
        txt4.setText("");
        txt5.setText("");
        txt6.setText("");
        ar1.setText("");
    }
}
class windowListen implements WindowFocusListener {
    JFrame form;
    public windowListen (JFrame form) {
        this.form = form;
    }
    @Override
    public void windowGainedFocus(WindowEvent e) {
        form.setTitle("Welcome");
    }

    @Override
    public void windowLostFocus(WindowEvent e) {
        form.setTitle("Miss You :(");
    }
}
