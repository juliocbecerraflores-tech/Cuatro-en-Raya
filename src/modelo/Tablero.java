
package modelo; 

import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import javax.swing.JPanel; 
import vista.FormResultado;
import vista.FormTresEnRaya;

public class Tablero extends JPanel {
    private int anchoCI;
    private int alturaCI;       
    private int margen;
    private Color colorTablero;
    private Color colorCI;
    private Jugador jugador1;
    private Jugador jugador2;
    private ArrayList<Cuadro> cuadros;
    private TipoImagen jugadorActual;
    private TipoImagen turnoPartida;
    
     public Tablero (){
         init();
     
     }
     private void init(){
         anchoCI = 80;
         alturaCI= 80;
         colorCI = Color.RED;
         colorTablero = Color.RED;
         margen = 6;
         jugador1 = new Jugador();
         jugador2 = new Jugador();
         cuadros = new ArrayList<>();
         jugadorActual = TipoImagen.EQUIS;
         turnoPartida = TipoImagen.EQUIS;
         
     }

   
    public void crearTablero(){
        setLayout(null);
        setSize(anchoCI*4+margen*5,alturaCI*4+margen*5);
        setBackground(colorTablero);

        crearCuadrosinternos();
    }
    private void crearCuadrosinternos(){
        int y = margen;
    
        for (int i = 0 ; i < 4 ; i++){
            int x = margen;
            for(int j = 0 ; j < 4 ; j++){
                Cuadro cuadro = new Cuadro(anchoCI, alturaCI, colorCI);
                cuadro.setCursor(new Cursor(Cursor.HAND_CURSOR));
                cuadro.setLocation(x, y);
                cuadro.setI(i);
                cuadro.setJ(j);
                add(cuadro);
                cuadros.add(cuadro);
                crearEventoCuadro(cuadro);
                x += (anchoCI + margen);
            }
            y += (alturaCI + margen);
        }
    }
    
    public void crearEventoCuadro(Cuadro cuadro){
        MouseListener evento = new MouseListener(){
            @Override
            public void mouseClicked(MouseEvent e) {}
            @Override
            public void mousePressed(MouseEvent e) {
                int columna = cuadro.getJ();
                int fila = buscarFilaDisponible(columna);
                if(fila == -1)
                    return;
                    Cuadro cuadroFinal = obtenerCuadro(fila,columna);
                if(cuadroFinal == null)
                    return;
                    TipoImagen tipoImagenResultado = null;
                if(jugadorActual == TipoImagen.EQUIS){
                    cuadroFinal.setTipoImagen(TipoImagen.EQUIS);
                    jugador1.getTablero()[fila][columna] = 1;
                    tipoImagenResultado =jugador1.tresEnRaya(jugador2);
                    resultado(tipoImagenResultado,TipoImagen.EQUIS);
                    jugadorActual = TipoImagen.CIRCULO;
                    cambiarEstilos(TipoImagen.CIRCULO);
                }else if(jugadorActual == TipoImagen.CIRCULO){
                    cuadroFinal.setTipoImagen(TipoImagen.CIRCULO);
                    jugador2.getTablero()[fila][columna] = 1;
                    tipoImagenResultado =jugador2.tresEnRaya(jugador1);
                    resultado(tipoImagenResultado,TipoImagen.CIRCULO);
                    jugadorActual = TipoImagen.EQUIS;
                    cambiarEstilos(TipoImagen.EQUIS);
                }
                cuadroFinal.setDibujado(true);
                repaint();
            }
            @Override
            public void mouseReleased(MouseEvent e) {}
            @Override
            public void mouseEntered(MouseEvent e){} 
            @Override
            public void mouseExited(MouseEvent e){}
        
        };
        cuadro.addMouseListener(evento);
    }
    
    public void cambiarEstilos(TipoImagen jugadorAct){
        if (jugadorAct == TipoImagen.CIRCULO){
            FormTresEnRaya.imgJugadorEquis.setRuta(Ruta.JUGADORAUXILLAR);
            FormTresEnRaya.imgJugadorEquis.repaint();
            FormTresEnRaya.nombreJugadorEquis.setForeground(new Color (100,100,100,80));
          
            
            FormTresEnRaya.imgJugadorCirculo.setRuta(Ruta.JUGADORCIRCULO);
            FormTresEnRaya.imgJugadorCirculo.repaint();
            FormTresEnRaya.nombreJugadorCirculo.setForeground(new Color (255,200,255));
        }else if (jugadorAct == TipoImagen.EQUIS){
            FormTresEnRaya.imgJugadorCirculo.setRuta(Ruta.JUGADORAUXILLAR);
            FormTresEnRaya.imgJugadorCirculo.repaint();
            FormTresEnRaya.nombreJugadorCirculo.setForeground(new Color (100,100,100,80));
          
            
            FormTresEnRaya.imgJugadorEquis.setRuta(Ruta.JUGADOREQUIS);
            FormTresEnRaya.imgJugadorEquis.repaint();
            FormTresEnRaya.nombreJugadorEquis.setForeground(new Color (180,232,255));
 
        }
    
    }
    
