
import java.util.LinkedList;
import java.util.Scanner;

public class resposta{

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> Lista = new LinkedList<>();

        while (true) {
            System.out.print("Digite um número: ");
            int x = sc.nextInt();
            Lista.add(x);

            if(x == -1){
                break;
            }
        }

        int maior = Lista.get(0);
        int menor = Lista.get(0);
        int soma = 0;

        for(int i=0; i < Lista.size(); i++){
            Integer n = Lista.get(i);
            soma += Lista.get(i);

            if(n > maior){
                maior = n;
            }

            if(n < menor){
                menor = n;
            }
        }

        int media = soma / Lista.size();


        System.out.println("==========================");
        System.out.println("Numeros digitados: " + Lista);
        System.out.println("Foram digitados (" + Lista.size() + ") números");
        System.out.println("O maior numero digitado foi: " + maior); 
        System.out.println("O menor numero digitado foi: " + menor);
        System.out.println("A media dos numeros digitados é: " + media);
        System.out.println("Fim do programa!");
        System.out.println("==========================");

    }

}