import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class DistanceConverter extends JFrame implements ActionListener{
    JTextField txtDistance;
    JComboBox<String>cmbFrom,cmbTo;
    JButton btnConvert;
    JLabel lblResult;
    public DistanceConverter(){
        setLayout(new FlowLayout());
        setSize(400,450);
        setTitle("The Distance Converter application");
        txtDistance=new JTextField(14);
        add(txtDistance);

        cmbFrom=new JComboBox<>();
        cmbFrom.addItem("Meters");
        cmbFrom.addItem("KiloMeters");
        cmbFrom.addItem("Miles");

        cmbTo=new JComboBox<>();
        cmbTo.addItem("Meters");
        cmbTo.addItem("kilometers");
        cmbTo.addItem("Miles");

        btnConvert=new JButton();
        btnConvert.addActionListener(this);

        lblResult=new JLabel("Result");
        add(new JLabel("Distance"));
        add(lblResult);
        add(cmbFrom);
        add(cmbTo);
        add(btnConvert);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try{
            double value=Double.parseDouble(txtDistance.getText());
            double meters=value;
            if(cmbFrom.getSelectedItem().equals("kilometers"))
                meters = value * 1000;
            else if(cmbFrom.getSelectedItem().equals(" Miles"));
            meters = value * 1609;
            if(cmbTo.getSelectedItem().equals("kilometers"))
                meters = value / 1000;
            else if(cmbTo.getSelectedItem().equals(" Miles"));
            meters = value / 1609;
            lblResult.setText("Result: " + meters);
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this, "Please enter a valid number");
        }

    }
    public static void main(String[] args){
        new DistanceConverter();
    }
}

