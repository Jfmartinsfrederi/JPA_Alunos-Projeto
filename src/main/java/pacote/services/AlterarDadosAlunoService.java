package pacote.services;

import jakarta.persistence.EntityManager;
import pacote.dao.AlunoDao;
import pacote.model.Aluno;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

public class AlterarDadosAlunoService {
    private AlunoDao alunoDao;
    private EntityManager em;

    public AlterarDadosAlunoService(AlunoDao alunoDao,EntityManager em) {
        this.alunoDao = alunoDao;
        this.em=em;
    }

    public void alterarNome(String name, String novoNome){

        em.getTransaction().begin();
        List<Aluno> listAluno= alunoDao.findByName(name);
        if (listAluno.isEmpty()) {
            throw new NoSuchElementException("Aluno não encontrado:" + name);
        }
        Aluno aluno= listAluno.getFirst();
        aluno.setNome(novoNome);
        em.getTransaction().commit();

    }

    public void alterarRa(String name, String novoRa){

        em.getTransaction().begin();
        List<Aluno> listAluno= alunoDao.findByName(name);
        if (listAluno.isEmpty()) {
            throw new NoSuchElementException("Aluno não encontrado:" + name);
        }
        Aluno aluno= listAluno.getFirst();
        aluno.setRa(novoRa);
        em.getTransaction().commit();

    }

    public void alterarEmail(String name,String novoEmail){

        em.getTransaction().begin();
        List<Aluno> listAluno = alunoDao.findByName(name);
        if (listAluno.isEmpty()) {
            throw new NoSuchElementException("Aluno não encontrado:" + name);
        }
        Aluno aluno= listAluno.getFirst();
        aluno.setEmail(novoEmail);
        em.getTransaction().commit();

    }
    public void alterarNota1(String name,String novaNota1){

        em.getTransaction().begin();
        List<Aluno> listAluno = alunoDao.findByName(name);
        if (listAluno.isEmpty()) {
            throw new NoSuchElementException("Aluno não encontrado:" + name);
        }
        Aluno aluno= listAluno.getFirst();
        aluno.setNota1(new BigDecimal(novaNota1));
        em.getTransaction().commit();

    }
    public void alterarNota2(String name, String novaNota2){

        em.getTransaction().begin();
        List<Aluno> listAluno = alunoDao.findByName(name);
        if (listAluno.isEmpty()) {
            throw new NoSuchElementException("Aluno não encontrado:" + name);
        }
        Aluno aluno= listAluno.getFirst();
        aluno.setNota1(new BigDecimal(novaNota2));
        em.getTransaction().commit();

    }

    public void alterarNota3(String name,String novaNota3){

        em.getTransaction().begin();
        List<Aluno> listAluno = alunoDao.findByName(name);
        if (listAluno.isEmpty()) {
            throw new NoSuchElementException("Aluno não encontrado:" + name);
        }
        Aluno aluno= listAluno.getFirst();
        aluno.setNota1(new BigDecimal(novaNota3));
        em.getTransaction().commit();

    }

}
