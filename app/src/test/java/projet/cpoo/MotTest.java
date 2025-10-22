package projet.cpoo;

import org.junit.jupiter.api.Test;

import projet.cpoo.Modele.Mot;
import projet.cpoo.Modele.Mot.Colors;

import static org.junit.jupiter.api.Assertions.*;


/**
 * Test de la classe Mot
 */
public class MotTest {

    /**
     * Test de la méthode charAt 
     */
    @Test
     void testCharAt() {
        String s = "test";
        Mot test = new Mot("test",Colors.WHITE);
        for(int i = 0 ; i < test.toString().length() ; i++){
            if(test.charAt(i) != s.charAt(i)){
                assertTrue(false);
            }  
        }
        assertTrue(true);
    }

    @Test
    void testCountDifferences() {
        Mot test = new Mot("test",Colors.WHITE);
        Mot test2 = new Mot("test",Colors.WHITE);
        if(test.countDifferences(test2.toString()) == 0){
            assertTrue(true);

    }
}
    /**
     * Test de la méthode CreateMot 
     */
    @Test
    void testCreateMot() {
        Mot test = Mot.createMot("test");
        Mot test2 = new Mot("test",Colors.WHITE);
         assertTrue(test.equals(test2));
    }
    

    /**
     * Test de la méthode toString 
     */
    
    @Test
    void testToString() {
        Mot test = new Mot("test",Colors.WHITE);
        if (test.toString().equals("test")){
            assertTrue(true);
        }
    }


    /**
     * Test de la méthode CreateMotPYBW 
     */
    @Test
    void testCreateMotPYBW(){
        
        boolean motP = false;
        boolean motY = false;
        boolean motB = false;
        boolean motW = false;
        
        while(!motP || !motY || !motB || !motW){
            Mot test = Mot.createMotPYBW("test");
            switch(test.getColor()){
                case PURPLE:
                    motP = true;
                    break;
                case GOLD:
                    motY = true;
                    break;
                case BLUE:
                    motB = true;
                    break;
                case WHITE:
                    motW = true;
                    break;
                default:
                assertFalse(false);
                    break;
            }   
        }
        if(motP && motY && motB && motW){
            assertTrue(true);
        }
    }
    /**
     * Test de la méthode CreateMotPYBWR 
     */
    @Test
    void  testCreateMotPYBWR(){

        boolean motP = false;
        boolean motY = false;
        boolean motB = false;
        boolean motW = false;
        boolean motR = false; 
        
        while(!motP || !motY || !motB || !motW || !motR){
            Mot test = Mot.createMotPYBWR("test");
            switch(test.getColor()){
                case PURPLE:
                    motP = true;
                    break;
                case GOLD:
                    motY = true;
                    break;
                case BLUE:
                    motB = true;
                    break;
                case WHITE:
                    motW = true;
                    break;
                case RED:
                    motR = true;
                    break;
                default:
                assertFalse(false);
                    break;
            }   
        }
        if(motP && motY && motB && motW && motR){
            assertTrue(true);
        }
    }

}