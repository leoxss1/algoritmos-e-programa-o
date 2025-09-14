import java.util.Scanner;

public class Ex1{
     public static void main(String[] args){
      System.out.println(" == Insira os Numeros (DE 1 A 7) == ");
  
      Scanner leitor = new Scanner(System.in);
       int menu = leitor.nextInt();
       switch (menu){
         case 1:
         System.out.println("DOMINGO");
         break;
         case 2:
         System.out.println("SEGUNDA");
        break;

       case 3: 
       System.out.println("TERÇA");
         break;

         case 4:
         System.out.println("QUARTA");
         break;

         case 5:
         System.out.println("QUINTA");
         break;

         case 6:
         System.out.println("SEXTA");
         break;

         case 7:
         System.out.println("SABADO");
         break;

         default:
         System.out.println(" Item invalido");
         break;
       }


   }
}