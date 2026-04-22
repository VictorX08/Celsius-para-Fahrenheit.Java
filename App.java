import java.util.Scanner;
public class App {
    public static void main (String[] args)throws Exception{
  Scanner sc = new Scanner(System.in);
  boolean rodando = true;
  while(rodando){
    System.out.println("1 - celsius para fahrenheit");
    System.out.println("2 - fahrenheit para celsius");
    System.out.println("0 - sair");
    System.out.print("Escolha uma opção: ");
    int opção = sc.nextInt();
    sc.nextLine();
    switch (opção){
         case 1:
            System.out.print("Digite a temperatura em Celsius: ");
            double celsius = sc.nextDouble();
            double fahrenheit = (celsius * 9.0/5) + 32;
            System.out.println("Temperatura em Fahrenheit: " + fahrenheit);
            break;
         case 2:
            System.out.print("Digite a temperatura em Fahrenheit: ");
            double fahrenheitValue = sc.nextDouble();
            double celsiusvalue = (fahrenheitValue - 32) * 5.0/9;
            System.out.println("Temperatura em Celsius: " + celsiusvalue);
        break;
         case 0:
        rodando = false;
        break;
        default:
            break;
    }


    }
}
}

