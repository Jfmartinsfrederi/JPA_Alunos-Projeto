package pacote.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Objects;


@Entity
@Table(name = "Alunos")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String ra;
    private String email;
    private BigDecimal nota1 = new BigDecimal(0);
    private BigDecimal nota2 = new BigDecimal(0);
    private BigDecimal nota3 = new BigDecimal(0);


    protected Aluno(){}

    public Aluno(String nome, String ra, String email) {
        this.nome = nome;
        this.ra = ra;
        this.email = email;
    }

    public Aluno(String nome, String ra, String email,
                 BigDecimal nota1, BigDecimal nota2, BigDecimal nota3) {
        if (isInvalidNota(nota1)){
            throw new IllegalArgumentException("Nota1 must be greather than 0 and less than 10");
        }if (isInvalidNota(nota2)){
            throw new IllegalArgumentException("Nota2 must be greather than 0 and less than 10");
        }if (isInvalidNota(nota3)){
            throw new IllegalArgumentException("Nota3 must be greather than 0 and less than 10");
        }
        this.nome = nome;
        this.ra = ra;
        this.email = email;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }


    @Override
    public String toString() {
        return """
                Aluno %d |email:%s |nome:%s |ra:%s
                Nota 1:%.2f
                Nota 2:%.2f
                Nota 3:%.2f
                """.formatted(id,email,nome,ra,nota1.doubleValue(),
                nota2.doubleValue(),
                nota3.doubleValue());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Aluno aluno = (Aluno) o;
        return Objects.equals(nome, aluno.nome) && Objects.equals(ra, aluno.ra) && Objects.equals(email, aluno.email) && Objects.equals(nota1, aluno.nota1) && Objects.equals(nota2, aluno.nota2) && Objects.equals(nota3, aluno.nota3);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, ra, email, nota1, nota2, nota3);
    }

    private static boolean isInvalidNota(BigDecimal nota) {
        return nota.compareTo(BigDecimal.ZERO) < 0
                || nota.compareTo(BigDecimal.TEN) > 0;
    }

    public BigDecimal getNota3() {
        return nota3;
    }

    public void setNota3(BigDecimal nota3) {
        if (isInvalidNota(nota3)){
            throw new IllegalArgumentException("Nota3 must be greather than 0 and less than 10");
        }
        this.nota3=nota3;
    }



    public BigDecimal getNota2() {
        return nota2;
    }

    public void setNota2(BigDecimal nota2) {
        if (isInvalidNota(nota2)){
            throw new IllegalArgumentException("Nota2 must be greather than 0 and less than 10");
        }
        this.nota2=nota2;
    }

    public BigDecimal getNota1() {
        return nota1;
    }

    public void setNota1(BigDecimal nota1) {
        if (isInvalidNota(nota1)){
            throw new IllegalArgumentException("Nota1 must be greather than 0 and less than 10");
        }
        this.nota1=nota1;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRa() {
        return ra;
    }

    public void setRa(String ra) {
        this.ra = ra;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
