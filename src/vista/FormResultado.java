package vista;

import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.border.Border;
import modelo.Jugador;
import modelo.Ruta;
import modelo.Tablero;
import modelo.TipoImagen;

public class FormResultado extends javax.swing.JFrame {
    private TipoImagen jugadorGanador;
        private Tablero tablero;
    public FormResultado(TipoImagen jugadorGanador,Tablero tablero) {
    init();
    this.jugadorGanador= jugadorGanador;
    this.tablero=tablero;
    if(jugadorGanador == TipoImagen.EQUIS){
        imgizq.setRuta(Ruta.JUGADOREQUIS);
        imgder.setRuta(Ruta.EQUIS);
        lblNombre.setText(FormTresEnRaya.nombreJugadorEquis.getText());
    }else if(jugadorGanador == TipoImagen.CIRCULO){
        imgizq.setRuta(Ruta.JUGADORCIRCULO);
        imgder.setRuta(Ruta.CIRCULO);
        lblNombre.setText(FormTresEnRaya.nombreJugadorCirculo.getText());
    }else if(jugadorGanador == TipoImagen.EMPATE){
        imgizq.setRuta(Ruta.JUGADOREQUIS);
        imgder.setRuta(Ruta.JUGADORCIRCULO);
        lblNombre.setText("EMPATE");
    }
}
    public void  init(){
        setUndecorated(true);
        initComponents();
        setResizable(false);
        setLocationRelativeTo(null);
        panelFondo.requestFocus();
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelFondo = new javax.swing.JPanel();
        lblCierre = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        imgder = new modelo.imagen();
        lblNombre = new javax.swing.JLabel();
        imgizq = new modelo.imagen();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelFondo.setBackground(new java.awt.Color(5, 5, 30));
        panelFondo.setPreferredSize(new java.awt.Dimension(416, 315));
        panelFondo.setLayout(null);

        lblCierre.setFont(new java.awt.Font("MS UI Gothic", 0, 24)); // NOI18N
        lblCierre.setForeground(new java.awt.Color(240, 192, 255));
        lblCierre.setText("X");
        lblCierre.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblCierre.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblCierreMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblCierreMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblCierreMouseExited(evt);
            }
        });
        panelFondo.add(lblCierre);
        lblCierre.setBounds(390, 10, 50, 20);

        jLabel1.setBackground(new java.awt.Color(204, 204, 204));
        jLabel1.setFont(new java.awt.Font("Microsoft YaHei", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("VICTORIA ");
        panelFondo.add(jLabel1);
        jLabel1.setBounds(60, 20, 310, 60);

        imgder.setText("imagen1");
        imgder.setRuta("/resources/Equis.png");
        panelFondo.add(imgder);
        imgder.setBounds(320, 100, 40, 40);

        lblNombre.setBackground(new java.awt.Color(51, 0, 51));
        lblNombre.setFont(new java.awt.Font("Stencil", 1, 20)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(241, 223, 252));
        lblNombre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombre.setText("INICIAR");
        lblNombre.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        panelFondo.add(lblNombre);
        lblNombre.setBounds(120, 100, 190, 38);

        imgizq.setText("imagen1");
        imgizq.setRuta("/resources/JugadorEquis.png");
        panelFondo.add(imgizq);
        imgizq.setBounds(70, 100, 40, 40);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelFondo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelFondo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 181, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblCierreMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCierreMouseEntered
        lblCierre.setForeground(Color.RED);
    }//GEN-LAST:event_lblCierreMouseEntered

    private void lblCierreMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCierreMouseExited
        lblCierre.setForeground(new Color(240,192,255));
    }//GEN-LAST:event_lblCierreMouseExited

    private void lblCierreMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCierreMouseClicked
        dispose();
        tablero.reiniciarTablero(jugadorGanador);
    }//GEN-LAST:event_lblCierreMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private modelo.imagen imgder;
    private modelo.imagen imgizq;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblCierre;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JPanel panelFondo;
    // End of variables declaration//GEN-END:variables
}
