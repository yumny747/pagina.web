import java.util.Scanner;
import java.util.LinkedList;

public class menu {
public static void main(String [] args){
    metodoo m= new metodoo();
    LinkedList<objEstudianteing> lista =new LinkedList<>();
    
    Scanner sc=new Scanner(System.in);
    boolean continuar= true;
    int opt=0;
    while (continuar) {
        System.out.println("Escoja una opcion");
        System.out.println("1:registrode estudiante");
        System.out.println("2:registro de prestamo");
        System.out.println("3:mostrar registro");
        System.out.println("4:exportar");
        System.out.println("5:salir");
        opt=sc.nextInt();
        switch (opt) {

            case  1 :
                lista=m.registrodeestudiante(lista);


                break;
              
                case  2:
                lista=m.registrodeprestamo(lista);
                break;
               
                case  3:
                m.mostrarregistro(lista);
                break;

                case  4:
                lista=m.exportar(lista);
                break;
        
        
            case 5:
            continuar=false;
                break;
        }
        
    }
}
}
