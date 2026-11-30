import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner Sc = new Scanner(System.in);

        System.out.print("Digite um numero");
        double numero1 = Double.parseDouble(Sc.nextLine().replace(",", "."));

        System.out.print("Digite a operação:");
        String operação = Sc.nextLine();

        System.out.print("Digite outro numero:");
        double numero2 = Double.parseDouble(Sc.nextLine().replace(",", "."));

        double resultado = 0;

        {
            if (operação.equals("+")) {
                resultado = numero1 + numero2;
                System.out.print("SEU RESULTADO É:" + resultado);
            } else if (operação.equals("-")) {
                resultado = numero1 - numero2;
                System.out.print("SEU RESULTADO É:" + resultado);
            } else if (operação.equals("*")) {
                resultado = numero1 * numero2;
                System.out.print("SEU RESULTADO É:" + resultado);
            } else if (operação.equals("/")) {
                resultado = numero1 / numero2;
                System.out.print("SEU RESULTADO É:" + resultado);
            } else {
                System.out.print("operação invalida,tente novamente.");
            }


        }
    }
}



