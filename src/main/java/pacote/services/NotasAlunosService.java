package pacote.services;

import jakarta.persistence.EntityManager;
import pacote.dao.AlunoDao;
import pacote.model.Aluno;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class NotasAlunosService {
    private AlunoDao alunoDao;
    private EntityManager em;

    public NotasAlunosService(AlunoDao alunoDao,EntityManager em) {
        this.alunoDao = alunoDao;
        this.em=em;
    }


    public List<String> resultadoAlunos(){

        List<Aluno> alunos= alunoDao.findAll();
        List<String> stringList= new ArrayList<>();
        double media;
        String res;
        for (Aluno aluno : alunos) {
            media= (aluno.getNota1().doubleValue()+
                    aluno.getNota2().doubleValue()+
                    aluno.getNota3().doubleValue())/3;
            if (media>6){
                res="Aprovado";
                
            } else if (media>4) {
                res="Recuperação";
                
            } else {
                res="Reprovado";
            }
            String a= """
                    %s
                    Media: %.2f
                    Situação: %s
                    """.formatted(aluno,media,res);
            stringList.add(a);
                
        }

        return stringList;

    }

    public Aluno findAlunoByName(String name){
        List<Aluno> listAluno = alunoDao.findByName(name);
        if (listAluno.isEmpty()) {
            throw new NoSuchElementException("Aluno não encontrado:" + name);
        }
        return listAluno.getFirst();

    }

}
