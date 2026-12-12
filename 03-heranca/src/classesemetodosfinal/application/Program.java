package classesemetodosfinal.application;

import classesemetodosfinal.entities.Account;
import classesemetodosfinal.entities.BusinessAccount;
import classesemetodosfinal.entities.SavingsAccount;

public class Program {

    public static void main(String[] args) {

        Account acc1 = new Account(1001, "Alex", 1000.0);
        acc1.withdraw(200.0);
        System.out.println(acc1.getBalance());

        Account acc2 = new SavingsAccount(1000, "Milena", 300.0, 0.5);
        acc2.withdraw(200.0);
        System.out.println(acc2.getBalance());

        Account acc3 = new BusinessAccount(1003, "Bob", 1000.0, 500.0);
        acc3.withdraw(200.0);
        System.out.println(acc3.getBalance());
    }

}
