import java.awt.Color; 
import java.awt.Image;
import java.awt.event.*;
import java.awt.Font;
import javax.swing.*;


public class Interfaz extends JFrame implements ActionListener{
    //Atributos
    public JLabel lbl1, lblTortuga, lblCarro, lblPersona, lblCaballo, lblAvion, lblGanador;
    public JButton btn1;

    private String ganador = null;
    private int corredoresTerminados = 0;

    //Constructor
    public Interfaz(){
        ventana();

        //Labels
            //bienvenida
        lbl1 = new JLabel("Bienvenido a la carrera");
        lbl1.setBounds(292,10,315,30);
        lbl1.setForeground(Color.RED);
        lbl1.setFont(new Font("Consola",Font.BOLD,28));
        add(lbl1);
        
        //ganador
        lblGanador = new JLabel("");
        lblGanador.setBounds(350,600, 400, 30);
        lblGanador.setForeground(Color.BLUE);
        lblGanador.setFont(new Font("Consola",Font.BOLD,28));
        add(lblGanador);

            //imagen de la tortuga
        ImageIcon torOrig = new ImageIcon("/C://Users//Carlos//Desktop//Tarea_4_202503859//img//tortuga.png/");
        Image torEscalada = torOrig.getImage().getScaledInstance(64, 68, Image.SCALE_SMOOTH);
        ImageIcon torEscalado = new ImageIcon(torEscalada);

        lblTortuga = new JLabel(torEscalado);
        lblTortuga.setBounds(38,125, 64, 48);
        add(lblTortuga);

            //imagen de la persona
        ImageIcon perOrig = new ImageIcon("/C://Users//Carlos//Desktop//Tarea_4_202503859//img//persona.png/");
        Image perEscalada = perOrig.getImage().getScaledInstance(64, 68, Image.SCALE_SMOOTH);
        ImageIcon perEscalado = new ImageIcon(perEscalada);

        lblPersona = new JLabel(perEscalado);
        lblPersona.setBounds(42, 225, 60, 68);
        add(lblPersona);

            //imagen del carro
        ImageIcon carOrig = new ImageIcon("/C://Users//Carlos//Desktop//Tarea_4_202503859//img//carro.png/");
        Image carEscalada = carOrig.getImage().getScaledInstance(90, 94, Image.SCALE_SMOOTH);
        ImageIcon carEscalado = new ImageIcon(carEscalada);

        lblCarro = new JLabel(carEscalado);
        lblCarro.setBounds(20, 325, 82, 68);
        add(lblCarro);

            //imagen del ccaballo
        ImageIcon cabOrig = new ImageIcon("/C://Users//Carlos//Desktop//Tarea_4_202503859//img//caballo.png/");
        Image cabEscalada = cabOrig.getImage().getScaledInstance(75, 79, Image.SCALE_SMOOTH);
        ImageIcon cabEscalado = new ImageIcon(cabEscalada);

        lblCaballo = new JLabel(cabEscalado);
        lblCaballo.setBounds(37, 425, 65, 68);
        add(lblCaballo);

            //imagen del avion
        ImageIcon aviOrig = new ImageIcon("/C://Users//Carlos//Desktop//Tarea_4_202503859//img//avion.png/");
        Image aviEscalada = aviOrig.getImage().getScaledInstance(90, 94, Image.SCALE_SMOOTH);
        ImageIcon aviEscalado = new ImageIcon(aviEscalada);

        lblAvion = new JLabel(aviEscalado);
        lblAvion.setBounds(21, 525, 81, 48);
        add(lblAvion);    

        //linea de salida
        JLabel lineaSalida = new JLabel();
        lineaSalida.setOpaque(true);
        lineaSalida.setBackground(Color.DARK_GRAY);
        lineaSalida.setBounds(104, 115, 7, 495);
        add(lineaSalida);

        //linea de meta
        JLabel lineaMeta = new JLabel();
        lineaMeta.setOpaque(true);
        lineaMeta.setBackground(Color.RED);
        lineaMeta.setBounds(820, 115, 6, 490);
        add(lineaMeta);

        //Botones
        btn1 = new JButton("Iniciar Carrera");
        btn1.setFont(new Font("Consola",Font.BOLD, 14));
        btn1.setBounds(375, 60, 150, 30);
        btn1.addActionListener(this);
        add(btn1);

    }//fin del constructor

    //Metodo actionPerformed
    public void actionPerformed(ActionEvent e){

        btn1.setEnabled(false);
        ganador = null;
        corredoresTerminados = 0;
        lblGanador.setText("Carrera en curso...");

        Corredor hTortuga = new Corredor("Tortuga", lblTortuga, 820, this);
        Corredor hPersona = new Corredor("Persona", lblPersona, 820, this);
        Corredor hCarro   = new Corredor("Carro", lblCarro, 820, this);
        Corredor hCaballo = new Corredor("Caballo", lblCaballo, 820, this);
        Corredor hAvion   = new Corredor("Avión", lblAvion, 820, this);

        hTortuga.start();
        hPersona.start();
        hCarro.start();
        hCaballo.start();
        hAvion.start();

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


        // Métodos de control
    public synchronized void registrarLlegada(String nombreCorredor) {
        if (ganador == null) {
            ganador = nombreCorredor;
            lblGanador.setText("Ganador: " + ganador);
        }

        corredoresTerminados++;
        if (corredoresTerminados == 5) {
            btn1.setEnabled(true);
        }
    }
}//fin de clase Interfaz