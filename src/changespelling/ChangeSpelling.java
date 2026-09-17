/*Contributor
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package changespelling;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class ChangeSpelling {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         String newSent = "", sent = JOptionPane.showInputDialog("Enter the sentence");
         sent = sent + " ";
      
         int pos = sent.indexOf("or ");
      
         while(pos >= 0)
         {
            newSent = newSent + sent.substring(0,pos);
            newSent = newSent + "our ";
            sent = sent.substring(pos+3);
            pos = sent.indexOf("or ");
         }
            
         newSent+= sent;
         System.out.println ("The new sentence is :" + newSent);	
    }
    
}
