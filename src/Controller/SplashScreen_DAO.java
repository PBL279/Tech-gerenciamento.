
package Controller;
import View.Login_GUI;
import View.SplashScreen_GUI;
import static View.SplashScreen_GUI.mensagem_txt;
import static View.SplashScreen_GUI.progresso_bar;
import static java.lang.Thread.sleep;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.SwingUtilities; 

public class SplashScreen_DAO {
    public static void carrega(SplashScreen_GUI splash){
    new Thread() {
        public void run() {

            for (int i = 0; i < 101; i++) {
                try {
                    sleep(60);

                    progresso_bar.setValue(i);

                    if (progresso_bar.getValue() == 10) {
                        mensagem_txt.setText("Fazendo a conexao com o banco de dados");
                        // driver_conexao.carregardriver();
                        sleep(2000);

                    } else if (progresso_bar.getValue() <= 30) {
                        mensagem_txt.setText("Carregando o sistema");
                        sleep(100);

                    } else if (progresso_bar.getValue() <= 99) {
                        mensagem_txt.setText("Carregamento quase completo");

                    } else {
                        mensagem_txt.setText("Carregamento completo. Seu programa sera iniciado.");
                        sleep(3000);

                        // Executa abertura do Login_GUI na EDT
                        SwingUtilities.invokeLater(() -> {
                            new Login_GUI().setVisible(true);
                            splash.dispose();
                            // Fecha o próprio Splash_GUI
                            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(progresso_bar);
                            if (frame != null) {
                                frame.dispose();
                            }
                        });
                    }

                } catch (InterruptedException ex) {
                    Logger.getLogger(SplashScreen_GUI.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }.start();
} 
    
    /*public static void sair(JFrame TelaInicial){
     new SplashScreen_GUI().setVisible(true);
     new TelaInicial_GUI().setVisible(false);
     TelaInicial.dispose();
    }
 */
 
}






