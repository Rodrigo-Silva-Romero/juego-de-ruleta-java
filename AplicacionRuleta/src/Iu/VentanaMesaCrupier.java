
package Iu;

import controladores.ControladorMesaCrupier;
import dominio.Mesa.Apuesta;
import dominio.Mesa.EstrategiaTipoEfecto;
import dominio.Mesa.Mesa;
import dominio.Mesa.Ronda;
import domino.Usuarios.Jugador;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import observer.Observable;
import observer.Observador;
import recursos.EventoMesa;
import vistas.VistaMesaCrupier;

public class VentanaMesaCrupier extends javax.swing.JDialog implements VistaMesaCrupier,Observador{


    private ControladorMesaCrupier controlador;
    
    public VentanaMesaCrupier(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }
    
     public VentanaMesaCrupier(java.awt.Frame parent, boolean modal,Mesa mesa) {
        super(parent, modal);
        initComponents();
        mesa.agregar(this);
        this.controlador = new ControladorMesaCrupier(this,mesa);
        this.controlador.iniciarPrimeraRonda();
        this.controlador.habilitarMesa();
        this.controlador.ocultarTiposApuestas();
        this.controlador.mostrarTiposApuestas();
        this.controlador.cargarComboEfecto();
        this.controlador.mostrarNumeroMesa();
        this.controlador.actualizarMesa();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        p = new componente.PanelRuleta();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaDeRondas = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaJugadores = new javax.swing.JTable();
        ultimosLanzamientos = new javax.swing.JLabel();
        cantidadApuestas = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        montoApuestas = new javax.swing.JLabel();
        numeroRonda = new javax.swing.JLabel();
        numeroRuleta = new javax.swing.JLabel();
        botonCerrarMesa = new javax.swing.JButton();
        botonLanzar = new javax.swing.JButton();
        botonPagar = new javax.swing.JButton();
        comboEfectos = new javax.swing.JComboBox();
        numeroSorteado = new javax.swing.JButton();
        balance = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Aplicación Crupier -- Operar ruleta");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        tablaDeRondas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6"
            }
        ));
        jScrollPane1.setViewportView(tablaDeRondas);

        tablaJugadores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2"
            }
        ));
        jScrollPane2.setViewportView(tablaJugadores);

        ultimosLanzamientos.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        ultimosLanzamientos.setText("Últimos Lanzamientos:");

        cantidadApuestas.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        cantidadApuestas.setText("Apuestas:");

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLabel2.setText("|");

        montoApuestas.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        montoApuestas.setText("Monto: $");

        numeroRonda.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        numeroRonda.setText("Ronda #");

        numeroRuleta.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        numeroRuleta.setText("Ruleta #");

        botonCerrarMesa.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        botonCerrarMesa.setText("Cerrar mesa");
        botonCerrarMesa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCerrarMesaActionPerformed(evt);
            }
        });

        botonLanzar.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        botonLanzar.setText("Lanzar");
        botonLanzar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonLanzarActionPerformed(evt);
            }
        });

        botonPagar.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        botonPagar.setText("Pagar");
        botonPagar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonPagarActionPerformed(evt);
            }
        });

        numeroSorteado.setBackground(new java.awt.Color(255, 51, 51));
        numeroSorteado.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        numeroSorteado.setForeground(new java.awt.Color(255, 255, 255));
        numeroSorteado.setLabel("12");

        balance.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        balance.setText("Balance:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(70, 70, 70)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(balance, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(105, 105, 105)
                        .addComponent(numeroRonda, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(168, 168, 168)
                        .addComponent(numeroRuleta, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(botonCerrarMesa)
                        .addGap(166, 166, 166))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cantidadApuestas, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2)
                                .addGap(18, 18, 18)
                                .addComponent(montoApuestas, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(78, 78, 78)
                                .addComponent(comboEfectos, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(58, 58, 58)
                                .addComponent(botonLanzar)
                                .addGap(38, 38, 38)
                                .addComponent(botonPagar, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(38, 38, 38)
                                .addComponent(numeroSorteado))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(p, javax.swing.GroupLayout.PREFERRED_SIZE, 873, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(ultimosLanzamientos, javax.swing.GroupLayout.PREFERRED_SIZE, 604, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 604, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(18, 18, 18)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addContainerGap(154, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(numeroRonda)
                    .addComponent(numeroRuleta)
                    .addComponent(botonCerrarMesa)
                    .addComponent(balance))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboEfectos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cantidadApuestas)
                    .addComponent(jLabel2)
                    .addComponent(montoApuestas)
                    .addComponent(botonLanzar)
                    .addComponent(botonPagar)
                    .addComponent(numeroSorteado))
                .addGap(7, 7, 7)
                .addComponent(p, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ultimosLanzamientos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonCerrarMesaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCerrarMesaActionPerformed
     controlador.cerrarMesa();
    }//GEN-LAST:event_botonCerrarMesaActionPerformed

    private void botonLanzarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonLanzarActionPerformed
        EstrategiaTipoEfecto tipoEfecto = (EstrategiaTipoEfecto)comboEfectos.getSelectedItem();
        controlador.ejecutarSorteo(tipoEfecto);
    }//GEN-LAST:event_botonLanzarActionPerformed

    private void botonPagarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonPagarActionPerformed
        controlador.ejecutarPago();
    }//GEN-LAST:event_botonPagarActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
      controlador.cerrarMesa();
    }//GEN-LAST:event_formWindowClosing

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel balance;
    private javax.swing.JButton botonCerrarMesa;
    private javax.swing.JButton botonLanzar;
    private javax.swing.JButton botonPagar;
    private javax.swing.JLabel cantidadApuestas;
    private javax.swing.JComboBox comboEfectos;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel montoApuestas;
    private javax.swing.JLabel numeroRonda;
    private javax.swing.JLabel numeroRuleta;
    private javax.swing.JButton numeroSorteado;
    private componente.PanelRuleta p;
    private javax.swing.JTable tablaDeRondas;
    private javax.swing.JTable tablaJugadores;
    private javax.swing.JLabel ultimosLanzamientos;
    // End of variables declaration//GEN-END:variables


    public void cargarComboEfecto(List<EstrategiaTipoEfecto> opciones) {
        comboEfectos.removeAllItems();
        for (EstrategiaTipoEfecto e : opciones) {
            comboEfectos.addItem(e);
        }
    }
    
    public void mostrarTablaJugadores(DefaultTableModel tablaJugadores) {
        this.tablaJugadores.setModel(tablaJugadores);
    }
    
    public void mostrarUltimosLanzamientos(String ultimosLanzamientos) {
       this.ultimosLanzamientos.setText(ultimosLanzamientos); 
    }
    
    public void mostrarTablaRondas(DefaultTableModel tablaRondas) {
        tablaDeRondas.setModel(tablaRondas);
    }
    
        public void cargarApuestasEnTablero(List<Apuesta> todasLasApuestas) {
        for(Apuesta a:todasLasApuestas)
        {
            int montoActualizado = p.getApuesta(a.getUniversalCellCode()) + a.getMonto();
            p.setApuesta(a.getUniversalCellCode(),montoActualizado);
        }
    }

    public void cargarCantidadTotalApuestas(int cantidad) {
        
        cantidadApuestas.setText("Apuestas: "+cantidad);
    }

    public void cargarMontoTotalApuestas(int montoTotalApuestas) {
        montoApuestas.setText("Monto: "+montoTotalApuestas);
    }
    
    public void ocultarTiposApuestas(List<Apuesta> tiposApuesta) {
        ocultarApuestasNoImplementadas(false);
        visibilidadApuestasPanel(false,tiposApuesta);
    }
    
    private void ocultarApuestasNoImplementadas(boolean visible) {
        setVisibleParidad(visible);
        setVisibleColumnas(visible);
        setVisibleMenoresYmayores(visible);
        setVisiblePrimoYcompuesto(visible);
    }
    
    private void visibilidadApuestasPanel(boolean visibilidad,List<Apuesta>tiposApuesta) {
     
        for(Apuesta a: tiposApuesta)
        {
            verTipoApuesta(a,visibilidad);
        }
    }
    
    private void verTipoApuesta(Apuesta a,boolean visibilidad) {
        for(int code: a.getValoresCodeApuesta())
        {
           p.setVisible(code, visibilidad);
        }
    }
    
    public void mostrarTiposApuestas(List<Apuesta> apuestasHabilitadas)
    {
        visibilidadApuestasPanel(true,apuestasHabilitadas);
    }
    
    public void verNumeroDeMesa(int id) {
       numeroRuleta.setText("Ruleta #"+id);
    }
    
    public void verNumeroGanador(int numero) {
        numeroSorteado.setText(String.valueOf(numero));
    }
    
    public void mostrarNumeroDeRonda(int numero) {
        numeroRonda.setText("Ronda #"+numero);
    }
    

    public void mostrarBalanceActual(int balanceActual) {
        balance.setText("Balance: "+balanceActual);
    }
    
    public void ocultarNumero()
    {
        numeroSorteado.setText(" ");
    }
    
    public void cerrarVentana(Mesa mesa)
    {
        mesa.quitar(this);
        this.dispose();
    }
    
    public void mostrarMensajeDeError(String mensaje,String title) {
        JOptionPane.showMessageDialog(this, mensaje, title, JOptionPane.ERROR_MESSAGE);            
    }
    
    private void setVisibleParidad(boolean visible) {
        p.setVisible(p.PAR, visible);
        p.setVisible(p.IMPAR, visible);
    }

    private void setVisibleColumnas(boolean visible) {
        p.setVisible(p.TERCERA_COLUMNA, visible);
        p.setVisible(p.SEGUNDA_COLUMNA, visible);
        p.setVisible(p.PRIMERA_COLUMNA, visible);
    }

    private void setVisibleMenoresYmayores(boolean visible) {
        p.setVisible(p.MENOR, visible);
        p.setVisible(p.MAYOR, visible);
    }

    private void setVisiblePrimoYcompuesto(boolean visible) {
        p.setVisible(p.PRIMO, visible);
        p.setVisible(p.COMPUESTO, visible);
    }
    

    @Override
    public void actualizar(Observable origen, Object evento) {
        
        if(evento == EventoMesa.SORTEO)
        {
            eventoSeRealizoSorteo();
        }
        if(evento == EventoMesa.FINALIZO_RONDA)
        {
            eventoFinalizoRonda();
        }
        if(evento == EventoMesa.TRANSACCION_REALIZADA)
        {
            actualizarTablaJugadores();
        }
        
        if(evento == EventoMesa.NUEVA_APUESTA)
        {
            eventoSeAgregoApuesta();
        }
                
        if(evento == EventoMesa.NUEVO_JUGADOR)
        {
            actualizarTablaJugadores();
        }
        
        if(evento == EventoMesa.SALIO_JUGADOR)
        {
            actualizarTablaJugadores();
        }
    }
  
    //EVENTOS
    
    private void eventoSeRealizoSorteo()
    {
        controlador.actualizarNumeroGanador();
    }
    
    private void eventoFinalizoRonda()
    {
        controlador.actualizarMesa();
        limpiarApuestas();
    }
    
    private void eventoSeAgregoApuesta()
    {
        controlador.actualizarApuestas();
    }
    
    private void actualizarTablaJugadores()
    {
        controlador.actualizarTablaJugadores();
    }

    private void limpiarApuestas()
    {
        p.limpiar();
    }

}
