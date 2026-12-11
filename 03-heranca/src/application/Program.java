package application;

import entities.BusinessAccount;

public class Program {
  static void main(String[] args) {

    BusinessAccount businessAccount = new BusinessAccount(1001, 0.0, "João", 500.0);

    System.out.println(businessAccount.getLimiteDeEmprestimo());

  }

}
