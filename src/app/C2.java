package app;
public class C2 {
    private String curso;
    private int anoConclusao;

    public C2(String curso, int anoConclusao) {
        this.curso = curso;
        this.anoConclusao = anoConclusao;
    }
    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getAnoConclusao() {
        return anoConclusao;
    }

    public void setAnoConclusao(int anoConclusao) {
        this.anoConclusao = anoConclusao;
    }

    @Override
    public String toString() {
        return "Curso: " + curso + ", Ano Conclusão: " + anoConclusao;
    }
}
