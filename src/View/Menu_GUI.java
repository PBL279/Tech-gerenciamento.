/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package View;

import javax.swing.JButton;

/**
 *
 * @author alunos
 */
public class Menu_GUI extends javax.swing.JFrame {
       

    public Menu_GUI() {
        initComponents();
        
    }
 
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        FECHAR_BTN = new javax.swing.JButton();
        panelImage5 = new org.edisoncor.gui.panel.PanelImage();
        VISITANTE_BTN = new javax.swing.JButton();
        Cad_Visitante_BTN = new javax.swing.JButton();
        CAD_VEICULO_BTN = new javax.swing.JButton();
        CAD_FUNC_BTN = new javax.swing.JButton();
        ESTACIONAMENTO_BTN2 = new javax.swing.JButton();
        SAIDA_BTN = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        REL_BTN1 = new javax.swing.JButton();
        REL_BTN2 = new javax.swing.JButton();
        jPanel13 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel2.setBackground(new java.awt.Color(51, 51, 51));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(247, 0, 0), 3));
        jPanel2.setLayout(null);

        FECHAR_BTN.setBackground(new java.awt.Color(58, 58, 58));
        FECHAR_BTN.setForeground(new java.awt.Color(255, 255, 255));
        FECHAR_BTN.setText("Fechar");
        FECHAR_BTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FECHAR_BTNActionPerformed(evt);
            }
        });
        jPanel2.add(FECHAR_BTN);
        FECHAR_BTN.setBounds(1080, 50, 100, 40);

        panelImage5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(247, 0, 0), 2));
        panelImage5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/logo_t_oficial.png"))); // NOI18N

        javax.swing.GroupLayout panelImage5Layout = new javax.swing.GroupLayout(panelImage5);
        panelImage5.setLayout(panelImage5Layout);
        panelImage5Layout.setHorizontalGroup(
            panelImage5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 576, Short.MAX_VALUE)
        );
        panelImage5Layout.setVerticalGroup(
            panelImage5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 426, Short.MAX_VALUE)
        );

        jPanel2.add(panelImage5);
        panelImage5.setBounds(340, 50, 580, 430);

        VISITANTE_BTN.setBackground(new java.awt.Color(58, 58, 58));
        VISITANTE_BTN.setForeground(new java.awt.Color(255, 255, 255));
        VISITANTE_BTN.setText("VISITANTE");
        VISITANTE_BTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VISITANTE_BTNActionPerformed(evt);
            }
        });
        jPanel2.add(VISITANTE_BTN);
        VISITANTE_BTN.setBounds(230, 710, 220, 50);

        Cad_Visitante_BTN.setBackground(new java.awt.Color(58, 58, 58));
        Cad_Visitante_BTN.setForeground(new java.awt.Color(255, 255, 255));
        Cad_Visitante_BTN.setText("CADASTRAR VISITANTE");
        Cad_Visitante_BTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Cad_Visitante_BTNActionPerformed(evt);
            }
        });
        jPanel2.add(Cad_Visitante_BTN);
        Cad_Visitante_BTN.setBounds(520, 530, 220, 50);

        CAD_VEICULO_BTN.setBackground(new java.awt.Color(58, 58, 58));
        CAD_VEICULO_BTN.setForeground(new java.awt.Color(255, 255, 255));
        CAD_VEICULO_BTN.setText("CADASTRAR VEICULO");
        CAD_VEICULO_BTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CAD_VEICULO_BTNActionPerformed(evt);
            }
        });
        jPanel2.add(CAD_VEICULO_BTN);
        CAD_VEICULO_BTN.setBounds(800, 530, 220, 50);

        CAD_FUNC_BTN.setBackground(new java.awt.Color(58, 58, 58));
        CAD_FUNC_BTN.setForeground(new java.awt.Color(255, 255, 255));
        CAD_FUNC_BTN.setText("CADASTRAR FUNCIONARIO");
        CAD_FUNC_BTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CAD_FUNC_BTNActionPerformed(evt);
            }
        });
        jPanel2.add(CAD_FUNC_BTN);
        CAD_FUNC_BTN.setBounds(230, 530, 220, 50);

        ESTACIONAMENTO_BTN2.setBackground(new java.awt.Color(58, 58, 58));
        ESTACIONAMENTO_BTN2.setForeground(new java.awt.Color(255, 255, 255));
        ESTACIONAMENTO_BTN2.setText("ESTACIONAMENTO");
        ESTACIONAMENTO_BTN2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ESTACIONAMENTO_BTN2ActionPerformed(evt);
            }
        });
        jPanel2.add(ESTACIONAMENTO_BTN2);
        ESTACIONAMENTO_BTN2.setBounds(810, 710, 220, 50);

        SAIDA_BTN.setBackground(new java.awt.Color(58, 58, 58));
        SAIDA_BTN.setForeground(new java.awt.Color(255, 255, 255));
        SAIDA_BTN.setText("SAIDA");
        SAIDA_BTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SAIDA_BTNActionPerformed(evt);
            }
        });
        jPanel2.add(SAIDA_BTN);
        SAIDA_BTN.setBounds(520, 710, 220, 50);

        jPanel3.setBackground(new java.awt.Color(247, 0, 0));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 4, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel3);
        jPanel3.setBounds(360, 500, 270, 10);

        jPanel4.setBackground(new java.awt.Color(247, 0, 0));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 44, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel4);
        jPanel4.setBounds(630, 480, 10, 50);

        jPanel5.setBackground(new java.awt.Color(247, 0, 0));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 14, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel5);
        jPanel5.setBounds(630, 580, 10, 20);

        jPanel6.setBackground(new java.awt.Color(247, 0, 0));
        jPanel6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 24, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel6);
        jPanel6.setBounds(510, 590, 10, 30);

        jPanel7.setBackground(new java.awt.Color(247, 0, 0));
        jPanel7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 124, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel7);
        jPanel7.setBounds(920, 580, 10, 130);

        jPanel8.setBackground(new java.awt.Color(247, 0, 0));
        jPanel8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 4, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel8);
        jPanel8.setBounds(640, 590, 120, 10);

        jPanel9.setBackground(new java.awt.Color(247, 0, 0));
        jPanel9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 24, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel9);
        jPanel9.setBounds(920, 500, 10, 30);

        jPanel10.setBackground(new java.awt.Color(247, 0, 0));
        jPanel10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 24, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel10);
        jPanel10.setBounds(350, 500, 10, 30);

        jPanel11.setBackground(new java.awt.Color(247, 0, 0));
        jPanel11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 124, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel11);
        jPanel11.setBounds(350, 580, 10, 130);

        jPanel12.setBackground(new java.awt.Color(247, 0, 0));
        jPanel12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 4, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel12);
        jPanel12.setBounds(640, 500, 280, 10);

        REL_BTN1.setBackground(new java.awt.Color(58, 58, 58));
        REL_BTN1.setForeground(new java.awt.Color(255, 255, 255));
        REL_BTN1.setText("RELATORIO FUNCIONARIO");
        REL_BTN1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                REL_BTN1ActionPerformed(evt);
            }
        });
        jPanel2.add(REL_BTN1);
        REL_BTN1.setBounds(410, 620, 220, 50);

        REL_BTN2.setBackground(new java.awt.Color(58, 58, 58));
        REL_BTN2.setForeground(new java.awt.Color(255, 255, 255));
        REL_BTN2.setText("RELATORIO VISITANTES");
        REL_BTN2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                REL_BTN2ActionPerformed(evt);
            }
        });
        jPanel2.add(REL_BTN2);
        REL_BTN2.setBounds(650, 620, 220, 50);

        jPanel13.setBackground(new java.awt.Color(247, 0, 0));
        jPanel13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 4, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel13);
        jPanel13.setBounds(510, 590, 120, 10);

        jPanel14.setBackground(new java.awt.Color(247, 0, 0));
        jPanel14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 34, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel14);
        jPanel14.setBounds(630, 680, 10, 40);

        jPanel15.setBackground(new java.awt.Color(247, 0, 0));
        jPanel15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3));

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 24, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel15);
        jPanel15.setBounds(760, 590, 10, 30);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 1233, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 806, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(1233, 806));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void FECHAR_BTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FECHAR_BTNActionPerformed
        System.exit(0);
    }//GEN-LAST:event_FECHAR_BTNActionPerformed

    private void Cad_Visitante_BTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Cad_Visitante_BTNActionPerformed
        new Cad_Visitates_GUI().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Cad_Visitante_BTNActionPerformed

    private void CAD_VEICULO_BTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CAD_VEICULO_BTNActionPerformed
        new Cad_Veiculo_GUI().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_CAD_VEICULO_BTNActionPerformed

    private void VISITANTE_BTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VISITANTE_BTNActionPerformed
        new Visitantes_GUI().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_VISITANTE_BTNActionPerformed

    private void SAIDA_BTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SAIDA_BTNActionPerformed
        new Saida_GUI().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_SAIDA_BTNActionPerformed

    private void CAD_FUNC_BTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CAD_FUNC_BTNActionPerformed
        new Cadastrar_GUI().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_CAD_FUNC_BTNActionPerformed

    private void ESTACIONAMENTO_BTN2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ESTACIONAMENTO_BTN2ActionPerformed
        new Estacionamento_GUI().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ESTACIONAMENTO_BTN2ActionPerformed

    private void REL_BTN1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_REL_BTN1ActionPerformed
          new Relatorio_GUI().setVisible(true);
          this.dispose();
    }//GEN-LAST:event_REL_BTN1ActionPerformed

    private void REL_BTN2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_REL_BTN2ActionPerformed
        new tetste_GUI().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_REL_BTN2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Menu_GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Menu_GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Menu_GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Menu_GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Menu_GUI().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JButton CAD_FUNC_BTN;
    private javax.swing.JButton CAD_VEICULO_BTN;
    private javax.swing.JButton Cad_Visitante_BTN;
    private javax.swing.JButton ESTACIONAMENTO_BTN2;
    private javax.swing.JButton FECHAR_BTN;
    public static javax.swing.JButton REL_BTN1;
    public static javax.swing.JButton REL_BTN2;
    private javax.swing.JButton SAIDA_BTN;
    private javax.swing.JButton VISITANTE_BTN;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private org.edisoncor.gui.panel.PanelImage panelImage5;
    // End of variables declaration//GEN-END:variables
}
