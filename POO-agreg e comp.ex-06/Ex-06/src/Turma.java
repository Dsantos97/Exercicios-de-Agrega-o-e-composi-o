public class Turma {
    private Professor p;
    private String codigo;
    
    public Turma(String codigo) {
        this.codigo = codigo;
    }

    public void setProfessor(Professor p) {
        this.p = p;
    }

    public void resumo () {
        System.out.println("O código da turma e "+this.codigo);
        if (this.p != null){
            System.out.println("O nome do professor é " + this.p.getNome());
        } else {
            System.out.println("Nome do professor não atributo!");
        }
    }

    
}
