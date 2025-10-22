package projet.cpoo.Modele;

import java.util.concurrent.ConcurrentLinkedQueue;

/**
     * Classe des mots à manipuler / afficher sur JavaFX
     * @param words
     * @param ressource
*/
public class MotsVisible extends ConcurrentLinkedQueue<Mot> {
    
    private MotsSupply supply;
    private int visible_word;

    public MotsVisible(int words, MotsSupply ressource){

        this.supply = ressource;
        this.visible_word = words;

        for(int i = 0 ; i < words ; i++){

            this.add(ressource.pop());

        }

    }
    
    /** 
     * @return int
     */
    public int getVisible_word() {
        return visible_word;
    }

    public void addElement(){
       
        if(!this.supply.isEmpty()) this.add(this.supply.pop());
        
    }

    public void deleteElement(){

        this.remove(this.peek());        
        this.visible_word--;

    }
    
    public void incrementWordsAmount(){
        this.visible_word++;
    }

    
    /** 
     * @return String
     */
    @Override
    public String toString(){

        String result = "";

        for (Mot mot : this) {

            result = result + mot.toString() + " ";

            
        }

        return result;

    }

    
    /** 
     * @param i
     * @return Mot
     */
    public Mot wordatIndex(int i){

        int count = 0;
        Mot word = this.peek();

        for(Mot mot : this){
            if(count == i) return mot;
            count++;
        }
        return word;
        
    }
    
    /** 
     * @return MotsSupply
     */
    public MotsSupply getSupply() {
        return supply;
    }



    
}
