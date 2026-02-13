
package Controller;

import java.awt.Image;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import org.edisoncor.gui.panel.PanelImage;
/**
 *
 * @author FF
 */
public class Buscar_DAO {
    //inicio
     public static String caminhoArquivo = " ";
    static JFileChooser arquivo = new JFileChooser();
    private static FileInputStream fileInputStream;
    private static Thread threadMusica; // tocar em outra thread
    public static void abrir(){
    
    int retorno = arquivo.showOpenDialog(null);
     
    if (retorno == JFileChooser.APPROVE_OPTION){
    caminhoArquivo = arquivo.getSelectedFile().getAbsolutePath();
    
   }else{
   JOptionPane.showMessageDialog(null,"Não abriu o arquivo");
   }
    
}//fim
    //inicio
    public static void anexarImagem(PanelImage painelImagem) {
        JFileChooser arquivo = new JFileChooser();
        int retorno = arquivo.showOpenDialog(null);

        if (retorno == JFileChooser.APPROVE_OPTION) {
            File file = arquivo.getSelectedFile();
            String caminho = file.getAbsolutePath();

            ImageIcon icon = new ImageIcon(caminho);
            Image img = icon.getImage().getScaledInstance(
                painelImagem.getWidth(),
                painelImagem.getHeight(),
                Image.SCALE_SMOOTH
            );

            // Aqui é o método correto da biblioteca edisoncorSX
            painelImagem.setIcon(new ImageIcon(img));
            painelImagem.repaint();

        } else {
            JOptionPane.showMessageDialog(null, "Nenhum arquivo selecionado.");
        }
    }//fim
    }
 

