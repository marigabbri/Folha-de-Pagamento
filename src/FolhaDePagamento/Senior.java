package FolhaDePagamento;

public class Senior extends Desenvolvedor {

    public Senior(String nome, String linguagem, float salarioBase) {
        super(nome, linguagem, salarioBase);
    }

    @Override
    public void codar() {
        System.out.println("Senior codando e arquitetando soluções");
    }

    @Override
    public float calcularBonus() {
        return this.salarioBase * 0.20f;
    }
}
