import java.util.Scanner;

public class produto {

    //calcula o total de vendas
    public static int totalVendas(double[] valorVenda) {
        int totalVendas = 0;

        for(int i = 0; i < 5; i++) {
            totalVendas += 1;
        }

        return totalVendas;
    }

    public static int caro(double[] valorVenda) {
        int caro = 0;

        for (int i = 1; i < valorVenda.length; i++) {
            if(valorVenda[i] > valorVenda[caro]) {
                caro = i;
            }
        }
        return caro;
    }

    public static int barato(double[] valorVenda) {
        int barato = 0;

        for(int i = 1; i < valorVenda.length; i++) {
            if(valorVenda[i] < valorVenda[barato]) {
                barato = i;  
            }
        }
        return barato;
    }

    //aplica 10% de desconto para produtos com valor de venda superior a R$ 100,00
    public static double desconto(double[] valorVenda) {
        double totalDesconto = 0.0;

        for(int i = 0; i < valorVenda.length; i++) {
            if(valorVenda[i] > 100.00) {
                double desconto = valorVenda[i] * 0.10;

                valorVenda[i] -= desconto;
                totalDesconto += desconto;
            }
        }
        return totalDesconto;//retorna o valor do desconto aplicado em todos os produtos
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String[] nomeProd = new String[5];
        double[]valorVenda = new double[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Digite o nome do "+ (i + 1) +"° produto: ");
            nomeProd[i] = sc.nextLine();

            System.out.println("Digite o valor da venda do "+ (i + 1) + "° produto");
            valorVenda[i] = sc.nextDouble();
            sc.nextLine();
            
        }


        int totalVendas = totalVendas(valorVenda);
        int caro = caro(valorVenda);
        int barato = barato(valorVenda);
        double desconto = desconto(valorVenda);

        System.out.println("===================== Relatório de vendas =====================");

        System.out.println("Total de vendas: " + totalVendas );
        System.out.println("Produto mais caro: " + nomeProd[caro] + " - R$" + valorVenda[caro]);
        System.out.println("Produto mais barato: " + nomeProd[barato] + "- R$" + valorVenda[barato]);
        System.out.println("Valor do desconto aplicado: R$" + desconto);


        sc.close();
    }
}
