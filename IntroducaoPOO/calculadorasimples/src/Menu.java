import java.util.Scanner;

public class Menu {
    
    //atrbutos
    double num1, num2, num3, resultado; // double e boolean são variaveis primitiva (não pode fazer muitas alterações com ela)
    String operacao;
    boolean continuar = true;

    // métodos

    public void calculadora (){
        // para usar a calculadora - biblioteca de Scanner
        Scanner sc = new Scanner(System.in); // permite a entrada de dados
        // usar um laço de repetição
        // do - while (primeiro executa depois confere se deve continuar ou não)
        do {
            
            System.out.println("\n\n===Calculadora simples===");
            System.out.println("===Escolha a operação");
            System.out.println("1. Soma com 3");
            System.out.println("2. Soma com 2");
            System.out.println("3. Subtração");
            System.out.println("4. Multiplicação");
            System.out.println("5. Divisão");
            System.out.println("6. Raiz Qadrada");
            System.out.println("7. Potencia");
            System.out.println("8. Sair");
            System.out.println("=========================");
            // le o que o usuario digitou
            operacao = sc.next();
            // escolhi a operação -> Decisão
            Calculos cl = new Calculos();
            switch (operacao) {
                case "1":
                    somaTres();
                    resultado = cl.soma3(num1, num2, num3);
                    System.out.println("O resultado é: "+ resultado);
                    break;

                case "2":
                    digiteNumeros();
                    resultado = cl.soma(num1, num2);
                    System.out.println("O resultado é: "+ resultado);
                    break;
    

                case "3":
                    digiteNumeros();
                    resultado = cl.subtracao(num1, num2);
                    System.out.println("O resultado é: "+ resultado);
                    break;

                case "4":
                    digiteNumeros();
                    resultado = cl.multiplicação(num1, num2);
                    System.out.println("O resultado é: "+ resultado);
                    break;
                    
                case "5":
                    digiteNumeros();
                        if (num1 <= 0 || num2 <= 0)
                            System.out.println("Os valores precisam ser maior ue 0! Tente novamente: ");
                        else {
                            resultado = cl.divisao(num1, num2);
                            System.out.println("O resultado é: "+ resultado);
                        }
                        break;

                case "6":
                    raizQuadrada();
                    resultado = cl.raiz(num1);
                    System.out.println("O resultado é: "+ resultado);
                    break;
                        

                case "7":
                    digitePotencia();
                        resultado = cl.potencia(num1, num2);
                    System.out.println("O resultado é: "+ resultado);
                    break;

                case "8":
                    continuar = false;
                    System.out.println("Saindo...");
                    break;            
                default:
                    System.out.println("Escolha uma opção válida");
                    break;
            }
            
        } while (continuar);
    }

    public void digiteNumeros(){
        Scanner sc = new Scanner(System.in);
         System.out.println("Informe o Nº 1");
         num1 = sc.nextDouble();// le o valor e converte em double
         System.out.println("Informe o Nº 2");
         num2 = sc.nextDouble();
    }

    public void somaTres(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o Nº 1");
         num1 = sc.nextDouble();// le o valor e converte em double
        System.out.println("Informe o Nº 2");
         num2 = sc.nextDouble();
        System.out.println("Informe o Nº 3");
         num3 = sc.nextDouble();
    }

    public void raizQuadrada(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o Nº 1 da raiz");
         num1 = sc.nextDouble();// le o valor e converte em double
    }
    
    public void digitePotencia(){
        Scanner sc = new Scanner(System.in);
         System.out.println("Informe o Nº 1");
         num1 = sc.nextDouble();// le o valor e converte em double
         System.out.println("Informe o Nº 2 (elevado)");
         num2 = sc.nextDouble();
    }
    
}
