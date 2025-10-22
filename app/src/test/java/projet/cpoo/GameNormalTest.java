package projet.cpoo;

import org.junit.jupiter.api.Test;

import projet.cpoo.Modele.GameNormal;
import projet.cpoo.Modele.MotsSupply;
import projet.cpoo.Modele.GameNormal.GameNormalBuilder;
import projet.cpoo.Modele.MotsSupply.Mode;

import static org.junit.jupiter.api.Assertions.*;


public class GameNormalTest {
    /**
     * Test de la methode endGame de la classe GameNormal
     */
    @Test
   void testEndGame() {

    GameNormal test =  new GameNormal();         
    test.endGame();     
       
    assertTrue(test.isGameEnded());

}
    /**
     * Test de la methode increaseSpeed de la classe GameNormal
     */
    @Test
    void testValidateWord() {
       
        GameNormalBuilder testbBuilder = new GameNormal.GameNormalBuilder();
                testbBuilder.withSupply(MotsSupply.create("test test test", Mode.NORMAL));
                testbBuilder.withWordNumber(3);
       
        GameNormal test = testbBuilder.build();
        GameNormalBuilder testbBuilder2 = new GameNormal.GameNormalBuilder();
        
        testbBuilder2.withSupply(MotsSupply.create("test test test test test test ", Mode.NORMAL));
        testbBuilder2.withWordNumber(3);
        
        GameNormal test2 = testbBuilder2.build();
        
        test.validateWord();
        test2.validateWord();
        
        boolean res = test.getWords().size() == 2 && test.getWords().getVisible_word() == 2 && test.getInput() == "" && 
                        test2.getWords().size() == 5 && test2.getWords().getVisible_word() == 3 && test2.getInput() == "";
        
        assertTrue(res);
    }
}
