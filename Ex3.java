// Leonardo xaveir santana santos
import java.util.Scanner;
public class Ex3 {
    public static void main(String[] args){
        System.out.println(" Insira o periodo que estuda (DIGITE APENAS M/V/N)");
        Scanner leitor = new Scanner (System.in);
        String periodo = leitor.nextLine();
        switch (periodo) {
            case "M":
                System.out.println("Matutino");
                System.out.println("Bom dia");
                break; 
            case "V":
                System.out.println("Vespertino");
                System.out.println("Boa tarde");
                break;
            case "N":
                System.out.println("Noturno");
                System.out.println("Boa noite");
                break;
        
            default:
            System.out.println("item invalido ");
                break;
        }
        
    }
    
}
