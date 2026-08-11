package pacote.dao;

import jakarta.persistence.EntityManager;
import pacote.model.Aluno;

import java.util.List;

public class AlunoDao {
    private EntityManager em;

    public AlunoDao(EntityManager em) {
        this.em = em;
    }

    public void cadastrar(Aluno aluno){
        this.em.persist(aluno);
    }

    public void excluir(Aluno aluno){
        this.em.remove(aluno);

    }


    public List<Aluno> findByName(String name){
        String jpql = "SELECT a FROM Aluno a WHERE a.nome = :n";
        return em.createQuery(jpql, Aluno.class)
                .setParameter("n", name)
                .getResultList();


    }

    public List<Aluno> findByRa(String ra){
        String jpql = "SELECT a FROM Aluno a WHERE a.ra = :r";
        return em.createQuery(jpql, Aluno.class)
                .setParameter("r", ra)
                .getResultList();


    }

    public List<Aluno> findAll(){
        String jpql= "SELECT a FROM Aluno a";
        return em.createQuery(jpql,Aluno.class).getResultList();

    }

}
