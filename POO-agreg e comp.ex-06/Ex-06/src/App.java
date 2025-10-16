public class App {
    public static void main(String[] args) throws Exception {
        Professor p1 = new Professor("Samara");

        Turma a1 = new Turma("1776");

        a1.setProfessor(p1);

        System.out.println("Sistema atualizado! ");

        a1.resumo();
    }
}
