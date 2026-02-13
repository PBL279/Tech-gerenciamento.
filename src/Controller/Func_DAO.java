
package Controller;


import static View.Cad_Veiculo_GUI.Valor_txt;
import static View.Cad_Veiculo_GUI.acesso_cbx1;
import static View.Cad_Veiculo_GUI.cor_txt3;
import static View.Cad_Veiculo_GUI.data_txt3;
import static View.Cad_Veiculo_GUI.doc_txt3;
import static View.Cad_Veiculo_GUI.empresa_txt3;
import static View.Cad_Veiculo_GUI.entrada_txt3;
import static View.Cad_Veiculo_GUI.imagem;
import static View.Cad_Veiculo_GUI.modelo_txt2;
import static View.Cad_Veiculo_GUI.nome_txt3;
import static View.Cad_Veiculo_GUI.placa_txt;
import View.Cad_Visitates_GUI;
import static View.Cad_Visitates_GUI.data_txt1;
import static View.Cad_Visitates_GUI.doc_txt1;
import static View.Cad_Visitates_GUI.empresa_txt1;
import static View.Cad_Visitates_GUI.entrada_txt1;
import static View.Cad_Visitates_GUI.motivo_txt;
import static View.Cad_Visitates_GUI.nome_txt1;
import View.Visitantes_GUI;

import static View.Visitantes_GUI.data_txt2;
import static View.Visitantes_GUI.doc_txt2;
import static View.Visitantes_GUI.empresa_txt2;
import static View.Visitantes_GUI.entrada_txt2;
import static View.Visitantes_GUI.nome_txt2;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import static View.Cad_Veiculo_GUI.status_cbx;
import static View.Cad_Visitates_GUI.panelImage2;
import static View.Estacionamento_GUI.data_txt5;
import static View.Estacionamento_GUI.entrada_txt5;
import static View.Saida_GUI.data_txt4;
import static View.Saida_GUI.doc_txt4;
import static View.Saida_GUI.empresa_txt4;
import static View.Saida_GUI.entrada_txt4;
import static View.Saida_GUI.nome_txt4;

import static View.Saida_GUI.placa_txt4;
import static View.Saida_GUI.saida_txt4;
import static View.Saida_GUI.status_txt4;

import static View.Visitantes_GUI.codigo_txt;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.ImageIcon;
import java.awt.Image;
import javax.swing.JOptionPane;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.Timestamp;


public class Func_DAO {
  static int cod;
  static String nom;
  static String cpf;
  static String empresa;
  static String data;
  static String hora;
  static String motivo;
  static String placa;
  static String modelo;
  static String cor_veiculo;
  static String acesso;
  static String valor;
  static String status;
  static String image;
  static String horario_saida;
       
  static String url = "jdbc:mysql://localhost:3307/banco_central"; // enderço do BD
  static String username = "root";        //nome de um usuário de seu BD
  static String password = "";  // senha do BD

