package classesemetodosfinal.entities;

// final não posso criar outra classe exemplo SavingAccountPluns não posso mexer nela.
public final class SavingsAccount extends Account{

  private Double interestRate;

  public SavingsAccount() {
    super();
  }

  public SavingsAccount(Integer number, String holder, Double balance, Double interestRate) {
    super(number, holder, balance);
    this.interestRate = interestRate;
  }

  public Double getInterestRate() {
    return interestRate;
  }

  public void setInterestRate(Double interestRate) {
    this.interestRate = interestRate;
  }

  @Override // final ele server para o método não seja auterado em outra classe Ex: Classe SavingAccountPluns.
  public final void withdraw(double amount) {
    balance -= amount;
  }

}
