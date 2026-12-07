
public class Aluno {

    // atributos privados
    private String name;
   private int idade;
    private int matricula;

    //Construtor
  public Aluno(String name, int idade, int matricula) { // criando um construtor
      this.name = name;
      this.idade = idade;
      this.matricula = matricula;
  }

  // Getters
    public String getName(){
      return name;
    }

     public int getIdade(){
      return idade;
     }

     public int getMatricula(){
      return matricula;
     }

   // Setters
    public void setName(String name){
      this.name = name;
    }


    public void apresentarModalidade(){
        System.out.println("Modalidade: Não definida");
    }


     public void setIdade(int idade){
      if (idade > 0 ){
          this.idade = idade;
      } else{
          System.out.println("idade inválida");
      }
     }

     public void setMatricula(int matricula){
      this.matricula = matricula;
     }




      public void apresentar(){
        /* public: permite acessar o metodo de outras classes.
        void: significa que ele não retorna um valor,
        apresentar: nome do metodo,
        (): espaço para receber parâmetros, caso necessário
         */


          System.out.println("Nome: " + name);
          System.out.println("Idade: " + idade);
          System.out.println("Matricula: " + matricula);


  }

        public void verificar(){

            if (idade >= 18){
                System.out.println("Aluno maior de idade");
            } else{
                System.out.println("Aluno menor de idade");
            }













          }

  }












