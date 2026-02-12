import model.Pessoa;

public class App {
    public static void main(String[] args) throws Exception {
        Pessoa obj = new Pessoa("123", "Maria", 34); //sempre que for criar um obj tem que colocar o "new"

        obj.setIdade(20);

        System.out.println("Nome da pessoa: "+obj.getNome());
        System.out.println("Idade da pessoa: "+obj.getIdade());
    }
}
