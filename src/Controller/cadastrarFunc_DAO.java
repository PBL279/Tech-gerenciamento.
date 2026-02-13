package Controller;

import Model.Conecta_DB;

import static View.Cadastrar_GUI.cpf_login_txt1;
import static View.Cadastrar_GUI.email1_txt;
import static View.Cadastrar_GUI.nome_login_txt;
import static View.Cadastrar_GUI.senha1_txt;

import View.Login_GUI;
import static View.Login_GUI.email_txt;
import static View.Login_GUI.senha_txt;
import View.Menu_GUI;
import java.sql.*;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class cadastrarFunc_DAO {
    public static String login = "admin";
    public static String senha="admin2025";
    public static String login2 = "func@gmail.com";
    public static String senha2 ="func1234";
 
    
    
    // Método para cadastrar novo funcionário
    public static void cadastrarFuncionario(String nome, String cpf, String cargo, String usuario, String senha) {
            
        String sql = "INSERT INTO funcionario (nome_completo, cpf, cargo, usuario, senha, ativo) VALUES (?, ?, ?, ?, ?, TRUE)";
        
        try (Connection con = Conecta_DB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            
            stmt.setString(1, nome);
            stmt.setString(2, cpf);
            stmt.setString(3, cargo);
            stmt.setString(4, usuario);
            stmt.setString(5, senha);
            
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Funcionário cadastrado com sucesso!");
            
            
            
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(null, "Usuário ou CPF já cadastrados!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar funcionário: " + e.getMessage());
            e.printStackTrace();
        }
    }
    //fim
    
    public static void cadastrar(View.Cadastrar_GUI tela) {
    String nome = tela.nome_login_txt.getText().trim();
    String cpf = tela.cpf_login_txt1.getText().trim();
   String cargo = tela.cargo_cbx.getSelectedItem().toString();
    String usuario = tela.email1_txt.getText().trim();
    String senha = tela.senha1_txt.getText().trim();
    
    

    if (nome.isEmpty() || cpf.isEmpty() || usuario.isEmpty() || senha.isEmpty() ) {
        JOptionPane.showMessageDialog(tela, "Preencha todos os campos obrigatórios!");
        return;
    }

    cadastrarFuncionario(nome, cpf, cargo, usuario, senha);
    JOptionPane.showMessageDialog(null,"Usuario cadastrado com sucesso!");
}

    
    
    
   
    //validar login
  public static void validarLogin(JFrame telaLogin) {
    String usuario = email_txt.getText().trim();
    String senhaDigitada = senha_txt.getText().trim();

    if (usuario.isEmpty() || senhaDigitada.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
        return;
    }

    // =============================
    // 1. LOGIN FIXO DO ADMIN
    // =============================
    if (usuario.equalsIgnoreCase("admin") && senhaDigitada.equals("admin2025")) {
        JOptionPane.showMessageDialog(null, "Bem-vindo, Administrador!");
        Menu_GUI menu = new Menu_GUI();

        // Admin pode ver tudo
        menu.CAD_FUNC_BTN.setVisible(true);
        menu.REL_BTN1.setVisible(true);
        menu.REL_BTN2.setVisible(true);

        menu.setVisible(true);
        telaLogin.dispose();
        return;
    }else if(usuario.equalsIgnoreCase("func@gmail.com") && senhaDigitada.equals("func1234")){
        JOptionPane.showMessageDialog(null, "Bem-vindo, a Tech!");
        Menu_GUI menu = new Menu_GUI();

        // Admin pode ver tudo
        menu.CAD_FUNC_BTN.setVisible(false);
        menu.REL_BTN1.setVisible(false);
        menu.REL_BTN2.setVisible(false);

        menu.setVisible(true);
        telaLogin.dispose();
        return;
    }

    // =============================
    // 2. LOGIN DE FUNCIONÁRIOS DO BANCO
    // =============================
    String sql = "SELECT nome_completo, cargo FROM funcionario WHERE usuario = ? AND senha = ? AND ativo = TRUE";

    try (Connection con = Conecta_DB.conectar();
         PreparedStatement stmt = con.prepareStatement(sql)) {

        stmt.setString(1, usuario);
        stmt.setString(2, senhaDigitada);

        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                String nome = rs.getString("nome_completo");
                String cargo = rs.getString("cargo");

                JOptionPane.showMessageDialog(null, "Bem-vindo, " + nome + "!");

                Menu_GUI menu = new Menu_GUI();

                // Se não for administrador, esconder os botões
                if (!cargo.equalsIgnoreCase("Administrador")) {
                    menu.CAD_FUNC_BTN.setVisible(false);
                    menu.REL_BTN1.setVisible(false);
                }

                menu.setVisible(true);
                telaLogin.dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Usuário ou senha incorretos!");
            }
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao conectar: " + e.getMessage());
        e.printStackTrace();
    }
}



    // Método para desativar um funcionário (exclusão lógica)
    public static void desativarFuncionario(int idFuncionario) {
        String sql = "UPDATE funcionario SET ativo = FALSE WHERE id_funcionario = ?";
        
        try (Connection con = Conecta_DB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            
            stmt.setInt(1, idFuncionario);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Funcionário desativado com sucesso.");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao desativar funcionário: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    
}
