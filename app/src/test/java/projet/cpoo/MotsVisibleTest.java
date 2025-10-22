package projet.cpoo;

import org.junit.jupiter.api.Test;

import projet.cpoo.Modele.Mot;
import projet.cpoo.Modele.MotsSupply;
import projet.cpoo.Modele.MotsVisible;
import projet.cpoo.Modele.Mot.Colors;

import static org.junit.jupiter.api.Assertions.*;

public class MotsVisibleTest {
    /***
     * Test de la methode addElement de la classe MotsVisible
     */
    @Test
    void testAddElement(){

        MotsSupply supply = new MotsSupply();
        MotsVisible test = new MotsVisible(1,supply);
        boolean res1 = test.isEmpty();
        test.getSupply().insert_atbottom(new Mot("test",Colors.WHITE));
        test.addElement();
        boolean res2 = !test.isEmpty();
       
        assertTrue(res1 && res2);
        
    }
    /**
     * Test de la methode deleteElement de la classe MotsVisible
     */
    @Test
    void testDeleteElement() {
        MotsSupply supply = new MotsSupply();
        MotsVisible test = new MotsVisible(1,supply);
        test.getSupply().insert_atbottom(new Mot("test",Colors.WHITE));
        boolean res1 = !test.isEmpty();
        test.deleteElement();
        boolean res2 = test.isEmpty();
      
        assertTrue(res1 && res2);
}

}
