
package validadoriban;

             /*******************************************/                 
      /*            autor:     KATIA FRA PÉREZ                */
/**********************************************************************/
public class Validador {
    
    
/**Método de tipo String que nos sirve para que se eliminen los espacios en blanco,
    esto es una mejora para la gente que separa los números en 4, o como viene 
        en la cartilla del banco*/
    public String normalizarIBAN(String iban) {
        return iban.replaceAll("\\s", "");
    }
    
/**Método ValidarFOrmato, tipo boolean que va a decir si el formato es o no correcto*/
    public boolean validarFormato(String iban){
/**===============Si el IBAN es nulo o está vacío, devolverá un false============*/
        if (iban == null || iban.isEmpty()) {
            return false;
        }
/**================Llamada al método para eliminar los espacios=================*/
         iban = normalizarIBAN(iban);
/**==================Si el iban no comienza con ES, no vale=====================*/         
        if (!iban.startsWith("ES")){
            return false;   
        }
/**=================Si el iban no mide 24 caracteres, no vale===================*/           
        if (iban.length() !=24){
            return false;
        }
/**Creamos una variable de tipo entero llamada i que recorrerá el largo del IBAN desde
    el primer caracter numérico (2) y comprobará que todos son números, de lo 
        contrario, no nos vale*/
        for (int i=2; i < iban.length();i++){
        if (!Character.isDigit(iban.charAt(i))){
        return false;
            }
        }
    return true;}
}