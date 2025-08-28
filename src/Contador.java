import java.util.Scanner;
import java.util.InputMismatchException;

public class Contador {
    public static void main (String[] args) {
          Scanner terminal = new Scanner(System.in);
          System.out.print("Digite o valor inicial: ");
            int valorInicial = terminal.nextInt();
            System.out.println("Digite o Primeiro parâmetro ");
            int parametroUm = terminal.nextInt();
            System.out.println("Digite o Segundo parâmetro ");
            int parametroDois = terminal.nextInt();
    
            try {
                contar(parametroUm, parametroDois);
            } catch (Exception e) {
                System.out.println("O segundo parâmetro deve ser maior que o primeiro");
            }
    }

    static void contar(int parametroUm, int parametroDois ) throws Exception {
        if(parametroUm > parametroDois){
            throw new Exception("O segundo parâmetro deve ser maior que o primeiro");
        }
        int contagem = parametroDois - parametroUm;
        for(int i = 0; i<= contagem; i++){
            System.out.println("Contagem: " + (parametroUm + i));
        }
    }
} 
    