package Exercicio03;

public class Funcionario {
    private String nome;
    private double salario;
    private Departamento departamento;

    @Override
    public String toString() {
        return "Funcionario{" +
                "nome='" + nome + '\'' +
                ", salario=" + salario +
                ", departamento=" + departamento +
                '}';
    }
}
