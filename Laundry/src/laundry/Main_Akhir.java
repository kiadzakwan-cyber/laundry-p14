
package laundry;

import javax.swing.SwingUtilities;
import laundry.FormLaundry_Akhir;

public class Main_Akhir {
    public static void main(String [ ] args) {
        SwingUtilities.invokeLater(new Runnable ( ) {

            public void run ( ) { //@Override
                new FormLaundry_Akhir ( ).setVisible (true);
            }
        }) ;
    }
}
