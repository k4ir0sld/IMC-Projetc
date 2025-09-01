import java.util.Scanner;

public class Imc {

    int peso;

    // Altura será inserida em cms.
    // Ex. 185 cm é equivalente a 1,85 m.

    int altura;
    double imc;
    String nome;

    public void obterDados(){
        Scanner leitorInt = new Scanner(System.in);
        Scanner leitorString = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        nome = leitorString.nextLine();

        System.out.print("Digite o seu peso: ");
        peso = leitorInt.nextInt();

        System.out.print("Digite a sua altura em cm: ");
        altura = leitorInt.nextInt();

        exibirResultados();

    }

    public void calcularImc(){
        double alturaEmMetros = altura / 100.0;
        imc = peso / (alturaEmMetros * alturaEmMetros);

    }

    public void exibirResultados(){
        calcularImc();
        System.out.println("___________________________");
        System.out.println("NOME: " + nome);
        System.out.println("PESO: " + peso);
        System.out.println("ALTURA: " + altura);
        System.out.println("IMC: " + imc);
        System.out.println("___________________________");

    }

}
