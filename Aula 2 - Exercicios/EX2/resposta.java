import java.util.Scanner;

public class resposta {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um numero com mais de um character: ");
        String numero = sc.nextLine();
        numero = numero.replace(" ", "");

        if(numero.length() <= 1){
            System.out.println("Entrada Inválida!");
        }

        else{

            for(int i = 0; i < numero.length(); i++){
                if(!Character.isDigit(numero.charAt(i))){
                    System.out.println("Entrada inválida!");
                    break;
                }
            }

            System.out.println("=============================");
            System.out.print("Resultado invertido: ");
            boolean multiplicar = false;
            int soma = 0;

            for(int i = numero.length() - 1; i >= 0; i--){
                char c = numero.charAt(i);
                int digito = c - '0';
                if(multiplicar){
                    digito = digito * 2;
                    if(digito > 9){
                        digito = digito - 9;
                    }
                }
                System.out.print(digito);
                soma += digito; 
                multiplicar = !multiplicar;
            }

            System.out.println("");
            System.out.println("Soma dos digitos: " + soma);
            if(soma % 10 == 0){
                System.out.println("Numero válido!");
            }
            else{
                System.out.println("Numero inválido!");
            }
            System.out.println("=============================");
        }
    }
}
