import java.sql.SQLException;

import controller.PatientController;
import javax.swing.*;

void main() {
    SwingUtilities.invokeLater(()->{
        PatientController c = new PatientController() ;
        c.loadPatients();
        c.getM().setVisible(true);
    });
}