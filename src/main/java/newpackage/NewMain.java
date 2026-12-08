/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package newpackage;

import javax.swing.JFrame;
import javax.swing.JMenuBar;

/**
 *
 * @author JUAN
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       
        JFrame theWindow = new JFrame( "Titulo Frame" );
        theWindow.setVisible(true);
        JMenuBar cyanMenuBar = new JMenuBar();
        theWindow.setJMenuBar(cyanMenuBar);
        theWindow.setSize( 500, 450 );
        theWindow.setLocationRelativeTo(null);
        theWindow.setVisible(true);
    }
    
}