  //incio data e hora
  public static void atualizarData(){
   Date dataHoraAtual = new Date();
   String dataFormatada = new SimpleDateFormat("YYYY/MM/dd").format(dataHoraAtual);
   data_txt1.setText(dataFormatada);     
  }
  public static void atualizarHora(){
      LocalTime horaAtual = LocalTime.now();
      String horaFormatada = horaAtual.toString().substring(0, 8);
      entrada_txt1.setText(horaFormatada);
  }
//fim
   //incio data e hora
  public static void atualizarData2(){
   Date dataHoraAtual = new Date();
   String dataFormatada = new SimpleDateFormat("YYYY/MM/dd").format(dataHoraAtual);
   data_txt2.setText(dataFormatada);     
  }
  public static void atualizarHora2(){
      LocalTime horaAtual = LocalTime.now();
      String horaFormatada = horaAtual.toString().substring(0, 8);
      entrada_txt2.setText(horaFormatada);
  }
//fim
  //incio data e hora
  public static void atualizarData3(){
   Date dataHoraAtual = new Date();
   String dataFormatada = new SimpleDateFormat("YYYY/MM/dd").format(dataHoraAtual);
   data_txt5.setText(dataFormatada);     
  }
  public static void atualizarHora3(){
      LocalTime horaAtual = LocalTime.now();
      String horaFormatada = horaAtual.toString().substring(0, 8);
      entrada_txt5.setText(horaFormatada);
  }
//fim
  //incio data e hora
  public static void atualizarData4(){
   Date dataHoraAtual = new Date();
   String dataFormatada = new SimpleDateFormat("YYYY/MM/dd").format(dataHoraAtual);
   data_txt3.setText(dataFormatada);     
  }
  public static void atualizarHora4(){
      LocalTime horaAtual = LocalTime.now();
      String horaFormatada = horaAtual.toString().substring(0, 8);
      entrada_txt3.setText(horaFormatada);
  }
//fim
  //incio data e hora
  public static void atualizarData5(){
   Date dataHoraAtual = new Date();
   String dataFormatada = new SimpleDateFormat("YYYY/MM/dd").format(dataHoraAtual);
   data_txt4.setText(dataFormatada);     
  }
  public static void atualizarHora5(){
      LocalTime horaAtual = LocalTime.now();
      String horaFormatada = horaAtual.toString().substring(0, 8);
      entrada_txt4.setText(horaFormatada);
  }
//fim
  
  

public static void cadastrar_visitantes() {
    String nom = nome_txt1.getText();
    String cpf = doc_txt1.getText();
    String empresa = empresa_txt1.getText();
    String data = data_txt1.getText();
    String hora = entrada_txt1.getText();
    String motivo = motivo_txt.getText();
    
    // SQL CORRIGIDO (como falamos antes)
    String sql = "INSERT INTO visitante (nome, cpf, empresa, data_entrada, hora_entrada, motivo_visita) "
               + "VALUES (?, ?, ?, ?, ?, ?)";

    // ✅ AQUI ESTÁ A MUDANÇA MÁGICA!
    // 1. Pegamos a conexão DIRETAMENTE do seu Conecta_DB
    // 2. Usamos o "try-with-resources" para fechar tudo sozinho
    
    try (Connection con = Model.Conecta_DB.conectar(); // <-- USA O SEU MÉTODO!
         PreparedStatement inserir = con.prepareStatement(sql)) {

        // 2. Passa os valores de forma SEGURA
        inserir.setString(1, nom);
        inserir.setString(2, cpf);
        inserir.setString(3, empresa);
        inserir.setString(4, data);
        inserir.setString(5, hora);
        inserir.setString(6, motivo);

        // 3. Executa
        inserir.executeUpdate(); 

        JOptionPane.showMessageDialog(null, "Visitante cadastrado com sucesso!", "Sucesso", -1);
        limpar2(); 

    } catch (SQLException ex) {
        // O erro do driver (se ainda existir) vai aparecer aqui
        JOptionPane.showMessageDialog(null, "Erro ao salvar o visitante: " + ex.getMessage(), "ERRO SQL!", 0);
        ex.printStackTrace(); 
    }
    
}
    
    
    
public static void consultar_visitante() {
    // 1. Pegar o nome a ser buscado
    String cpf = doc_txt2.getText();
    if (cpf.trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Digite um nome para consultar.", "Atenção", 0);
        return;
    }

    // 2. SQL de CONSULTA (SELECT) com o placeholder '?'
    //    É uma boa ideia também buscar o ID, para usar nos botões de alterar/excluir.
    String sql = "SELECT id_visitante, cpf, empresa, motivo_visita FROM visitante WHERE cpf = ?";

    // 3. Try-with-resources (para Connection e PreparedStatement)
    try (Connection con = DriverManager.getConnection(url, username, password);
         PreparedStatement ps = con.prepareStatement(sql)) {


        ps.setString(1, cpf);

       
        try (ResultSet rs = ps.executeQuery()) {

           
            if (rs.next()) {
                // Pega os dados do resultado
                int id = rs.getInt("id_visitante");
                String documento = rs.getString("cpf");
                String empresa = rs.getString("empresa");
                String motivo = rs.getString("motivo_visita"); // Corrigido: o nome da coluna no seu SQL

                // Preenche os campos da tela
               
                doc_txt2.setText(documento);
                empresa_txt2.setText(empresa);
                motivo_txt.setText(motivo);
                
                
                if (codigo_txt != null) {
                    codigo_txt.setText(String.valueOf(id));
                }

            } else {
                // Se o 'if' for falso, significa que não encontrou ninguém com esse nome
                JOptionPane.showMessageDialog(null, "Visitante não cadastrado.", "Resultado", -1);
            }
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao consultar o visitante: " + ex.getMessage(), "ERRO SQL!", 0);
        ex.printStackTrace();
    }
    
}
//fim
    
    
    // Inicio
public static void alterar_visitante() {
   
    String idStr = codigo_txt.getText(); 
    String nom = nome_txt2.getText();
    String cpf = doc_txt2.getText();
    String empresa = empresa_txt2.getText();
    
    String sql = "UPDATE visitante SET nome = ?, cpf = ?, empresa = ? "
               + "WHERE id_visitante = ?";

    // 3. Try-with-resources
    try (Connection con = DriverManager.getConnection(url, username, password);
         PreparedStatement ps = con.prepareStatement(sql)) {

        // 4. Passar os valores na ordem correta
        ps.setString(1, nom);
        ps.setString(2, cpf);
        ps.setString(3, empresa);
        
        // O ID (do WHERE) é o último '?'
        ps.setInt(4, Integer.parseInt(idStr)); 

        // 5. Executar o update
        int linhasAfetadas = ps.executeUpdate();

        if (linhasAfetadas > 0) {
            JOptionPane.showMessageDialog(null, "Visitante alterado com sucesso!");
        } else {
            // Isso acontece se o ID não foi encontrado
            JOptionPane.showMessageDialog(null, "Nenhum visitante encontrado com o código " + idStr, "Atenção", 0);
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao alterar visitante: " + ex.getMessage(), "ERRO SQL!", 0);
        ex.printStackTrace();
    } catch (NumberFormatException e) {
        
        JOptionPane.showMessageDialog(null, "O código do visitante é inválido.", "ERRO", 0);
    }
}
    
    
    
public static void excluir() {
   
    String idStr = codigo_txt.getText();
    if (idStr.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Digite um código para excluir.", "Atenção", 0);
        return;
    }

    
    int resposta = JOptionPane.showConfirmDialog(null, 
        "Tem certeza que deseja excluir o visitante Cód: " + idStr + "?", 
        "Confirmar Exclusão", 
        JOptionPane.YES_NO_OPTION, 
        JOptionPane.WARNING_MESSAGE);

    // Se o usuário clicou em "NÃO" (ou fechou a janela), o método para aqui.
    if (resposta != JOptionPane.YES_OPTION) {
        return; 
    }

    // 3. SQL de DELETE
    String sql = "DELETE FROM visitante WHERE id_visitante = ?";

    // 4. Try-with-resources
    try (Connection con = DriverManager.getConnection(url, username, password);
         PreparedStatement ps = con.prepareStatement(sql)) {

        // 5. Passar o ID
        ps.setInt(1, Integer.parseInt(idStr));

        // 6. Executar o delete
        int linhasAfetadas = ps.executeUpdate();

        if (linhasAfetadas > 0) {
            JOptionPane.showMessageDialog(null, "Visitante excluído com sucesso!");
            codigo_txt.setText(""); // Limpa o campo
        } else {
            JOptionPane.showMessageDialog(null, "Nenhum visitante encontrado com o código " + idStr, "Atenção", 0);
        }

    } catch (SQLException ex) {
        // Erro comum aqui é tentar excluir um visitante que tem um 'veiculo' ou 'saida' ligado a ele
        JOptionPane.showMessageDialog(null, "Erro ao excluir: " + ex.getMessage(), "ERRO SQL!", 0);
        ex.printStackTrace();
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "O código do visitante é inválido.", "ERRO", 0);
    }
}
   //fim

  
  
public static void cadastrar_veiculo() {
    // 1. Pegar os dados da tela (GUI)
    String nom = nome_txt3.getText();
    String cpf = doc_txt3.getText();
    String empresa = empresa_txt3.getText();
    String data = data_txt3.getText();
    String hora = entrada_txt3.getText();
    String placa = placa_txt.getText();
    String modelo = modelo_txt2.getText();
    String cor_veiculo = cor_txt3.getText();
    String acesso = acesso_cbx1.getSelectedItem().toString();
    String valorStr = Valor_txt.getText(); // Pegar como String
    String status = status_cbx.getSelectedItem().toString();
    
    
    String foto_path = "C:/fotos/veiculo_default.png"; // Pegue da sua GUI se tiver

    // 2. SQL Correto (tabela 'veiculo' e colunas certas)
    String sql = "INSERT INTO veiculo (nome, cpf, empresa, data_entrada, hora_entrada, "
               + "placa, modelo, cor, tipo_acesso, valor, status, caminho_foto) "
               + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    // 3. Try-with-resources 
    try (Connection con = DriverManager.getConnection(url, username, password);
         PreparedStatement inserir = con.prepareStatement(sql)) {

        // 4. Passar os valores de forma SEGURA
        inserir.setString(1, nom);
        inserir.setString(2, cpf);
        inserir.setString(3, empresa);
        inserir.setString(4, data);
        inserir.setString(5, hora);
        inserir.setString(6, placa);
        inserir.setString(7, modelo);
        inserir.setString(8, cor_veiculo);
        inserir.setString(9, acesso);
        
        // Tratar a conversão do Valor (de String para Double)
        try {
            inserir.setDouble(10, Double.parseDouble(valorStr));
        } catch (NumberFormatException e) {
            inserir.setDouble(10, 0.0); // Valor padrão se estiver vazio/errado
        }
        
        inserir.setString(11, status);
        inserir.setString(12, foto_path);

        // 5. Executar
        inserir.executeUpdate(); 

        JOptionPane.showMessageDialog(null, "Veículo cadastrado com sucesso!", "Sucesso", -1);
        limpar(); // Limpa os campos da tela de veículo

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao salvar o veículo: " + ex.getMessage(), "ERRO SQL!", 0);
        ex.printStackTrace();
    }
}
//fim
    
    
   
public static void consultar_veiculo() {
    
    String palca = placa_txt.getText(); // ou do campo que você usa para busca
    if (placa.trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Digite um nome para consultar.", "Atenção", 0);
        return;
    }

    // 2. SQL Corrigido (buscando colunas de 'veiculo')
    String sql = "SELECT id_veiculo, cpf, empresa, placa, modelo, cor, valor "
               + "FROM veiculo WHERE placa = ?";

    // 3. Try-with-resources
    try (Connection con = DriverManager.getConnection(url, username, password);
         PreparedStatement ps = con.prepareStatement(sql)) {

        // 4. Passar o valor
        ps.setString(1, placa);

        // 5. Executar e pegar o resultado
        try (ResultSet rs = ps.executeQuery()) {
            
            // 6. Preencher os campos
            if (rs.next()) {
                // Pega os dados
                int id = rs.getInt("id_veiculo");
                String cpf = rs.getString("cpf");
                String empresa = rs.getString("empresa");
                String placa = rs.getString("placa");
                String modelo = rs.getString("modelo");
                String cor = rs.getString("cor");
                double valor = rs.getDouble("valor");

                // Preenche os campos da tela
                // (Seu código original preenchia campos '...txt1', '...txt2', '...txt3',
                //  vou assumir que você quer preencher os campos da tela de veículo)
                doc_txt3.setText(cpf);
                empresa_txt3.setText(empresa);
                placa_txt.setText(placa);
                modelo_txt2.setText(modelo);
                cor_txt3.setText(cor);
                Valor_txt.setText(String.valueOf(valor));
                
                // Salva o ID para poder Alterar ou Excluir
                if (codigo_txt != null) {
                    codigo_txt.setText(String.valueOf(id));
                }

            } else {
                JOptionPane.showMessageDialog(null, "Veículo não cadastrado (ou nome não encontrado).", "Resultado", -1);
            }
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao consultar o veículo: " + ex.getMessage(), "ERRO SQL!", 0);
        ex.printStackTrace();
    }
}//fim


    
    
   
public static void alterar_veiculo() {
    // 1. Pegar os dados da tela
    String idStr = codigo_txt.getText(); // ID que pegamos na consulta!
    String nom = nome_txt3.getText(); // ou nome_txt1, dependendo de qual tela você usa
    String cpf = doc_txt3.getText();  // ou doc_txt1...
    String empresa = empresa_txt3.getText();
    String placa = placa_txt.getText();
    String modelo = modelo_txt2.getText();
    String cor_veiculo = cor_txt3.getText();
    String acesso = acesso_cbx1.getSelectedItem().toString();
    String status = status_cbx.getSelectedItem().toString();

    // 2. SQL de UPDATE (usando o ID no WHERE)
    String sql = "UPDATE veiculo SET nome = ?, cpf = ?, empresa = ?, placa = ?, modelo = ?, "
               + "cor = ?, tipo_acesso = ?, status = ? "
               + "WHERE id_veiculo = ?";

    // 3. Try-with-resources
    try (Connection con = DriverManager.getConnection(url, username, password);
         PreparedStatement ps = con.prepareStatement(sql)) {

        // 4. Passar os valores
        ps.setString(1, nom);
        ps.setString(2, cpf);
        ps.setString(3, empresa);
        ps.setString(4, placa);
        ps.setString(5, modelo);
        ps.setString(6, cor_veiculo);
        ps.setString(7, acesso);
        ps.setString(8, status);
        
        // ID é o último
        ps.setInt(9, Integer.parseInt(idStr)); 

        // 5. Executar
        int linhasAfetadas = ps.executeUpdate();

        if (linhasAfetadas > 0) {
            JOptionPane.showMessageDialog(null, "Veículo alterado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Nenhum veículo encontrado com o código " + idStr, "Atenção", 0);
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao alterar veículo: " + ex.getMessage(), "ERRO SQL!", 0);
        ex.printStackTrace();
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "O código do veículo é inválido.", "ERRO", 0);
    }
}//fim
    
    
   
public static void excluir_veiculo() {
    String idStr = codigo_txt.getText(); // Pega o ID
    if (idStr.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Consulte um veículo para obter o código antes de excluir.", "Atenção", 0);
        return;
    }

    // 2. PERGUNTAR PRIMEIRO
    int resposta = JOptionPane.showConfirmDialog(null, 
        "Tem certeza que deseja excluir o veículo Cód: " + idStr + "?", 
        "Confirmar Exclusão", 
        JOptionPane.YES_NO_OPTION, 
        JOptionPane.WARNING_MESSAGE);

    if (resposta != JOptionPane.YES_OPTION) {
        return; 
    }

    // 3. SQL Correto (usando id_veiculo)
    String sql = "DELETE FROM veiculo WHERE id_veiculo = ?";

    // 4. Try-with-resources
    try (Connection con = DriverManager.getConnection(url, username, password);
         PreparedStatement ps = con.prepareStatement(sql)) {

        // 5. Passar o ID
        ps.setInt(1, Integer.parseInt(idStr));

        // 6. Executar
        int linhasAfetadas = ps.executeUpdate();

        if (linhasAfetadas > 0) {
            JOptionPane.showMessageDialog(null, "Veículo excluído com sucesso!");
            codigo_txt.setText("");
            limpar(); // Limpa os campos
        } else {
            JOptionPane.showMessageDialog(null, "Nenhum veículo encontrado com o código " + idStr, "Atenção", 0);
        }

    } catch (SQLException ex) {
        // Se este veículo tiver um registro em 'saida', o banco vai bloquear
        // a exclusão. Isso é BOM.
        JOptionPane.showMessageDialog(null, 
            "Não foi possível excluir. Verifique se este veículo já possui um registro de saída.\nErro: " + ex.getMessage(), 
            "ERRO DE INTEGRIDADE", 0);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "O código do veículo é inválido.", "ERRO", 0);
    }
}
//fim
    public static void limpar(){
        
                nome_txt3.setText("");
                doc_txt3.setText("");
                empresa_txt3.setText("");
                entrada_txt3.setText("");
                data_txt3.setText("");
                placa_txt.setText("");
                modelo_txt2.setText("");
                cor_txt3.setText("");
                Valor_txt.setText("");
    
    }
     public static void limpar2(){
        
                nome_txt1.setText("");
                doc_txt1.setText("");
                empresa_txt1.setText("");
                entrada_txt1.setText("");
                data_txt1.setText("");
                motivo_txt.setText("");
                
    
    }
    //fim
     
public static void consultar_saida() {
    String cpfStr = doc_txt4.getText();
    if (cpfStr.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Digite o CPF do veículo.", "Atenção", JOptionPane.WARNING_MESSAGE);
        return;
    }

   
    String sql = "SELECT * FROM veiculo WHERE cpf = ? AND status = 'Pendente'";
    
    // Seu 'try-with-resources' (perfeito!)
    try (Connection con = DriverManager.getConnection(url, username, password);
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, Integer.parseInt(cpfStr));

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                // Chama o preenchimento com os dados do VEÍCULO
                preencherCamposSaida_Corrigido(rs); // Vamos usar um método corrigido
            } else {
                JOptionPane.showMessageDialog(null, "Veículo não encontrado ou já foi dada a saída.", "Resultado", JOptionPane.INFORMATION_MESSAGE);
            }
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao consultar o veículo: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(null, "Código inválido. Deve ser numérico.", "Erro", JOptionPane.ERROR_MESSAGE);
    }
}
//fim
   


