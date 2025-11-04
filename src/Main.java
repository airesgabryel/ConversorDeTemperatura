import java.sql.SQLOutput;

/* Escreva um programa que converta uma temperatura em graus
Celsius para Fahrenheit.
Utilize variáveis para representar os valores das temperaturas
 e imprima no console o valor convertido de Celsius para Fahrenheit.

Dica: A fórmula para converter temperaturas de graus Celsius para Fahrenheit é:
(temperatura * 1.8) + 32.

Depois de finalizar, testar e conferir que seu programa foi executado com sucesso,
crie uma variável inteira para exibir a temperatura em Fahrenheit sem casas decimais.
Lembre-se que provavelmente você precisará fazer um casting de valores. */
void main() {

    Scanner scanner = new Scanner(System.in);
    System.out.println("""
            Bem vindo ao conversor de temperaturas!\n
            \n
            Celsius para Fahrenheit - 1\n
            Fahrenheit para Celsius - 2\n\n
            Qual conversão gostaria?: """);
    int opcao = scanner.nextInt();

    switch (opcao){
        case 1:
            System.out.println("Convertendo °C para °F...\n");
            System.out.println("Entre com o °C... ");
            double var = scanner.nextDouble();
            double temperatura = (var * 1.8 ) + 32;
            System.out.println(temperatura + " °F");
            break;

        case 2:
            System.out.printf("Convertendo °F para °C...\n");
            System.out.println("Entre com o °F... ");
            var = scanner.nextDouble();
            temperatura = (var - 32 ) * 5/9;
            System.out.println(temperatura + " °C");
            break;

        default:
            System.out.println("Opção inválida!");
    }




}
