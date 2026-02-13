/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.JTable;

public class Dow_DAO {
     public static void exportarTabelaParaCSV(JTable tabela, String caminhoArquivo) {
    try (FileWriter csv = new FileWriter(caminhoArquivo)) {
        int colunas = tabela.getColumnCount();
        int linhas = tabela.getRowCount();

        // Cabeçalho
        for (int i = 0; i < colunas; i++) {
            csv.write(tabela.getColumnName(i));
            if (i < colunas - 1) csv.write(";");
        }
        csv.write("\n");

        // Dados
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                Object valor = tabela.getValueAt(i, j);
                csv.write(valor != null ? valor.toString() : "");
                if (j < colunas - 1) csv.write(";");
            }
            csv.write("\n");
        }

        csv.flush();
        javax.swing.JOptionPane.showMessageDialog(null, "Tabela exportada com sucesso!");
    } catch (IOException e) {
        e.printStackTrace();
JOptionPane.showMessageDialog(null, "Erro ao exportar: " + e.getMessage());

    }
}
   


    
}
