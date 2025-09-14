// Leonardo xaveir santana santos
import java.util.Scanner;
public class Ex4 {
    public static void main(String[] args){
        Scanner leitor = new Scanner (System.in);
        System.out.println("Digite o plano de trabalho do funcionário (A, B ou C):");
        String plano = leitor.nextLine().toUpperCase();

        System.out.println("Digite o salário atual do funcionário:"); 
          double salario = leitor.nextDouble();

       double novosalario; 

        switch (plano) {
            case "A":
             novosalario = salario + (salario * 0.10);
                break; 
            case "B":
             novosalario = salario + (salario * 0.15);
                break;
            case "C":
             novosalario = salario + (salario * 0.20); 
                break;
        
            default:
            System.out.println("item invalido ");
              
            return;

        }

         System.out.printf("O novo salário do funcionário é: %.2f R$ " , novosalario);
    }
    
}
