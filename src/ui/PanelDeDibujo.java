/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import figuras.Figura;
import figuras.Linea;
import figuras.Trazo;
import figuras.Rectangulo;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.JPanel;

/**
 *
 * @author josearielpereyra
 */
public class PanelDeDibujo extends JPanel {

    public enum TipoFigura {
        LINEA, TRAZO, RECTANGULO
    }

    ArrayList<Figura> figuras = new ArrayList<>();
    ArrayList<Figura> figurasRehacer = new ArrayList<>();
    Figura figuraActual;

    private int grosorActual = 3;

    private TipoFigura tipoActual = TipoFigura.TRAZO;
    private boolean rellenarFigura = false;

    public PanelDeDibujo() {
        setBackground(Color.LIGHT_GRAY);
        MouseAdapter manejador = new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {
                switch (tipoActual) {
                    case LINEA:
                        figuraActual = new Linea(e.getPoint());
                        break;
                    case RECTANGULO:
                        figuraActual = new Rectangulo(e.getPoint(), rellenarFigura);
                        break;
                    case TRAZO:
                    default:
                        figuraActual = new Trazo();
                        break;
                }
                figuraActual.setGrosor(grosorActual);
                figuras.add(figuraActual);
                figurasRehacer.clear();
                repaint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                figuraActual.actualizar(e.getPoint());
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                figuraActual = null; // Suelta la figura al terminar de dibujar
            }
        };
        addMouseListener(manejador);
        addMouseMotionListener(manejador);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Figura figura : figuras) {
            figura.dibujar(g);
        }
    }

    public void setTipoActual(TipoFigura tipo) {
        this.tipoActual = tipo;
    }

    public void setRellenarFigura(boolean rellenar) {
        this.rellenarFigura = rellenar;
    }

    public void setGrosorActual(int grosor) {
        this.grosorActual = grosor;
    }

    public void Limpiar() {
        figuras.clear();
        figurasRehacer.clear();
        repaint();
    }

    public void deshacer() {
        if (figuras != null && !figuras.isEmpty()) {
            //figuras.remove(figuras.size()-1);
            Figura ultimaFigura = figuras.remove(figuras.size() - 1);
            figurasRehacer.add(ultimaFigura);
            repaint();
        }
    }

    public void rehacer() {
        if (figurasRehacer != null && !figurasRehacer.isEmpty()) {
            Figura figuraARestaurar = figurasRehacer.remove(figurasRehacer.size() - 1);
            figuras.add(figuraARestaurar);
            repaint();
        }

<<<<<<< Updated upstream
=======
    public Figura getUltimaFigura() {
        if (figuras == null || figuras.isEmpty()) {
            return null;
        }
        return figuras.get(figuras.size() - 1);
    }

    public void quitarFigura(Figura figura) {
        if (figura == null || figuras == null) {
            return;
        }
        if (figuras.remove(figura)) {
            if (figuraSeleccionada == figura) {
                figuraSeleccionada = null;
            }
            repaint();
        }
    }

    public void agregarFiguraExistente(Figura figura) {
        if (figura == null) {
            return;
        }
        if (!figuras.contains(figura)) {
            figuras.add(figura);
            recortesFiguras.putIfAbsent(figura,
                    new Area(new Rectangle(0, 0, Math.max(1, getWidth()), Math.max(1, getHeight()))));
        }
        figuraSeleccionada = null;
        repaint();
    }

    public void setOpacidad(int opacidad) {
        this.opacidadActual = opacidad / 100.0f;
        if (figuraSeleccionada != null) {
            figuraSeleccionada.setOpacidad(this.opacidadActual);
            repaint();
        }
    }

    public void recortarAlTamano(int nuevoAncho, int nuevoAlto) {
        Area nuevoLimite = new Area(new Rectangle(0, 0, Math.max(0, nuevoAncho), Math.max(0, nuevoAlto)));

        for (Figura figura : figuras) {
            Area areaFigura = recortesFiguras.get(figura);
            if (areaFigura == null) {
                areaFigura = new Area(nuevoLimite);
                recortesFiguras.put(figura, areaFigura);
            } else {
                areaFigura.intersect(nuevoLimite);
            }
        }

        for (Figura figura : figurasRehacer) {
            Area areaFigura = recortesFiguras.get(figura);
            if (areaFigura != null) {
                areaFigura.intersect(nuevoLimite);
            }
        }
    }

    public Map<Figura, Area> obtenerCopiaRecortes() {
        Map<Figura, Area> copia = new IdentityHashMap<>();
        for (Map.Entry<Figura, Area> entrada : recortesFiguras.entrySet()) {
            Area area = entrada.getValue();
            copia.put(entrada.getKey(), area != null ? new Area(area) : null);
        }
        return copia;
    }

    public void restaurarRecortes(Map<Figura, Area> recortes) {
        recortesFiguras.clear();
        if (recortes != null) {
            for (Map.Entry<Figura, Area> entrada : recortes.entrySet()) {
                Area area = entrada.getValue();
                recortesFiguras.put(entrada.getKey(), area != null ? new Area(area) : null);
            }
        }
        repaint();
    }

    public void setColor(Color color) {
        if (color != null) {
            this.colorActual = color;
            if (figuraSeleccionada != null) {
                figuraSeleccionada.setColor(color);
                repaint();
            }
        }
    }

    public Color getColor() {
        return colorActual;
    }

    public void cargarImagen(java.awt.image.BufferedImage imagen) {
        if (imagen != null) {
            this.imagenFondo = imagen;
            this.repaint();
        }
    }

    public ArrayList<Figura> obtenerCopiaFiguras() {
        return new ArrayList<>(this.figuras);
    }

    public void restaurarFiguras(ArrayList<Figura> figurasGuardadas) {
        this.figuras.clear();
        this.figuras.addAll(figurasGuardadas);
        this.figuraSeleccionada = null;
        this.repaint();
    }

    public java.awt.image.BufferedImage getImagenFondo() {
        return this.imagenFondo;
    }

    public void setImagenFondoDirecto(java.awt.image.BufferedImage img) {
        this.imagenFondo = img;
        this.repaint();
>>>>>>> Stashed changes
    }
}
