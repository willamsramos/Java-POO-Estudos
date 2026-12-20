package exercicio02.application;


import java.util.ArrayList;
import java.util.List;
import exercicio02.entities.Employee;
import exercicio02.entities.Manager;
import java.util.Scanner;
import java.util.Locale;
public class Program {
  public static void main(String[] args) {
   
  Locale.setDefault(Locale.US);  
  Scanner sc = new Scanner(System.in);

  List<Employee> list = new ArrayList<>();

  System.out.print("Digite o número de funcionários: ");
  int n = sc.nextInt();

  for (int i = 0; i < n; i++) {
    System.out.println("Dados do funcionário #" + (i + 1) + ":");
    System.out.print("O funcionário é gerente (s/n)? ");
    char ch = sc.next().charAt(0);
    System.out.print("Nome: ");
    sc.nextLine();
    String name = sc.nextLine();
    System.out.print("Salário base: ");
    double salarioBase = sc.nextDouble();
    if (ch == 's') {
      System.out.print("Bônus: ");
      double bonus = sc.nextDouble();
      list.add(new Manager(name, salarioBase, bonus));
    } else {
      list.add(new Employee(name, salarioBase));
      }
    }
    System.out.println();
    System.out.println("SALÁRIOS:");
    for (Employee emp : list) {
      System.out.println(emp.getNome() + " - $ " + String.format("%.2f", emp.calcularSalario()));
    }
    sc.close();
  }
}
