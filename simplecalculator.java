import java.awt.*;
import java.awt.event.*;

public class simplecalculator extends Frame implements ActionListener {

    TextField t1, t2, result;
    Button add, sub, mul, div;

    simplecalculator() {

      
        t1 = new TextField();
        t2 = new TextField();
        result = new TextField();
        result.setEditable(false);

        add = new Button("+");
        sub = new Button("-");
        mul = new Button("*");
        div = new Button("/");

      
        setLayout(new GridLayout(5, 2, 5, 5));

        add(new Label("Enter Number 1:"));
        add(t1);

        add(new Label("Enter Number 2:"));
        add(t2);

        add(add);
        add(sub);
        add(mul);
        add(div);

        add(new Label("Result:"));
        add(result);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        setTitle("Simple Calculator");
        setSize(300, 250);
        setVisible(true);

        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());
            double res = 0;

            if (e.getSource() == add)
                res = a + b;
            else if (e.getSource() == sub)
                res = a - b;
            else if (e.getSource() == mul)
                res = a * b;
            else if (e.getSource() == div)
                res = a / b;

            result.setText(String.valueOf(res));

        } catch (Exception ex) {
            result.setText("Invalid Input");
        }
    }

    public static void main(String[] args) {
        new simplecalculator();
    }
}