    public void resultado(TipoImagen tipoImagenResultado,TipoImagen jugadorGanador){
        if(tipoImagenResultado == TipoImagen.EMPATE){
            System.out.println("empate");
            FormResultado formResultado = new FormResultado(TipoImagen.EMPATE,this);
                formResultado.setVisible(true);
        }else{
            if (tipoImagenResultado!=null){
                System.out.println("hay un ganador");
                Ruta.cambiarRutas(jugadorGanador);
                desactivarCuadros(true);
                FormResultado formResultado = new FormResultado(jugadorGanador, this);
                formResultado.setVisible(true);
            }
        }
    }
    
    public void reiniciarTablero(TipoImagen ganador){
        desactivarCuadros(false);
        borrarImagenes();
        if(ganador == TipoImagen.EQUIS){
            int puntajeNuevo = Integer.parseInt(FormTresEnRaya.puntajeEquis.getText())+1;
            FormTresEnRaya.puntajeEquis.setText(String.valueOf(puntajeNuevo));
        }else if(ganador == TipoImagen.CIRCULO){
            int puntajeNuevo = Integer.parseInt(FormTresEnRaya.puntajeCirculo.getText())+1;
            FormTresEnRaya.puntajeCirculo.setText(String.valueOf(puntajeNuevo));
        
        }
        if(turnoPartida==TipoImagen.EQUIS){
            jugadorActual = TipoImagen.CIRCULO;
            turnoPartida = TipoImagen.CIRCULO;
        
        }else if(turnoPartida==TipoImagen.CIRCULO){
            jugadorActual = TipoImagen.EQUIS;
            turnoPartida = TipoImagen.EQUIS;
        }
        cambiarEstilos(jugadorActual);
        jugador1.limpiar();
        jugador2.limpiar();
        repaint();
        
    }
    
    public int buscarFilaDisponible(int columna){
        for(int i = 3; i >= 0; i--){
            if(jugador1.getTablero()[i][columna] == 0 &&
               jugador2.getTablero()[i][columna] == 0){
                return i;
            }
        }
    return -1;
    }
    public Cuadro obtenerCuadro(int fila,int columna){
        for(Cuadro cuadro : cuadros){
            if(cuadro.getI() == fila &&
               cuadro.getJ() == columna){
                return cuadro;
            }
        }
    return null;
    }
    public void desactivarCuadros(boolean valor){
        for(Cuadro cuadro:cuadros){
            cuadro.setDibujado(valor);      
        }   
    }
    public void borrarImagenes(){
        for(Cuadro cuadro:cuadros){
            cuadro.setTipoImagen(null);
        }
    }

    public TipoImagen getJugadorActual() {
        return jugadorActual;
    }

    public void setJugadorActual(TipoImagen jugadorActual) {
        this.jugadorActual = jugadorActual;
    }   
    public ArrayList<Cuadro> getCuadros() {
        return cuadros;
    }

    public void setCuadros(ArrayList<Cuadro> cuadros) {
        this.cuadros = cuadros;
    }

    public int getAnchoCI() {
        return anchoCI;
    }

    public void setAnchoCI(int anchoCI) {
        this.anchoCI = anchoCI;
    }

    public int getAlturaCI() {
        return alturaCI;
    }

    public void setAlturaCI(int alturaCI) {
        this.alturaCI = alturaCI;
    }

    public int getMargen() {
        return margen;
    }

    public void setMargen(int margen) {
        this.margen = margen;
    }

    public Color getColorTablero() {
        return colorTablero;
    }

    public void setColorTablero(Color colorTablero) {
        this.colorTablero = colorTablero;
    }

    public Color getColorCI() {
        return colorCI;
    }

    public void setColorCI(Color colorCI) {
        this.colorCI = colorCI;
    }

    public Jugador getJugador1() {
        return jugador1;
    }

    public void setJugador1(Jugador jugador1) {
        this.jugador1 = jugador1;
    }

    public Jugador getJugador2() {
        return jugador2;
    }

    public void setJugador2(Jugador jugador2) {
        this.jugador2 = jugador2;
    }
            
            
}
