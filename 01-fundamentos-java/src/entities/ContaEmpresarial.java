package entities;

// Versão em português de BusinessAccount, mantida para estudo
public class ContaEmpresarial extends Account {

  private Double limiteDeEmprestimo;

  public ContaEmpresarial() {
    super();
  }

  public ContaEmpresarial(Integer numero, Double depositoInicial,
                          String titular, Double limiteDeEmprestimo) {
    super(numero, titular, depositoInicial);
    this.limiteDeEmprestimo = limiteDeEmprestimo;
  }

  public Double getLimiteDeEmprestimo() {
    return limiteDeEmprestimo;
  }

  public void setLimiteDeEmprestimo(Double limiteDeEmprestimo) {
    this.limiteDeEmprestimo = limiteDeEmprestimo;
  }

  public void emprestimo(Double quantidade) {
    if (quantidade <= limiteDeEmprestimo) {
      deposito(quantidade - 10.0);
    }
  }
}