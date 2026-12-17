
import java.util.Scanner;

/**
 * Ejercicio 02: "Escriba un programa que permita presentar la siguiente serie:
 *
 * 1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos "
 *
 * @author Antony, Jhoel
 * @version 1.0
 */
public class Ejercicio02_Serie {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int a = 0, b = 1, fib, cantP = 1, sec = 2, lim = 10;
        boolean esPrimo = true;
        fib = a + b;
        while (cantP <= lim) {
            for (int i = 2; i < sec; i++) {
                if (sec % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo == true) {
                System.out.print(fib + "/" + sec + ", ");
                fib = a + b;
                a = b;
                b = fib;
                cantP++;
            }
            sec++;
            esPrimo = true;
        }
        System.out.println("");
    }
}
/**
 * *
 * EVIDENCIA DEL RUN:
 * run-single:
1/2, 1/3, 2/5, 3/7, 5/11, 8/13, 13/17, 21/19, 34/23, 55/29, 
BUILD SUCCESSFUL (total time: 0 seconds)

 */
