// Leonardo Xavier Santana Santos
import java.util.Scanner;
public class Ex6{
    public static void main(String[]args){
        Scanner leitor = new Scanner(System.in);
        System.out.println("insira o codigo do seu pedido:");
        System.out.println("100 - cachorro quente R$ 1,20 ");
        System.out.println("101 - bauru simples R$ 1,30");
        System.out.println("102 - bauru com ovo R$ 1,50");
        System.out.println("103 - hamburguer    R$ 1,20");
        System.out.println("104 - cheeseburguer R$ 1,30");
        System.out.println("105 - refrigerante  R$ 1,00");
        int produto = leitor.nextInt();
        
        System.out.println("insira a quantidade:");
        double qtd = leitor.nextDouble();
        
        switch (produto) {

                case 100:
                double valor1 = (1.20 * qtd);
        System.out.printf("valor a ser pago R$ %.2f" , valor1);
                break;
                case 101:
                double valor2 = (1.30 * qtd);
        System.out.printf("valor a ser pago R$ %.2f" , valor2);
                break;
                case 102:
                double valor3 = (1.50 * qtd);
        System.out.printf("valor a ser pago R$ %.2f",valor3);
                break;
                case 103:
                double valor4 = (1.20 * qtd);
        System.out.printf("valor a ser pago R$ %.2f",valor4);
                break;
                case 104:
                double valor5 = (1.30 * qtd);
        System.out.printf("valor a ser pago R$ %.2f",valor5);
                break;
                case 105:
                double valor6 = (1.00 * qtd);
        System.out.printf("valor a ser pago R$ %.2f",valor6);
                break;
        
            default:
            System.out.println("item digitado invalido");
                break;
        }

    }
}
