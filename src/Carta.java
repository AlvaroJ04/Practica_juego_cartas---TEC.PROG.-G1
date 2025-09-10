import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class Carta {

    private int indice;

    public Carta(Random r){
        indice = r.nextInt(52) + 1;
    }

    public JLabel mostrar(JPanel pnl, int x, int y){
        String archivoImagenes = "imagenes/CARTA" + indice + ".JPG";
        ImageIcon imgCarta = new ImageIcon(getClass().getResource(archivoImagenes));
        JLabel lblcarta = new JLabel();
        lblcarta.setIcon(imgCarta);
        lblcarta.setBounds(x, y, imgCarta.getIconWidth(), imgCarta.getIconHeight());

        lblcarta.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent me){
                JOptionPane.showMessageDialog(null, getNombre() + " de " + getPinta());
            }
        });

        pnl.add(lblcarta);
        return lblcarta;
    }
    public Pinta getPinta(){
        if (indice <= 13)
            return Pinta.TREBOL;
        else if (indice <= 26)
            return Pinta.PICA;
        else if (indice <= 39)
            return Pinta.CORAZON;
        else
            return Pinta.DIAMANTE;

    }

    public NombreCarta getNombre(){
        int residuo = indice % 13;
        int posicion = residuo == 0 ? 12 : residuo - 1;
        return NombreCarta.values()[posicion];
    }
}
