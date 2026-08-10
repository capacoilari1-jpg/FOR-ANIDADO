import java.util.*;
public class Ejercicio_if1 {
    static public void main(String[] args) {
        int vacaciones=0;
        Scanner s= new Scanner(System.in);
        System.out.println("Ingrese años trabajados: ");
        int años=s.nextInt();
        if(años<5){
           vacaciones=10;
        }
        else if(años<10){
            vacaciones=15;
        }
        else {
            vacaciones=20;
        }
        System.out.println("Sus vacaciones son "+vacaciones+" dias");

    }
}