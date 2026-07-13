package numeroNomeDoUsuario;

import java.util.Scanner;

public class NumeroNome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Olá! Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Digite um número positivo: ");
        int n = sc.nextInt();
        while(n<=0){
            System.out.println("número invalido");
            System.out.println("Digite um número positivo: ");
            n = sc.nextInt();
        }
        System.out.println("Contagem crescente (de zero até seu número):");;
        for(int i=0; i<n; i++){
            System.out.print(i + "-");
        }
        System.out.print(n + "\n");

        System.out.println("Contagem decrescente (de seu número até zero):");;
        for(int i=n; i>0; i--){
            System.out.print(i + "-");
        }
        System.out.print(0 + "\n");

        if(nome.length()>6){
            System.out.printf("Seu nome %d vezes:\n",n);
            for(int i=0; i<n; i++){
                System.out.println(nome);
            }
        } else{
            System.out.println("Seu nome: " + nome);
        }
        sc.close();
    }
}
