package FolhaDePagamento;

public class Junior extends Desenvolvedor {

    public Junior(String nome, String linguagem, float salarioBase) {
        super(nome, linguagem, salarioBase);
    }

    @Override
    public void codar() {
        System.out.println("Junior codando com supervisão");
    }

    @Override
    public float calcularBonus() {
        return this.salarioBase * 0.10f;
    }
}
