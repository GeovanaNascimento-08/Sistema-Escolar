import java.sql.*;
import java.util.Scanner;

public class Login {

    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);

        System.out.println("===== Portal Aluno ===========");

        System.out.println("Nome: ");
        String name = entrada.nextLine();

        System.out.println("Senha: ");
        String senha = entrada.nextLine();

        String sql = "SELECT * FROM cadastro WHERE nome = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) { // prepara o comando

            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery(); // executeQuery roda e busca e rs guarda o resultado

            if (rs.next() && senha.equals(rs.getString("senha"))){
                System.out.println("Login Realizado!");
                System.out.println("Nome: " + rs.getString("nome"));
                System.out.println("Idade: " + rs.getInt("idade"));
                System.out.println("Matrícula: " + rs.getInt("matricula"));
                System.out.println("Modalidade: " + rs.getString("modalidade"));

            } else{
                System.out.println("Nome ou senhas incorretos!");
            }

        }  catch (SQLException e) { // catch caso o banco falhe
            System.out.println("Erro no banco: " + e.getMessage());


        }









    }

}
