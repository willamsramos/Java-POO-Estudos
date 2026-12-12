package application;

import entities.Account;
import entities.BusinessAccount;

public class Program00 {
  static void main(String[] args) {

    Account acc = new Account(1001, "Alex", 0.0);
    BusinessAccount bacc = new BusinessAccount(1002, 0.0, "Maria", 500.0);

    // UPCASTING

    Account acc1 = bacc;
    Account acc2 = new BusinessAccount(1003, 0.0, "Bob", 200.0);
    Account acc3 = new Account(1004, "Rbiana", 0.0);

    // DOWNCASTING

    BusinessAccount acc4 = (BusinessAccount) acc2;
    acc4.emprestimo(100.0);

    System.out.println(acc);
    System.out.println(acc1);
    System.out.println(acc4);

    if (acc3 instanceof BusinessAccount) {
      BusinessAccount acc5 = (BusinessAccount) acc3;
      acc5.emprestimo(200.0);
      System.out.println("Emprestimo!");
    } else {
      System.out.println("acc3 não é uma BusinessAccount");
    }
  }
}
