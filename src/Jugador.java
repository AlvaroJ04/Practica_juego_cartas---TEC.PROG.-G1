import java.util.Random;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Jugador {

    private final int TOTAL_CARTAS = 10;
    private final int SEPARACION = 40;
    private final int MARGEN = 10;
    private Carta[] cartas = new Carta[TOTAL_CARTAS];
    private Random r = new Random();

    public void repartir() {
        for (int i = 0; i < TOTAL_CARTAS; i++) {
            cartas[i] = new Carta(r);
        }
    }

    public void mostrar(JPanel pnl) {
        pnl.removeAll();
        int posicion = MARGEN;
        JLabel[] lblCartas = new JLabel[TOTAL_CARTAS];
        int z = 0;
        for (Carta carta : cartas) {
            lblCartas[z] = carta.mostrar(pnl, posicion, MARGEN);
            posicion += SEPARACION;
            z++;
        }
        z = lblCartas.length - 1;
        for (JLabel lbl : lblCartas) {
            pnl.setComponentZOrder(lbl, z);
            z--;
        }

        pnl.repaint();
    }

    public String getGrupos() {
        String resultado = "";
        int[] contadores = new int[NombreCarta.values().length];

        // Contar cartas por nombre
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

        boolean hayGrupos = false;

        // Detectar pares y ternas
        for (int i = 0; i < contadores.length; i++) {
            if (contadores[i] == 2) {
                resultado += "Par de " + NombreCarta.values()[i] + "\n";
                hayGrupos = true;
            } else if (contadores[i] == 3) {
                resultado += "Terna de " + NombreCarta.values()[i] + "\n";
                hayGrupos = true;
            }
        }

        if (!hayGrupos) {
            resultado += "No se encontraron grupos\n";
        }

        // Calcular puntos con las cartas sobrantes
        int puntos = 0;
        resultado += "\nSobran:\n";
        for (Carta carta : cartas) {
            if (contadores[carta.getNombre().ordinal()] == 1) {
                resultado += carta.getNombre() + " de " + carta.getPinta() + "\n";
                puntos += valorCarta(carta.getNombre());
            }
        }

        
        resultado += "\nPuntos: " + puntos;

        return resultado;
    }

    
    private int valorCarta(NombreCarta nombre) {
        switch (nombre) {
            case AS:
            case JACK:
            case QUEEN:
            case KING:
            case DIEZ:
                return 10;
            case DOS:
                return 2;
            case TRES:
                return 3;
            case CUATRO:
                return 4;
            case CINCO:
                return 5;
            case SEIS:
                return 6;
            case SIETE:
                return 7;
            case OCHO:
                return 8;
            case NUEVE:
                return 9;
        }
        return 0;
    }

}
