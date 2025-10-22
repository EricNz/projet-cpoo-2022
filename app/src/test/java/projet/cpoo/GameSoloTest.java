package projet.cpoo;

import org.junit.jupiter.api.Test;

import projet.cpoo.Modele.GameSolo;
import projet.cpoo.Modele.MotsSupply;
import projet.cpoo.Modele.GameSolo.GameSoloBuilder;
import projet.cpoo.Modele.MotsSupply.Mode;

import static org.junit.jupiter.api.Assertions.*;
/**
 * Test de la classe GameSolo
 */
public class GameSoloTest {
    /**
     * Test de la méthode endGame 
     */
    @Test
    void testEndGame() {

        GameSolo test = new GameSolo.GameSoloBuilder().build(); 

        boolean statut1 =  test.isGameEnded() == false ;
        test.endGame();
        boolean statut2 = test.isGameEnded() == true ;
        assertTrue(statut1 && statut2);
    }

    /**
     * Test de la méthode validateWord
     */
    @Test
    void testValidateWord() {
        
        GameSoloBuilder testbBuilder = new GameSolo.GameSoloBuilder();
                testbBuilder.withSupply(MotsSupply.create("test test test", Mode.SOLO));
                testbBuilder.withWord_Number(3);
                testbBuilder.withVie(3);
        GameSolo test = testbBuilder.build();
        String s1 = "test";
        test.setInput(s1);

        GameSoloBuilder testBuilder2 = new GameSolo.GameSoloBuilder();
        testBuilder2.withSupply(MotsSupply.create("test test test test test test ", Mode.SOLO));
        testBuilder2.withWord_Number(3);
        testBuilder2.withVie(6);
        GameSolo test2 = testBuilder2.build();
        test2.setInput("teeeeeest");

        test.validateWord();
        test2.validateWord();
        int vie_before = test.getVie().intValue();
        boolean res1  = test.getWords().size() == 2 && test.getWords().getVisible_word() == 2 && test.getInput() == "" &&
                      (test.getValidated_words() == 1 && test.getVie().intValue() == 3 || test.getValidated_words() == 1 && test.getVie().intValue() == vie_before + s1.length()) ;

        boolean res2 = test2.getWords().size() == 5 && test2.getWords().getVisible_word() == 3 && test2.getInput() == "" &&
                        (test2.getValidated_words() == 0 && test2.getVie().intValue() == 2) ;
       
                        assertTrue(res1 && res2);
    }

}
