package exercicio02.entities;

public class Manager extends Employee {

  private Double bonus;

  public Manager(String nome, Double salarioBase, Double bonus) {
    super(nome, salarioBase);
    this.bonus = bonus;
  }
  
  public Double getBonus() {
    return bonus;
  }

  public void setBonus(Double bonus) {
    this.bonus = bonus;
  }

  @Override
  public double calcularSalario() {
    return super.calcularSalario() + bonus;
  }
}
