package projet.cpoo.Modele;

import java.util.LinkedList;

/**
 * Classe qui permet de calculer les statistiques du joueur à la fin de la partie 
 * à l'aide d'un objet de type Game, elle permet de calculer la vitesse, la régularité et la précision du joueur
 * 
 * @author Nzaba Eric && Camara Ibrahime
 * 
 *
 */

public class Stat {

    Game game;
    private int useful_chars = 0; 
    private int key_typed = 0;

    private int time;
    
    private LinkedList<Integer> time_inbetween  = new LinkedList<>(); 
    
    private float average;              

    private float speed;
    private float regularity;
    private float precision;


    public Stat(Game game){
        this.game = game;

    }
    
    /** 
     * @return float
     */
    public float getSpeed() {
        return speed;
    }

    
    /** 
     * @return float
     */
    public float getRegularity() {
        return regularity;
    }

    
    /** 
     * @return float
     */
    public float getPrecision() {
        return precision;
    }

    public void increment_usefulchars(){
        useful_chars++;
        if(useful_chars%2 ==0) {
            int first_char = time_inbetween.removeLast();
            time_inbetween.addLast(first_char - game.getTime());
        }
        else{
            addtoTime(game.getTime());

        }
    }
    public void increment_keytyped(){
        key_typed++;
     
    }

    public void computeSpeed(){

        float time_inmin = (float) time / 60;
        
        this.speed = (float) (useful_chars / time_inmin);
        this.speed = (float) this.speed/ 5;

    }

    public void computeRegularity(){

        this.regularity = (float) useful_chars/key_typed;


    }

    
    /** 
     * @param time
     */
    public void addtoTime(int time){

        time_inbetween.add(time);

    }

    public void computeAverage(){

        for (Integer integer : time_inbetween) {
            this.average += integer;
        }

        this.average = this.average/time_inbetween.size();

    }
    
    public void computePrecision(){

        for (Integer integer : time_inbetween) {

            this.precision += Math.pow(Math.abs(integer - average),2);
            
        }

        this.precision = (float) this.precision/time_inbetween.size();

    }
    
    /** 
     * @param time
     */
    public void setTime(int time) {
        this.time = time;
    }

    
    /** 
     * @return Game
     */
    public Game getGame() {
        return game;
    }

    
    /** 
     * @return LinkedList<Integer>
     */
    public LinkedList<Integer> getTime_inbetween() {
        return time_inbetween;
    }

    
    /** 
     * @return float
     */
    public float getAverage() {
        return average;
    }

    
    /** 
     * @return int
     */
    public int getKey_typed() {
        return key_typed;
    }
    
    /** 
     * @return int
     */
    public int getTime() {
        return time;
    }

    
    /** 
     * @return int
     */
    public int getUseful_chars() {
        return useful_chars;
    }
    
    
    /** 
     * @param useful_chars
     */
    public void setUseful_chars(int useful_chars) {
        this.useful_chars = useful_chars;
    }

    
}
