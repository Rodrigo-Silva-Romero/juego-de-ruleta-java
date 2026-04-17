
package Iu;

import componente.PanelRuleta;
import dominio.Mesa.Apuesta;
import controladores.ControladorMesaJugador;
import dominio.Mesa.Mesa;
import domino.Usuarios.Jugador;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import observer.Observable;
import observer.Observador;
import recursos.EventoMesa;
import vistas.VistaMesaJugador;

public class VentanaMesaJugador extends javax.swing.JDialog implements VistaMesaJugador,Observador {
    
    private ControladorMesaJugador controlador;

    public VentanaMesaJugador(java.awt.Dialog parent, boolean modal) {
        super(parent, modal);
        initComponents();

    }
    
    public VentanaMesaJugador(java.awt.Dialog parent, boolean modal,Mesa mesa,Jugador jugador) {
        super(parent, modal);
        initComponents();
        mesa.agregar(this);
        this.controlador = new ControladorMesaJugador(this,jugador,mesa);
        this.controlador.unirseMesaJugador();
        this.controlador.ocultarTiposApuestas();
        this.controlador.mostrarTiposApuestas();
        this.controlador.mostrarNumeroMesa();
        this.controlador.actualizarMesa();
        this.controlador.actualizarSaldoJugador();
        this.controlador.mostrarNombreJugador();
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        p = new componente.PanelRuleta();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaDeRondas = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaEstadisticas = new javax.swing.JTable();
        numeroRonda = new javax.swing.JLabel();
        numeroRuleta = new javax.swing.JLabel();
        botonAbandonar = new javax.swing.JButton();
        numeroSorteado = new javax.swing.JButton();
        saldoJugador = new javax.swing.JLabel();
        ficha1 = new javax.swing.JLabel();
        ficha5 = new javax.swing.JLabel();
        ficha10 = new javax.swing.JLabel();
        ficha50 = new javax.swing.JLabel();
        ficha100 = new javax.swing.JLabel();
        cantFicha1 = new javax.swing.JTextField();
        cantFicha5 = new javax.swing.JTextField();
        cantFicha10 = new javax.swing.JTextField();
        cantFicha50 = new javax.swing.JTextField();
        cantFicha100 = new javax.swing.JTextField();
        labelNombreJugador = new javax.swing.JLabel();
        checkApuesta = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Aplicación Jugador");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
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

        tablaEstadisticas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2"
            }
        ));
        jScrollPane2.setViewportView(tablaEstadisticas);

        numeroRonda.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        numeroRonda.setText("Ronda #");

        numeroRuleta.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        numeroRuleta.setText("Ruleta #");

        botonAbandonar.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        botonAbandonar.setText("Abandonar");
        botonAbandonar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAbandonarActionPerformed(evt);
            }
        });

        numeroSorteado.setBackground(new java.awt.Color(255, 51, 51));
        numeroSorteado.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        numeroSorteado.setForeground(new java.awt.Color(255, 255, 255));
        numeroSorteado.setLabel("12");

        saldoJugador.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        saldoJugador.setText("Saldo:");

        ficha1.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        ficha1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ficha1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/componente/coin.gif"))); // NOI18N
        ficha1.setText("1");
        ficha1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        ficha5.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        ficha5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ficha5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/componente/coin.gif"))); // NOI18N
        ficha5.setText("5");
        ficha5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        ficha10.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        ficha10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ficha10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/componente/coin.gif"))); // NOI18N
        ficha10.setText("10");
        ficha10.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        ficha50.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        ficha50.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ficha50.setIcon(new javax.swing.ImageIcon(getClass().getResource("/componente/coin.gif"))); // NOI18N
        ficha50.setText("50");
        ficha50.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        ficha100.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        ficha100.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ficha100.setIcon(new javax.swing.ImageIcon(getClass().getResource("/componente/coin.gif"))); // NOI18N
        ficha100.setText("100");
        ficha100.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        labelNombreJugador.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        labelNombreJugador.setText("Jugador:");

        checkApuesta.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        checkApuesta.setText("Apostar en seleccion");
        checkApuesta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkApuestaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 428, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(botonAbandonar))
                    .addComponent(p, javax.swing.GroupLayout.PREFERRED_SIZE, 774, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(saldoJugador, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(numeroRuleta, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(84, 84, 84)
                                .addComponent(labelNombreJugador, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(checkApuesta, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(36, 36, 36)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                    .addComponent(ficha1)
                                    .addComponent(cantFicha1, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(numeroRonda, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(19, 19, 19)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                    .addComponent(ficha5)
                                    .addComponent(cantFicha5, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(40, 40, 40)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                    .addComponent(ficha10)
                                    .addComponent(cantFicha10, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(40, 40, 40)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                    .addComponent(ficha50)
                                    .addComponent(cantFicha50, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(42, 42, 42)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                    .addComponent(cantFicha100, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(ficha100))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(numeroSorteado)
                                .addGap(22, 22, 22)))))
                .addContainerGap(60, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(numeroRonda)
                    .addComponent(saldoJugador)
                    .addComponent(numeroRuleta, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelNombreJugador))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(ficha10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cantFicha10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(ficha1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cantFicha1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(checkApuesta)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(ficha100)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cantFicha100, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(numeroSorteado)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(ficha50)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cantFicha50, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(ficha5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cantFicha5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(p, javax.swing.GroupLayout.PREFERRED_SIZE, 337, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonAbandonar))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonAbandonarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAbandonarActionPerformed

        abandonar();
    }//GEN-LAST:event_botonAbandonarActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        abandonar();
    }//GEN-LAST:event_formWindowClosing

    private void checkApuestaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkApuestaActionPerformed
        if (checkApuesta.isSelected()) {
            p.agregar(
                    new PanelRuleta.Escuchador()
                    {
                        @Override
                        public void celdaSeleccionada(int universalCellCode) 
                        {
                          controlador.procesarNuevaApuesta(
                                  universalCellCode,
                                  cantFicha1.getText(),
                                  cantFicha5.getText(),
                                  cantFicha10.getText(),
                                  cantFicha50.getText(),
                                  cantFicha100.getText()
                          );
                        }
                    }
                );
            
            } else {
            p.eliminarEscuchadores();
            }
    }//GEN-LAST:event_checkApuestaActionPerformed

    private void abandonar()
    {
        this.controlador.abandonar();
    }
    
    public void setApuestaPanel(int code, int monto)
    {
        int montoAnterior = p.getApuesta(code);
        
        if(montoAnterior == 0)
        {
            p.setApuesta(code,monto);
        }
        else
        {
           p.setApuesta(code, montoAnterior + monto); 
        }
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonAbandonar;
    private javax.swing.JTextField cantFicha1;
    private javax.swing.JTextField cantFicha10;
    private javax.swing.JTextField cantFicha100;
    private javax.swing.JTextField cantFicha5;
    private javax.swing.JTextField cantFicha50;
    private javax.swing.JCheckBox checkApuesta;
    private javax.swing.JLabel ficha1;
    private javax.swing.JLabel ficha10;
    private javax.swing.JLabel ficha100;
    private javax.swing.JLabel ficha5;
    private javax.swing.JLabel ficha50;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel labelNombreJugador;
    private javax.swing.JLabel numeroRonda;
    private javax.swing.JLabel numeroRuleta;
    private javax.swing.JButton numeroSorteado;
    private componente.PanelRuleta p;
    private javax.swing.JLabel saldoJugador;
    private javax.swing.JTable tablaDeRondas;
    private javax.swing.JTable tablaEstadisticas;
    // End of variables declaration//GEN-END:variables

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
    
    public void cerrarVentana(Mesa mesa)
    {
        mesa.quitar(this);
        this.dispose();
    }

    
    private void bloquearApuestas()
    {
        pausarApuestas();
    }
    
    private void pausarApuestas()
    {
        p.pausar();
    }
    
    public void reanudarApuestas()
    {
        p.reanudar();
    }

    public void ocultarNumero()
    {
        numeroSorteado.setText(" ");
    }

    public void mostrarTablaRondas(DefaultTableModel tablaRondas) {
        tablaDeRondas.setModel(tablaRondas);
    }

    public void mostrarSaldoJugador(int saldo) {
        saldoJugador.setText("Saldo: "+saldo);
    }

    public void mostrarNumeroDeRonda(int numero) {
        numeroRonda.setText("Ronda #"+numero);
    }
    
    public void verNumeroGanador(int numero) {
        numeroSorteado.setText(String.valueOf(numero));
    }
    
    public void verNumeroDeMesa(int id) {
       numeroRuleta.setText("Ruleta #"+id);
    }
    
    public void verNombreJugador(String nombreCompleto) {
        labelNombreJugador.setText("Jugador: "+nombreCompleto);
    }
    
    public void mostrarTablaEstadisticas(DefaultTableModel tablaEstadisticas) 
    {
        this.tablaEstadisticas.setModel(tablaEstadisticas);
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
        
        if(evento == EventoMesa.CIERRE_DE_MESA)
        {
            eventoSeCerroMesa();
        }
        if(evento == EventoMesa.TRANSACCION_REALIZADA)
        {
            eventoSeRealizoTransaccion();
        }
        
    }
    
    //EVENTOS
    
    private void eventoSeRealizoSorteo()
    {
        this.controlador.actualizarNumeroGanador();
        bloquearApuestas();
        this.controlador.actualizarEstadisticas();
    }
    
    private void eventoFinalizoRonda()
    {
        this.controlador.actualizarMesa();
        limpiarApuestas();
    }
    
     private void eventoSeRealizoTransaccion()
    {
        this.controlador.actualizarSaldoJugador();
    }
    
    private void eventoSeCerroMesa()
    {
        mostrarMensajeDeAviso("La mesa se cerrará en 2 segundos","Atención");
        expulsarJugador();
    }
    
    private void expulsarJugador() {
        // Configurar un temporizador para cerrar la mesa después de 4 segundos
        Timer timer = new Timer(2000, e -> controlador.abandonar());
        timer.setRepeats(false);
        timer.start();
    }
    
    public void mostrarMensajeDeError(String mensaje,String title) {
        JOptionPane.showMessageDialog(this, mensaje, title, JOptionPane.ERROR_MESSAGE);            
    }
    
    private void mostrarMensajeDeAviso(String mensaje,String title) {
        JOptionPane.showMessageDialog(this, mensaje, title, JOptionPane.WARNING_MESSAGE);            
    }
    
    private void limpiarApuestas()
    {
        p.limpiar();
    }

}
