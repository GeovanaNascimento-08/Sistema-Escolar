

public class AlunoEAD extends Aluno {

    private String plataforma;

    public AlunoEAD(String name, int idade, int matricula, String plataforma){

        super (name, idade, matricula); // super: chama o construtor da classe pai

        this.plataforma = plataforma;

    }

    @Override // sobrescreve um metodo herdado
    public void apresentarModalidade(){
        System.out.println("Modalidade: Ensino a distância");
    }


    public void apresentarPlataforma(){
        System.out.println("Plataforma:" + plataforma);
    }




}

