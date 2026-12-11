package application;

import entities.Account;
import entities.BusinessAccount;
import entities.SavingsAccount;

public class Program05 {

  public static void main(String[] args) {

    Account account = new Account(1001, 1000.0, "Alex");
    BusinessAccount businessAccount = new BusinessAccount(1002, 1000.0, "Maria", 500.0);
    SavingsAccount savingsAccount = new SavingsAccount(1003, 1000.0, "Bob", 0.01);

    account.depositar(100.0);
    account.sacar(50.0);
    businessAccount.emprestimo(200.0);
    savingsAccount.atualizarSaldo();

    Account[] accounts = {account, businessAccount, savingsAccount};
    for (Account currentAccount : accounts) {
      System.out.printf(
              "Conta %d | Titular: %s | Saldo: %.2f%n",
              currentAccount.getNumero(),
              currentAccount.getTitular(),
              currentAccount.getSaldo());
    }
  }
}
