// Leonardo xaveir santana santos
import java.util.Scanner;
public class Ex5 {
    public static void main(String[] args){
        Scanner leitor = new Scanner (System.in);
        
      System.out.println("insira dois numeros");
       double num1 = leitor.nextDouble();
        double num2 = leitor.nextDouble();
         leitor.nextLine();
        
          System.out.println("digite a operacao desejada:");
        System.out.println("m - média entre os números digitados ");
      System.out.println("s - diferença do maior pelo menor");
      System.out.println("p - produto entre os números digitados");
      System.out.println("d - divisão do primeiro pelo segundo");
      String plano = leitor.nextLine().toLowerCase();
       
double conta;
double conta2;
double conta3;
double conta4;
        switch (plano) {
            case "m":
            conta = (num1 + num2 )/2;
            System.out.println("resultado: " + conta);
                break; 
            case "s":
             conta2 = (num1  - num2 );
             System.out.println("resultado: " + conta2);
                break;
            case "p":
             conta3 = (num1 * num2);
            System.out.println("resultado: " + conta3 ); 
                break;
            case "D":
            conta4 = (num1 / num2);
            System.out.println("resultado: "+ conta4);
            break;
        
            default:
            System.out.println(" item invalido");
     }
    
}
}
