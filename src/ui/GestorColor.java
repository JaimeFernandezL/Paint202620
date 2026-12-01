package ui;

import java.awt.Color;

/**
 * Gestiona el color actual de dibujo y lo propaga al lienzo. No modifica las
 * clases existentes; solo se conecta con PanelDeDibujo.
 */
public class GestorColor {

    private Color colorActual = Color.BLACK;
    private Color colorAnterior = Color.BLACK;
    private PanelDeDibujo lienzo;

    public boolean abrirSelector(java.awt.Component padre) {
        java.awt.Color c = javax.swing.JColorChooser.showDialog(
                padre, "Seleccionar color", colorActual);
        if (c != null) {
            cambiarColor(c);
            return true;
        }
        return false;
    }

    public GestorColor(PanelDeDibujo lienzo) {
        this.lienzo = lienzo;
        aplicar();
    }

    public Color getColorActual() {
        return colorActual;
    }

    public Color getColorAnterior() {
        return colorAnterior;
    }

    public void seleccionarColorAnterior() {
        Color temporal = colorActual;
        colorActual = colorAnterior;
        colorAnterior = temporal;
        aplicar();
    }

    public void conectarCuadros(javax.swing.JPanel actual,
            javax.swing.JPanel anterior) {

        final javax.swing.border.Border bordeSeleccionado
                = javax.swing.BorderFactory.createLineBorder(Color.GRAY, 2);
        final javax.swing.border.Border bordeNormal
                = javax.swing.BorderFactory.createBevelBorder(
                        javax.swing.border.BevelBorder.RAISED);

        actual.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                cambiarColor(actual.getBackground());
                actual.setBorder(bordeSeleccionado);
                anterior.setBorder(bordeNormal);
            }
        });

        anterior.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                seleccionarColorAnterior();

                actual.setBackground(colorActual);
                anterior.setBackground(colorAnterior);

                anterior.setBorder(bordeSeleccionado);
                actual.setBorder(bordeNormal);
            }
        });
    }

    /**
     * Cambia el color actual. Si es igual al actual, no hace nada. Si es
     * distinto, guarda el anterior y lo aplica al lienzo.
     */
    public void cambiarColor(Color nuevo) {
        if (nuevo == null || nuevo.equals(colorActual)) {
            return;
        }
        colorAnterior = colorActual;
        colorActual = nuevo;
        aplicar();
    }

    private void aplicar() {
        if (lienzo != null) {
            lienzo.setColor(colorActual);
        }
    }

    public void setLienzo(PanelDeDibujo lienzo) {
        this.lienzo = lienzo;
        aplicar();
    }
}
