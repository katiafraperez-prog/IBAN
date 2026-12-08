
package validadoriban;

                       /*******************************************/                 
                   /*            autor:     KATIA FRA PÉREZ                */
        /**********************************************************************/

import java.util.Scanner;


public class ValidadorIBAN {


    public static void main(String[] args) {

//La ventana donde se verá todo        
        VentanaIBAN ventana = new VentanaIBAN();
        ventana.setVisible(true);
 
/**REcoge el mensaje introducido por consola y lo guarda en una variable string*/       
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca su código IBAN ");
        String iban = entrada.nextLine();
        

/**================Creamos dos objetos que llamen a los métodos=================**/        
       Validador validador = new Validador();
       ValidadorCD control = new ValidadorCD();

/**========Llamada al método que identifica si es correcta la estructura=======**/       
       boolean formatoCorrecto = validador.validarFormato(iban);
       System.out.println("formato correcto " + formatoCorrecto);
       
/**En caso de que el formato sea correcto, llamamos a validar CD*/       
       if (formatoCorrecto){
       boolean digitosCorrectos = control.validarDigitosControl(iban);
       System.out.println("Digitos correctos " + digitosCorrectos);
       }
    }
    
}
