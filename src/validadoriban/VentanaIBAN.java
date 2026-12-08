
package validadoriban;

                 /*******************************************/                 
                   /*            autor:     KATIA FRA PÉREZ                */
        /**********************************************************************/

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;



public class VentanaIBAN extends JFrame {

    
   private JPanel panel;
//constructor
   public VentanaIBAN(){
       
        setTitle("Validador de IBAN");// título
        setSize(450, 300);//tamaño de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// x para cerrar
        setLocationRelativeTo(null); //colocar en el centro
        
//nuevo panel y su colocación        
        panel = new JPanel();
        panel.setLayout(new BorderLayout());
        
//mensaje de solicitud de IBAN y su colocación
         JLabel etiqueta = new JLabel("Introduce tu IBAN:");
        panel.add(etiqueta, BorderLayout.NORTH);
        
//campo donde introducir el IBAN        
        JTextField campoIBAN = new JTextField(24);
        panel.add(campoIBAN, BorderLayout.CENTER);
        
//Nuevo botón para comprobar el código        
        JButton botonValidar = new JButton ("comprobar");
        panel.add(botonValidar,BorderLayout.SOUTH);

//activar el escuchador que permite que se haga las acciones al pulsar el botón        
        botonValidar.addActionListener(e -> {
//coger el texto que hay en el campo donde se introduce el IBAN
            String iban = campoIBAN.getText();
//crear un nuevo objeto validador en el que meter el método de validación de formato IBAN
            Validador validador = new Validador();
            boolean formatoCorrecto = validador.validarFormato(iban);
/*si el formato es correcto se aplica el método de mod97 y se nos dice que el IBAN es
    válido, en caso contrario nos informa del fallo*/
            if (formatoCorrecto){
                ValidadorCD control = new ValidadorCD();
                boolean digitosCorrectos = control.validarDigitosControl(iban);
                if (digitosCorrectos){
                    JOptionPane.showMessageDialog(this, "El IBAN es válido");                   
                }else{
                    JOptionPane.showMessageDialog(this, "Dígitos de control incorrectos");
                }
            }
//si el formato no es correcto se mostrará un mensaje 
            if (!formatoCorrecto){
            JOptionPane.showMessageDialog(this,"El formato no es correcto");
            }
        });
        
        add(panel);
   }
}
