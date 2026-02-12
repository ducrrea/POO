package Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Model.Aluno;
import Model.Professor;

public class CursoController {
    // classe que vai realizar a interação entre os modelos-
    //-e a interface view
    //atributos 
    private String nomeCurso;
    private Professor professor; //instanciar um obj da classe professor
    private List<Aluno> alunosList;

    //metodos
    //ctor
    //na criação do curso, deve-se passar o nome do curso e-
    //-o professor do curso
    public CursoController(String nomeCurso, Professor professor){
        this.nomeCurso = nomeCurso;
        this.professor = professor;
        this.alunosList = new ArrayList<>();//vetor de objetos Alunos
    }

    //crud
    //adicionar um aluno (Create)
    public void adicionarAluno (Aluno aluno){
        alunosList.add(aluno);
    }

    //exeibirCurso(read)
    public void inforCurso(){
        System.out.println("Nome Curso: "+nomeCurso);
        System.out.println("Professor: "+professor.getNome());
        System.out.println("========================");
        //imprimir a lista de alunos
        for (Aluno aluno : alunosList){
            System.out.println(aluno.getNome());
        }
        System.out.println("========================");
    }


    public void notaAluno(){
        Scanner sc = new Scanner(System.in);
        for (Aluno aluno : alunosList){
            System.out.println(aluno.getNome());
            System.out.println("informe 1º nota: ");
            aluno.setNota(sc.nextDouble());
        }
        System.out.println("========================");
    }

    public void statusAluno(){
        Scanner sc = new Scanner(System.in);
         System.out.println("Nome Curso: "+nomeCurso);
        System.out.println("Professor: "+professor.getNome());
       //imprimir a lista de alunos
        for (Aluno aluno : alunosList) {
            System.out.println(aluno.getNome()+" nota: "+aluno.getNota());
        }
        System.out.println("============================");
    }
    //update

    //delete

 }

  
