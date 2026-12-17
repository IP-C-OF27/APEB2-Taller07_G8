import java.util.Scanner;
import java.util.Arrays;
/**
 * Ejercicio 03: "Genera una aplicación que permita ingresar valores a un
 * arreglo de cadenas. El arreglo almacena el número de elementos que el usuario
 * lo disponga. Se puede plantear el escenario que se ingresen nombres de marcas
 * de vehículos.
 *
 * Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe
 * permitir ingresar ese número de elementos.
 * 
 * Considerar las siguientes excepciones, no se contabilizan dentro del número
 * de elementos, marcas que empiecen con las letras A, C, T."
 * @author Jhoel, Antony
 * @version 1.0
 */
public class Ejercicio03_MarcaVehiculo {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int tamanio = 0;
        String marca;
        System.out.print("Deme tamanio: ");
        tamanio = tcl.nextInt();
        String marcas[] = new String[tamanio];
        for (int i = 0; i < marcas.length; i++) {
            while(true){
                System.out.print("Deme marca: ");
                marca = tcl.next();
                char ini = marca.charAt(0);
                if(ini != 'A' && ini != 'C' && ini != 'T')
                    break;
                else
                    System.out.println("Error marca");
            }
            marcas[i] = marca;   
        }
        System.out.println("INGRESOS EXITOSOS LAS MARCAS INGRESADAS SON: \n" 
                + Arrays.toString(marcas));
        /*for (String Marca : marcas) {
            System.out.println(Marca);
        }*/
    }
}
/**
 * *
 * EVIDENCIA DEL RUN:
run:
Deme tamanio: 5
Deme marca: Ford
Deme marca: Honda
Deme marca: Mazda
Deme marca: Nissan
Deme marca: Kia
INGRESOS EXITOSOS LAS MARCAS INGRESADAS SON: 
[Ford, Honda, Mazda, Nissan, Kia]
BUILD SUCCESSFUL (total time: 15 seconds)
 */

        
