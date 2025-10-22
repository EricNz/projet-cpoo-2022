package projet.cpoo.Modele;

import java.util.Random;


public class Mot {
    public enum Colors{
         WHITE, BLUE, RED, PURPLE, GOLD;
    }
    
    
    private String content;
    private Colors color;

    public Mot(String content,Colors color){

        this.content = content;
        this.color = color;

    }
    
    
    /** 
     * @param content
     * @return Mot
     */
    public static Mot createMot(String content){

        return new Mot(content,Colors.WHITE);

    }

     /**
     * Methode qui permet de créer un mot avec une couleur aléatoire avec une probabilité de 15% de rouge, 15% de bleu, 10% de violet et 5% de jaune
     * @param content
     * @return Mot avec une couleur aléatoire
     */
     
     public static Mot createMotPYBWR(String content){
        
        Mot mot = createMot(content);
        Random alea = new Random();
        
        int res = alea.nextInt(100); 
        
        if(res <15){  
           mot.setColor(Colors.RED);
        }
        if(res >=15 && res <30 ){
            mot.setColor(Colors.BLUE);
        }
        if(res >= 30 && res < 40){
            mot.setColor(Colors.PURPLE);
        }
        if(res >=40 && res<45){
            mot.setColor(Colors.GOLD);
        }

        return mot;
    }

    /**
     * Methode qui permet de créer un mot avec une couleur aléatoire avec une probabilité de 20% de bleu, 20% de violet et 10% de jaune
     * @param content
     * @return Mot avec une couleur aléatoire
     */
    public static Mot createMotPYBW(String content){ 
        
        Mot mot = createMot(content);
        Random alea = new Random();
        
        int res = alea.nextInt(100); 
        
        if(res <20 ){ 
           mot.setColor(Colors.BLUE);
        } 
         if(res >= 20 && res < 40){
            mot.setColor(Colors.PURPLE);
        }
        if(res >=40 && res<50){
            mot.setColor(Colors.GOLD);
        }
        return mot;
    }

    
    /** 
     * @return String
     */
    public String toString(){
        return content;
    }
    
    /** 
     * @return Colors
     */
    public Colors getColor(){
        return color;
        
    }
    
    /** 
     * @param i
     * @return char
     */
    public char charAt(int i){
        return content.charAt(i);

    }

    
    /** 
     * @param c
     * @param i
     * @return boolean
     */
    public boolean checkLetter(char c,int i){
        return c == this.charAt(i);
    }

    
    /** 
     * @param s
     * @return boolean
     */
    public boolean checkString(String s){
        return s.equals(this.content);
    }

    
    /** 
     * Methode compte le nombre de différence entre le string et le contenu
     * @param s
     * @return int
     */
    public int countDifferences(String s){

        int count = this.content.length();
        int length = s.length() <= this.content.length() ? s.length() : this.content.length(); 

        for(int i = 0 ; i < length ; i++ ){

            if(s.charAt(i) == this.content.charAt(i) ){
                
                count--;
           
            }
        }
       
        return count;

    }
    
    /** 
     * @param color
     */
    public void setColor(Colors color) {
        this.color = color;
    }

    
    /** 
     * @param content
     * @return Mot
     */
    public static Mot createMotRBW(String content){
        Mot mot = createMot(content);
        Random alea = new Random();
        int res = alea.nextInt(10); 
        if(res <2){   // 2/10 chance d'etre rouge et  2/10 chance d'etre bleu
           mot.setColor(Colors.RED);
        }
        if(res >=2 && res <4 ){
            mot.setColor(Colors.BLUE);
        }
        return mot;
    }


    
    /** 
     * Créer un mot de couleur en fonction du résultat de random
     * @param content
     * @return Mot
     */
    public static Mot createMotBW(String content){ 
        Mot mot = createMot(content);
        Random alea = new Random();
        int res = alea.nextInt(10); 
        if(res <2 ){  //  2/10 chance d'etre bleu
           mot.setColor(Colors.BLUE);
        }
        return mot;
    }
    
    
    /** 
     * @return String
     */
    public String showColor(){
        return (this.color == Colors.RED) ? "RED" : (this.color == Colors.BLUE) ? "BLUE " : "WHITE" ;
    }

    
    /** 
     * @param m
     * @return boolean
     */
    public boolean equals(Mot m){
        return this.content.equals(m.content) && this.color == m.color;
    }



}
