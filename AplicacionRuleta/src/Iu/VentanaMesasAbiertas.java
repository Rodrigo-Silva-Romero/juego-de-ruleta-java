
package Iu;

import Sistema.Fachada;
import dominio.Mesa.Mesa;
import domino.Usuarios.Jugador;
import controladores.ControladorMesasHabiertas;
import java.util.List;
import javax.swing.JOptionPane;
import observer.Observable;
import observer.Observador;
import recursos.EventoFachada;
import vistas.VistaMesasHabiertas;


public class VentanaMesasAbiertas extends javax.swing.JDialog implements VistaMesasHabiertas,Observador {

    private ControladorMesasHabiertas controlador;
    
    public VentanaMesasAbiertas(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
    }
    
    public VentanaMesasAbiertas(java.awt.Frame parent, boolean modal,Jugador jugador) {
        super(parent, modal);
        initComponents();
        Fachada.getInstancia().agregar(this);
        this.controlador = new ControladorMesasHabiertas(this,jugador);
        this.controlador.cargarLista();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        listaMesasAbiertas = new javax.swing.JList();
        mesasAbiertas = new javax.swing.JLabel();
        botonUnirse = new javax.swing.JButton();
        botonLogOff = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        jScrollPane1.setViewportView(listaMesasAbiertas);

        mesasAbiertas.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        mesasAbiertas.setText("Mesas abiertas");

        botonUnirse.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        botonUnirse.setText("Unirse");
        botonUnirse.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonUnirseActionPerformed(evt);
            }
        });

        botonLogOff.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        botonLogOff.setText("Log off");
        botonLogOff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonLogOffActionPerformed(evt);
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
                            .addComponent(mesasAbiertas, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addComponent(botonUnirse)
                        .addGap(51, 51, 51)
                        .addComponent(botonLogOff)))
                .addContainerGap(77, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addComponent(mesasAbiertas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonUnirse)
                    .addComponent(botonLogOff))
                .addContainerGap(38, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonUnirseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonUnirseActionPerformed
        Mesa mesa = (Mesa)listaMesasAbiertas.getSelectedValue();
        this.controlador.iniciarMesa(mesa);
    }//GEN-LAST:event_botonUnirseActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
      desconectarse();
    }//GEN-LAST:event_formWindowClosing

    private void botonLogOffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonLogOffActionPerformed
        desconectarse();
    }//GEN-LAST:event_botonLogOffActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonLogOff;
    private javax.swing.JButton botonUnirse;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JList listaMesasAbiertas;
    private javax.swing.JLabel mesasAbiertas;
    // End of variables declaration//GEN-END:variables

     public void mostrarMesasHabilitadas(List<Mesa> mesasHabilitadas)
     {
        listaMesasAbiertas.setListData(mesasHabilitadas.toArray()); 
     }

    public void abrirMesa(Mesa mesa, Jugador jugador) {
        VentanaMesaJugador ventanaMesa = new VentanaMesaJugador(this,false,mesa,jugador);
        ventanaMesa.setVisible(true);
        
    }
    
    public void mostrarMensajeDeError(String mensaje,String title) {
        JOptionPane.showMessageDialog(this, mensaje, title, JOptionPane.ERROR_MESSAGE);            
    }


    public void desconectarse() {
        this.controlador.desconectarse();
        Fachada.getInstancia().quitar(this);
    }
    
    public void cerrarVentana()
    {
       this.dispose(); 
    }

    @Override
    public void actualizar(Observable origen, Object evento) {
        
        if(evento == EventoFachada.NUEVA_MESA)
        {
           eventoSeAgregoMesa(); 
        }
        
        if(evento == EventoFachada.SE_CERRO_MESA)
        {
            eventoSeCerroMesa();
        }
    }
    
    //EVENTO
    private void eventoSeAgregoMesa()
    {
       this.controlador.cargarLista(); 
    }
    
    private void eventoSeCerroMesa()
    {
       this.controlador.cargarLista(); 
    }


}
