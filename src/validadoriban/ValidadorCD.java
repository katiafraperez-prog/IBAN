
package validadoriban;

//Los int los long no manejan suficientes cifras
import java.math.BigInteger;

            /*******************************************/                 
      /*            autor:     KATIA FRA PÉREZ                */
/**********************************************************************/

public class ValidadorCD {

/**============Método que valida los dígitos de control con mod97===============**/    
    public boolean validarDigitosControl(String iban){
/**quitar espacios*/
    iban = iban.replaceAll("\\s", "");

/**Variable para guardar valores que castear a int*/
    String numeroConvertido = ""; 
      
/**Este método nos permite coger una parte del string, en este caso, los 4 
        primeros caracteres que luego añadimos al final Empezamos en 4 y luego añadimos
            lo que habia de 0 a 3 parando en el 4*/
        String ibanReorganizado = iban.substring(4) + iban.substring(0, 4);
/**======================Recorremos el iban reorganizado========================*/
            for (int i=0; i<ibanReorganizado.length(); i++){
                char caracter = ibanReorganizado.charAt(i);
            
/**Si el caracter es una letra se añade su valor ASCII al valor de número convertido y se resta -55*/ 
            if (Character.isLetter(caracter)) {
                numeroConvertido += (int)caracter -55;
/**Si no, solamente se guarda el carcater que es número ya de por sí*/
            }else{
                numeroConvertido += caracter;
            }    
        }
/**Nueva variable capaz de almacenar cifras grandes que almacene el numero convertido**/            
    BigInteger numeroIBAN = new BigInteger(numeroConvertido);
/**Variable que almacenará el resto al dividir entre 97 con la función módulo de BigInteger**/   
    BigInteger resto = numeroIBAN.mod(BigInteger.valueOf(97));
    
/**Comprueba si devuelve de resto 1. Al trabajar con integer, tenemos que pasar el 
    valor de nuevo a int o especificar que sea el valor al correspondiente en integer*/    
        return resto.intValue() == 1;
    
   }
}