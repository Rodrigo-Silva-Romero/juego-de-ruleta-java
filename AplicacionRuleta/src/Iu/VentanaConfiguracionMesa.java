
package Iu;

import dominio.Mesa.Apuesta;
import domino.Usuarios.Crupier;
import controladores.ControladorConfiguracionMesa;
import dominio.Mesa.Mesa;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import vistas.VistaConfiguracionMesa;


public class VentanaConfiguracionMesa extends javax.swing.JDialog implements VistaConfiguracionMesa {

    private ControladorConfiguracionMesa controlador;
    
    public VentanaConfiguracionMesa(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

    }
    
    public VentanaConfiguracionMesa(java.awt.Frame parent, boolean modal,Crupier crupier) {
        super(parent, modal);
        initComponents();
        this.controlador = new ControladorConfiguracionMesa(this,crupier);
        controlador.cargarListaTipoDeApuesta();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        listaDeApuestas = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        botonIniciarMesa = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        jScrollPane1.setViewportView(listaDeApuestas);

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLabel1.setText("Tipo de apuestas");

        botonIniciarMesa.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        botonIniciarMesa.setText("Iniciar");
        botonIniciarMesa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonIniciarMesaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(164, 164, 164)
                        .addComponent(botonIniciarMesa)))
                .addContainerGap(77, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(botonIniciarMesa)
                .addContainerGap(38, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonIniciarMesaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonIniciarMesaActionPerformed
        List<Apuesta> tiposDeApuesta= listaDeApuestas.getSelectedValuesList();
        controlador.operarMesa(tiposDeApuesta);
    }//GEN-LAST:event_botonIniciarMesaActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        logout();
    }//GEN-LAST:event_formWindowClosing

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonIniciarMesa;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JList<Apuesta> listaDeApuestas;
    // End of variables declaration//GEN-END:variables

    public void cargarListaTipoDeApuesta(List<Apuesta> opciones) 
    {
        DefaultListModel<Apuesta> model = new DefaultListModel<>();
    
        for (Apuesta a : opciones) {
            model.addElement(a);  
        }

        listaDeApuestas.setModel(model);
    }
    
    private void logout()
    {
        controlador.logout();
        this.dispose();  
    }

    public void mostrarMensajeDeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Configuración Incorrecta", JOptionPane.ERROR_MESSAGE);            
    }


    public void abrirMesa(Mesa mesa) {
        VentanaMesaCrupier ventanaMesa = new VentanaMesaCrupier(null,false,mesa);
        ventanaMesa.setVisible(true);
        this.dispose();
        
    }


}
