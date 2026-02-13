
package main;

import View.SplashScreen_GUI;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;




public class Main {

    
    public static void main(String[] args) {
      UIManager.put("Button.arc",999);
      UIManager.put("TextComponent.arc",999);
      FlatLightLaf.setup();
         new SplashScreen_GUI().setVisible(true);
        
        //Model.Conecta_DB.conectar();
    }
    
}
