package projet.cpoo;

import org.junit.jupiter.api.Test;

import projet.cpoo.Modele.MotsSupply;
import projet.cpoo.Modele.Mot.Colors;
import projet.cpoo.Modele.MotsSupply.Mode;

import static org.junit.jupiter.api.Assertions.*;
/**
 * Test de la classe MotsSupply
 */
public class MotsSupplyTest {
   
    /**
     * Test de la methode create 
     */
    @Test
    void testCreate() {

        MotsSupply normal = MotsSupply.create(MotsSupply.repeat("test", 100), Mode.NORMAL);
        MotsSupply solo =  MotsSupply.create(MotsSupply.repeat("test", 100), Mode.SOLO);
        boolean resultatNormal = true;
        boolean resultatSolo = false;

        while(!normal.empty()){
           if (normal.pop().getColor() != Colors.WHITE){
           assertTrue(false);
           return ;
        }
            normal.pop();
        }
        
        while(!solo.empty()){
             if(solo.pop().getColor() == Colors.BLUE){
                resultatSolo = true;
             }
             solo.pop();
        }

        assertTrue(resultatNormal && resultatSolo);
    }   

    /**
     * Test de la methode generateRandomWords 
     */
    @Test
    void generateRandomWordsTest(){
        
        MotsSupply test= new MotsSupply(); 
        test.setLength(10);     
        String t = test.generateRandomWords();

      if(!t.isEmpty()){
        assertTrue(true);
      }else{
        assertFalse(false);
      }
    }
    
}
