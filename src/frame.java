import javax.swing.*;
import java.awt.*;
class frame {
    public JLabel lab1, lab2, lab3, lab4, lab5, lab6, lab7;
    JTextArea ar1;
    public JTextField txt1, txt2, txt3, txt4, txt5, txt6;
    public JButton but1, but2;
    public frame() {

        JFrame form1 = new JFrame("Trig");
        form1.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        form1.setBounds(750,400,450,600);
        form1.setLayout(null);
        form1.addWindowFocusListener(new windowListen(form1));

        JPanel panel1 = new JPanel();

        panel1.setLayout(null);
        panel1.setBounds(0,0,450,700);
        panel1.setBackground(Color.gray);




        lab1 = new JLabel("Angle A: ");
        lab1.setBounds(10,10,50,35);

        lab2 = new JLabel("Angle B: ");
        lab2.setBounds(10, 55, 50, 35 );

        lab3 = new JLabel("Angle C: ");
        lab3.setBounds(10,100,50, 35 );

        lab4 = new JLabel("Side A");
        lab4.setBounds(250,10,50,35);

        lab5 = new JLabel("Side B");
        lab5.setBounds(250,55,50,35);


        lab6 = new JLabel("Side C");
        lab6.setBounds(250,100,50,35);

        lab7 = new JLabel("Triangle: "); //Area
        lab7.setBounds(5,160, 70,35);

        ar1 = new JTextArea(); //Calculation
        ar1.setBounds(85,170, 170,350);
        ar1.setBackground(Color.pink);
        ar1.setEditable(false);


        txt1 = new JTextField(); //Angle A textfield
        txt1.setBounds(65,10,85,35);



        txt2 = new JTextField(); //Angle B textfield
        txt2.setBounds(65,55,85,35);


        txt3 = new JTextField(); //Angle C textfield
        txt3.setBounds(65,100,85,35);


        txt4 = new JTextField(); //Side A
        txt4.setBounds(305,10,85,35);


        txt5 = new JTextField();//Side B
        txt5.setBounds(305,55, 85, 35);


        txt6 = new JTextField();// Side C
        txt6.setBounds(305,100, 85, 35);



        but1 = new JButton("Calculate");
        but1.setBounds(290, 400, 100,35);
        but1.addActionListener(new but1Listener(txt1,txt2,txt3,txt4,txt5,txt6, ar1));
        but1.requestFocusInWindow();

        but2 = new JButton("Clear Fields");
        but2.setBounds(265,170,125,35);
        but2.addActionListener(new but2Listener(txt1,txt2,txt3,txt4,txt5,txt6, ar1));

        panel1.add(but1);
        panel1.add(but2);

        panel1.add(txt1);
        panel1.add(txt2);
        panel1.add(txt3);
        panel1.add(txt4);
        panel1.add(txt5);
        panel1.add(txt6);


        panel1.add(lab1);
        panel1.add(lab2);
        panel1.add(lab3);
        panel1.add(lab4);
        panel1.add(lab5);
        panel1.add(lab6);
        panel1.add(lab7);

        panel1.add(ar1);

        form1.add(panel1);
        form1.setAlwaysOnTop(true);
        form1.setVisible(true);
    }
}
