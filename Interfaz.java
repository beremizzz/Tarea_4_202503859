import java.awt.Color; 
import java.awt.Image;
import java.awt.event.*;
import java.awt.Font;
import javax.swing.*;


public class Interfaz extends JFrame implements ActionListener{
    //Atributos
    public JLabel lbl1;
    public JButton btn1;

    //Constructor
    public Interfaz(){
        ventana();

        //Labels
        lbl1 = new JLabel("Bienvenido a la carrera");
        lbl1.setBounds(292,10,315,30);
        lbl1.setForeground(Color.RED);
        lbl1.setFont(new Font("Consola",Font.BOLD,28));
        add(lbl1);

        //Botones
        btn1 = new JButton("Iniciar Carrera");
        btn1.setFont(new Font("Consola",Font.BOLD, 14));
        btn1.setBounds(375, 60, 150, 30);
        btn1.addActionListener(this);
        add(btn1);

    }//fin del constructor

    //Metodo actionPerformed
    public void actionPerformed(ActionEvent e){

    }//fin del metodo actionPerformed 

    //Metodo para mostrar el la ventana
    public void ventana(){
        setTitle("Tarea_4_Carrera_202503859");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

    }//fin del metodo panel

}//fin de clase Interfaz