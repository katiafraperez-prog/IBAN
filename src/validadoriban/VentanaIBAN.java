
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
import java.awt.Color;
import javax.swing.BorderFactory;
import java.awt.GridLayout;

public class VentanaIBAN extends JFrame {

    
   private JPanel panel;
/**constructor**/
   public VentanaIBAN(){
       
        setTitle("Validador de IBAN");// título
        setSize(450, 300);//tamaño de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// x para cerrar
        setLocationRelativeTo(null); //colocar en el centro
        
/**nuevo panel, colocación, color y márgenes**/ 
        panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));
        panel.setBackground(new Color(20, 43, 69));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
/**mensaje de solicitud de IBAN,su colocación y color**/ 
         JLabel etiqueta = new JLabel("Introduce tu IBAN:");
        panel.add(etiqueta);
        etiqueta.setForeground(Color.WHITE);
        
/**campo donde introducir el IBAN con fondo blanco y texto azul marino**/        
        JTextField campoIBAN = new JTextField(24);
        panel.add(campoIBAN);
        campoIBAN.setBackground(Color.WHITE);
        campoIBAN.setForeground(new Color(20, 43, 69));
        
/**Nuevo botón para comprobar el código y su aspecto**/        
        JButton botonValidar = new JButton ("comprobar");
        panel.add(botonValidar);
        botonValidar.setBackground(new Color(37, 133, 207));
        botonValidar.setForeground(Color.WHITE);
        botonValidar.setFocusPainted(false);


        
/**activar el escuchador que permite que se haga las acciones al pulsar el botón **/        
        botonValidar.addActionListener(e -> {
//variable para guardar la respuesta       
        int respuesta;            
            
/**coger el texto que hay en el campo donde se introduce el IBAN**/ 
            String iban = campoIBAN.getText();
/**crear un nuevo objeto validador en el que meter el método de validación de formato IBAN**/ 
            Validador validador = new Validador();
            boolean formatoCorrecto = validador.validarFormato(iban);
/**si el formato es correcto se aplica el método de mod97 y se nos dice que el IBAN es
    válido, en caso contrario nos informa del fallo**/ 
            if (formatoCorrecto){
                ValidadorCD control = new ValidadorCD();
                boolean digitosCorrectos = control.validarDigitosControl(iban);
                if (digitosCorrectos){
                    JOptionPane.showMessageDialog(this, "El IBAN es válido");                   
                }else{
                    JOptionPane.showMessageDialog(this, "Dígitos de control incorrectos");
                }
            }
/**si el formato no es correcto se mostrará un mensaje**/  
            if (!formatoCorrecto){
            JOptionPane.showMessageDialog(this,"El formato no es correcto");
            }
 //interactúa con el usuario para validar nuevo IBAN           
            respuesta = JOptionPane.showConfirmDialog(this,"¿Deseas validar otro IBAN?","Continuar",
            JOptionPane.YES_NO_OPTION);
//Si elige si, se limpia la pantalla, y si eleige no, se cierra el programa
            if (respuesta == JOptionPane.YES_OPTION) {
                campoIBAN.setText("");
            } else {
                dispose();
            }
        });
        
        add(panel);
   }
}
