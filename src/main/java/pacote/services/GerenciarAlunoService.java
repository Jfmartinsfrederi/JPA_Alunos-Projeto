package pacote.services;

import jakarta.persistence.EntityManager;
import pacote.dao.AlunoDao;
import pacote.model.Aluno;

import java.util.List;
import java.util.NoSuchElementException;

public class GerenciarAlunoService {
    private AlunoDao alunoDao;
    private EntityManager em;

    public GerenciarAlunoService(AlunoDao alunoDao, EntityManager em) {
        this.alunoDao = alunoDao;
        this.em=em;
    }

    public void cadastrarAluno(Aluno aluno){

        em.getTransaction().begin();
        alunoDao.cadastrar(aluno);
        em.getTransaction().commit();



    }

    public void excluirAlunoByName(String name){


        try {

            em.getTransaction().begin();

            List<Aluno> listAluno = alunoDao.findByName(name);

            if (listAluno.isEmpty()) {
                throw new NoSuchElementException(
                        "Aluno não encontrado: " + name
                );
            }

            Aluno aluno = listAluno.getFirst();

            alunoDao.excluir(aluno);

            em.getTransaction().commit();

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;
        }

    }

    // Criei para testes
    public void excluirAlunoByRa(String ra){

        em.getTransaction().begin();
        List<Aluno> listAluno = alunoDao.findByRa(ra);
        if (listAluno.isEmpty()) {
            throw new NoSuchElementException("Aluno não encontrado:" + ra);
        }
        Aluno aluno= listAluno.getFirst();
        alunoDao.excluir(aluno);
        em.getTransaction().commit();


    }


}
