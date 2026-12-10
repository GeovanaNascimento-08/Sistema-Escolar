

public class AlunoPresencial extends Aluno {
    /* extends Aluno: significa que estamos herdando da classe aluno.
    private String sala: é um atributo exclusivo do aluno presencial
    this.name = sala: armazena a sala do aluno presencial
     */

    private String sala;

    public AlunoPresencial(String name, int idade, int matricula, String sala){


       super(name, idade, matricula);

       this.sala = sala;
    }


        public void apresentarSala(){
            System.out.println("Sala:" + sala);
        }

    @Override
    public void apresentarModalidade(){
        System.out.println("Modalidade: Presencial");
    }



}
