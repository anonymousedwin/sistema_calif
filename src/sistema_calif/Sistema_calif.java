package sistema_calif;
import javax.swing.JOptionPane;

/**
 *
 * @author edwin
 */
public class Sistema_calif {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       float califEst;
        
        califEst = Float.parseFloat(JOptionPane.showInputDialog("Introduce la calificación del Estudiante \n en un rango de 0 al 100" ));


        if (califEst < 0 || califEst > 100) {
            JOptionPane.showMessageDialog(null, "Calificación invalida. Debe estar entre 0 y 100.");

        } else {

            if (califEst >= 90) {
                JOptionPane.showMessageDialog(null, "EXCELENTE");
            } else if (califEst >= 80) {
                JOptionPane.showMessageDialog(null, "MUY BUENA");
            } else if (califEst >= 70) {
                JOptionPane.showMessageDialog(null, "BUENA");
            } else if (califEst >= 60) {
                JOptionPane.showMessageDialog(null, "SUFICIENTE");
            } else {
                JOptionPane.showMessageDialog(null, "REPROBATORIA");
            }
        }

        JOptionPane.showMessageDialog(null, "El alumno tuvo una calificación "+ califEst);
    }
  }
    
    

