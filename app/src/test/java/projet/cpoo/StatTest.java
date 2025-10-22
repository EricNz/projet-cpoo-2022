package projet.cpoo;

import org.junit.jupiter.api.Test;

import projet.cpoo.Modele.Game;
import projet.cpoo.Modele.GameNormal;
import projet.cpoo.Modele.Stat;

import static org.junit.jupiter.api.Assertions.*;
/**
 * Test de la classe Stat
 */
public class StatTest {
    /**
     * Test de la méthode addtoTime 
     */
    @Test
    void testAddtoTime() {
        Game game = new GameNormal.GameNormalBuilder().build();
        Stat test = new Stat(game);
        boolean statut1 = test.getTime_inbetween().size() == 0; 
        test.addtoTime(10);
        boolean statut2 = test.getTime_inbetween().size() != 0;
        assertTrue(statut1 && statut2);      
    
    }
    /**
     * Test de la méthode increment_keytyped
     */
    @Test
    void testComputeAverage() {
        Game game = new GameNormal.GameNormalBuilder().build();
        Stat test = new Stat(game);
        test.addtoTime(10);
        test.addtoTime(20);
        test.addtoTime(30);
        test.computeAverage();
        boolean res = (int) test.getAverage() == 16;
        assertTrue(res);
    }
    /**
     * Test de la méthode computeSpeed
     */
    @Test
    void testComputePrecision() {
        Game game = new GameNormal.GameNormalBuilder().build();
        Stat test = new Stat(game);
        test.addtoTime(10);
        test.computeAverage();
        test.computePrecision();
        boolean res = test.getPrecision() == (int) 36 ;
        assertTrue(res);

    }
    /**
     * Test de la méthode computeRegularity
     */
    @Test
    void testComputeRegularity() {
        Game game = new GameNormal.GameNormalBuilder().build();
        Stat test = new Stat(game);
        test.setUseful_chars(10);
        int repeat = 20; 
        while(repeat > 0){
            test.increment_keytyped();
            repeat--;
        }
        boolean res = test.getRegularity() == 0.5 ;
        assertTrue(res);
    }

    /**
     * Test de la méthode computeSpeed
     */
    @Test
    void testComputeSpeed() {
        Game game = new GameNormal.GameNormalBuilder().build();
        Stat test = new Stat(game);
        test.setUseful_chars(10);
        test.setTime(60);
        test.computeSpeed();
        boolean res = test.getSpeed() == 2 ;
        assertTrue(res);
    }
   
    /**
     * Test de la méthode increment_keytyped
     */
    @Test
    void testIncrement_keytyped() {
        Game game = new GameNormal.GameNormalBuilder().build();
        Stat test = new Stat(game);
        boolean res1 = test.getKey_typed() == 0;
        test.increment_keytyped();
        boolean res2 = test.getKey_typed() != 0;    
        assertTrue(res1 && res2);
    }
    /**
     * Test de la méthode increment_usefulchars
     */
    @Test
    void testIncrement_usefulchars() {
        Game game = new GameNormal.GameNormalBuilder().build();
        Stat test = new Stat(game);
        test.getGame().setTime(40);
        test.increment_usefulchars();
        boolean res1 = test.getUseful_chars() == 1 && test.getTime() == 40;
        test.getGame().setTime(30);
        test.increment_usefulchars();
        boolean res2 = test.getUseful_chars() == 2 && test.getTime() == 30 && test.getTime_inbetween().getLast() == test.getTime_inbetween().getFirst() - test.getGame().getTime() ;
        assertTrue(res1 && res2);
    }
}