private static void preencherCamposSaida_Corrigido(ResultSet rs) throws SQLException {
    // Usando as colunas da tabela 'veiculo'
    nome_txt3.setText(rs.getString("nome"));
    doc_txt3.setText(rs.getString("cpf"));
    empresa_txt3.setText(rs.getString("empresa"));

    // Preenche data e hora de entrada
    data_txt2.setText(rs.getString("data_entrada")); 
    entrada_txt3.setText(rs.getString("hora_entrada"));

    placa_txt.setText(rs.getString("placa"));
    
    // Preenche o valor a ser pago (vem da tabela veiculo)
    Valor_txt.setText(String.valueOf(rs.getDouble("valor")));

    // Sua lógica de foto (perfeita!)
    String caminhoFoto = rs.getString("caminho_foto"); // Coluna correta!
    if (caminhoFoto != null && !caminhoFoto.trim().isEmpty()) {
        ImageIcon icon = new ImageIcon(caminhoFoto);
        int w = panelImage2.getWidth();
        int h = panelImage2.getHeight();
        if (w <= 0) w = 200;
        if (h <= 0) h = 200;
        Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        panelImage2.setIcon(new ImageIcon(img));
    } else {
        panelImage2.setIcon(null);
    }
}
//fim



public static void confirmar_saida() {
    String codigoStr = codigo_txt.getText().trim();
    if (codigoStr.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Consulte um veículo antes de confirmar.", "Atenção", JOptionPane.WARNING_MESSAGE);
        return;
    }

    String horaSaida = saida_txt4.getText().trim();
    String statusPgto = status_txt4.getText().trim(); // Ex: "Pago"
    String valorStr = Valor_txt.getText().trim();
    
    Connection con = null; 

    try {
        int idVeiculo = Integer.parseInt(codigoStr);
        double valorPago = Double.parseDouble(valorStr.replace(",", "."));

        // Sua conexão (ótimo!)
        con = DriverManager.getConnection(url, username, password);
        
        // Sua Transação (perfeito!)
        con.setAutoCommit(false); 

        // === TAREFA 1: INSERIR NA TABELA 'saida' ===
        String insertSaida = "INSERT INTO saida (id_veiculo, id_visitante, hora_saida, data_saida, valor_pago, status) "
                           + "VALUES (?, NULL, ?, CURDATE(), ?, ?)";
                           // Deixei id_visitante como NULL, pois a saída é do veículo

        try (PreparedStatement psInsert = con.prepareStatement(insertSaida)) {
            psInsert.setInt(1, idVeiculo);
            psInsert.setString(2, horaSaida);
            psInsert.setDouble(3, valorPago);
            psInsert.setString(4, statusPgto);
            psInsert.executeUpdate();
        }

        // === TAREFA 2: ATUALIZAR A TABELA 'veiculo' ===
        String updateVeiculo = "UPDATE veiculo SET status = ? WHERE id_veiculo = ?";
        
        try (PreparedStatement psUpd = con.prepareStatement(updateVeiculo)) {
            psUpd.setString(1, statusPgto); // Atualiza o status (ex: "Pago")
            psUpd.setInt(2, idVeiculo);
            psUpd.executeUpdate();
        }

        // Se chegou até aqui, as duas tarefas deram certo.
        con.commit(); // Confirma a transação
        
        JOptionPane.showMessageDialog(null, "Saída registrada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);

        // Limpa os campos da tela (seu código original)
        nome_txt3.setText("");
        doc_txt3.setText("");
        empresa_txt3.setText("");
        entrada_txt3.setText("");
        data_txt2.setText("");
        placa_txt.setText("");
        saida_txt4.setText("");
        Valor_txt.setText("");
        status_txt4.setText("");
        panelImage2.setIcon(null);

    } catch (SQLException ex) {
        // Se qualquer uma das tarefas falhar, desfaz TUDO
        try {
            if (con != null) {
                con.rollback(); // Desfaz a transação
            }
        } catch (SQLException eRoll) {
            eRoll.printStackTrace();
        }
        JOptionPane.showMessageDialog(null, "Erro no banco ao registrar saída: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
    
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(null, "Valor numérico (código ou valor) inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
    
    } finally {
        // Garante que a conexão volte ao normal e seja fechada
        try {
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}

    
    

     
      
    
}
