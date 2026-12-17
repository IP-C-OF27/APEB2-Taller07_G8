import java.util.Random;
public class NewClass {
    public static void main(String[] args) {
        //DECLARACION E INICIALIZACION DE ARREGLOS
        //tipo nombArreglo [] = new tipo [tamano];
        //DECLARACION           INCIALIZACION
        int cantVotosAlcaldes[] = new int[12];
        Random ale = new Random();
        cantVotosAlcaldes[0] = ale.nextInt(1001);
        cantVotosAlcaldes[1] = ale.nextInt(1001);
        cantVotosAlcaldes[2] = ale.nextInt(1001);
        //....
        //cantVotosAlcaldes[11] = ale.nextInt(1001);
    }  
}
