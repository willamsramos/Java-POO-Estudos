package exercicio02.entities;

// Enunciado
// Crie um programa que calcule o salário de diferentes tipos de funcionários de uma empresa.

// A empresa possui dois tipos de funcionários:
// - Funcionário comum: recebe apenas o salário base.
// - Gerente: recebe o salário base mais um bônus.

public class Employee {

  private String nome;
  private Double salarioBase;

  public Employee(String nome, Double salarioBase) {
    this.nome = nome;
    this.salarioBase = salarioBase;
  }

  public Employee() {
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public Double getSalarioBase() {
    return salarioBase;
  }

  public void setSalarioBase(Double salarioBase) {
    this.salarioBase = salarioBase;
  }

  public double calcularSalario() {
    return salarioBase;
  }

}
