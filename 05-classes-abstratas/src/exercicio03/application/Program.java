
package exercicio03.application;

import exercicio03.entities.Company;
import exercicio03.entities.Individual;
import exercicio03.entities.TaxPayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // Lista que aceita objetos Individual e Company
        List<TaxPayer> list = new ArrayList<>();

        // Quantidade de contribuintes que serão cadastrados
        System.out.print("Enter the number of tax payers: ");
        int n = sc.nextInt();

        // Cadastro dos contribuintes
        for (int i = 1; i <= n; i++) {

            System.out.println("Tax payer #" + i + " data:");
            System.out.print("Individual or company (i/c)? ");
            char type = sc.next().charAt(0);

            // Dados comuns aos dois tipos de contribuintes
            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();

            System.out.print("Annual income: ");
            double income = sc.nextDouble();

            // Pessoa física
            if (type == 'i') {
                System.out.print("Health expenditures: ");
                double healthExpenditures = sc.nextDouble();

                // Instancia e adiciona uma pessoa física à lista
                list.add(new Individual(name, income, healthExpenditures));
            }

            // Pessoa jurídica
            else if (type == 'c') {
                System.out.print("Number of employees: ");
                int numberOfEmployees = sc.nextInt();

                // Instancia e adiciona uma pessoa jurídica à lista
                list.add(new Company(name, income, numberOfEmployees));
            }
        }

        // Acumulador do total de impostos
        double sum = 0.0;

        System.out.println();
        System.out.println("TAXES PAID:");

        // Percorre todos os contribuintes cadastrados
        for (TaxPayer tp : list) {

            // Polimorfismo: executa o método tax() da classe do objeto
            double tax = tp.tax();

            // Exibe o nome e o imposto individual
            System.out.printf("%s: $ %.2f%n", tp.getName(), tax);

            // Acumula o imposto de cada contribuinte
            sum += tax;
        }

        // Exibe o total de impostos arrecadados
        System.out.println();
        System.out.printf("TOTAL TAXES: $ %.2f%n", sum);

        sc.close();
    }
}
