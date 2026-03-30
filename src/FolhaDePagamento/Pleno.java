package FolhaDePagamento;

public class Pleno extends Desenvolvedor {

    public Pleno(String nome, String linguagem, float salarioBase) {
        super(nome, linguagem, salarioBase);
    }

    @Override
    public void codar() {
        System.out.println("Pleno codando com autonomia");
    }

    @Override
    public float calcularBonus() {
        return this.salarioBase * 0.15f;
    }
}
