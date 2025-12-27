/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pizzaservingscalculator;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Color;

/**
 *
 * @author ap231
 */
public class PizzaServingsCalculator extends JFrame{

    /**
     * @param args the command line arguments
     */
    private final GridLayout gridLayOut;
    private final JButton button;
    private final JLabel titleLable;
    private final JLabel inputLable;
    private final JPanel middlePanel;
    private final JTextField sizeInput;
    private final JLabel outputLable;
    
    
    public PizzaServingsCalculator(){
        super("Pizza Servings Calculator");
        gridLayOut = new GridLayout(4,1);
        setSize(350,300);
        setLayout(gridLayOut);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        button = new JButton("Calculate Servings");
        titleLable = new JLabel("Pizza Servings Calculator", JLabel.CENTER);
        inputLable = new JLabel("Enter the size of the pizza in inches:");
        sizeInput = new JTextField(4);
        middlePanel = new JPanel();
        middlePanel.add(inputLable);
        middlePanel.add(sizeInput);
        outputLable = new JLabel("", JLabel.CENTER);
        
    }
    public void calculator(){
        double size = Double.parseDouble(sizeInput.getText());
        double servings = Math.pow((size/8),2);
        outputLable.setText(String.format("%s%s%s%.2f%s", "A ",sizeInput.getText()," inch pizza will serve ", servings, " people."));
        
    }
    private class ButtonHandler implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent event) {
            calculator();
        }
    }
    
    public void setUp(){
        ButtonHandler handler = new ButtonHandler();
        button.addActionListener(handler);
        titleLable.setForeground(Color.RED);
        add(titleLable);
        add(middlePanel);
        add(button);
        add(outputLable);
        
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        PizzaServingsCalculator calc = new PizzaServingsCalculator();
        calc.setVisible(true);
        calc.setUp();
        
    }
    
}
