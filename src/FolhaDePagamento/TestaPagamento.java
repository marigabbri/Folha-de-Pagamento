package FolhaDePagamento;

public class TestaPagamento {
    public static void main(String[] args) {

        Desenvolvedor[] devs = new Desenvolvedor[4];

        devs[0] = new Junior("Ana", "Java", 3000);
        devs[1] = new Pleno("Carlos", "Python", 5000);
        devs[2] = new Senior("Marina", "C#", 8000);
        devs[3] = new Desenvolvedor("João", "JavaScript", 4000);

        for (Desenvolvedor d : devs) {
            d.codar();
            System.out.println("Bônus: " + d.calcularBonus());
            System.out.println(d.toString());
            System.out.println("-------------------------");
        }
    }
}
