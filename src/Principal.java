import java.util.ArrayList;
import java.sql.*;
import java.sql.SQLException;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args){
            Scanner scanner = new Scanner(System.in);

            try {
                Connection conexao = Conexao.conectar();
                System.out.println("conexão bem sucedida ");
            } catch (SQLException e) {
                System.out.println("Erro ao conectar " + e.getMessage());
            }


        //criando aluno presencial
       AlunoPresencial aluno1 = new AlunoPresencial(
           "João", 16, 1001, "Sala 05"
       );

       AlunoPresencial aluno2 = new AlunoPresencial(
          "Maria", 17, 1002, "Sala 07"
       );

       // criando aluno EAD
       AlunoEAD aluno3 = new AlunoEAD(
           "Ana", 23, 1003, "Google Classroom"
       );

       AlunoEAD aluno4 = new AlunoEAD(
           "Vitor", 20, 1004, "Google Classroom"
       );


       AlunoEAD aluno5 = new AlunoEAD(
            "Julia", 22, 1005, "Google Classroom"
       );
        // criação dos objetos


        ArrayList<Aluno> alunos = new ArrayList<>();
        /* ArrayList = Quero criar uma lista,
         Aluno = Essa lista guardará alunos,
         alunos = Nome da nossa lista,
         new ArrayList<>() = Cria a lista vazia.
         */

        alunos.add(aluno1);
        alunos.add(aluno2);
        alunos.add(aluno3);
        alunos.add(aluno4);
        alunos.add(aluno5);

        // consultando informações com GET
       // System.out.println("Nome:" + aluno1.getName());

        // modificando informações com SET
        aluno1.setIdade(16);

        //colocando idade inválida para teste
        //aluno1.setIdade(-5);


        System.out.println("Total de alunos: " + alunos.size());
        // mostra quantos alunos estão cadastrados
        System.out.println("------------");


        // o 'for' ele percorre os elementos de cada lista, um por um.
        for (Aluno aluno : alunos){

            aluno.apresentar();
            aluno.verificar();
            aluno.apresentarModalidade();

           if (aluno instanceof AlunoPresencial){ // instanceof : verifca se o objeto pertence a determianda classe
               AlunoPresencial presencial = (AlunoPresencial) aluno;
               presencial.apresentarSala();

           } else if (aluno instanceof AlunoEAD) {
               AlunoEAD ead = (AlunoEAD) aluno;
               ead.apresentarPlataforma();
          }



           System.out.println("--------------");


        }

















    }
}
