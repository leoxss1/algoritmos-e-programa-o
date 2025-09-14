// Leonardo xaveir santana santos
import java.util.Scanner;
public class Ex2 {
    public static void main(String[] args){
        System.out.println("insira os Numeros (DE 1 A 12)");
        
        Scanner leitor = new Scanner(System.in);
        int num = leitor.nextInt();
        switch ( num ) {
             case 1 :
                 System.out.println("JANEIRO");
                break;
             case 2:
                System.out.println("FEVEREIRO");
                break;
             case 3:
                System.out.println("MARÇO");
                break;
             case 4:
                System.out.println("ABRIL");
                break;
             case 5:
                System.out.println("MAIO");
                break;
             case 6 :
                System.out.println("JUNHO");
                break;
             case 7 :
                System.out.println("JULHO");
                break;
             case 8:
                System.out.println("AGOSTO");
                break;
             case 9:
                System.out.println("SETEMBRO");
                break;
             case 10:
                System.out.println("OUTUBRO");
                break;
             case 11:
                System.out.println("NOVEMBRO");
                break;
             case 12:
                 System.out.println("DEZEMBRO");
            break;
            default:
            System.out.println("item invalido digite apenas numeros!!!");
                break;
        }

  }
}
