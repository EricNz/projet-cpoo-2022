package projet.cpoo.Modele;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;
import java.util.Stack;
import java.util.stream.Collectors;
import java.util.stream.Stream;



public class MotsSupply extends Stack<Mot>{
    
    private int length;
    private int bonusfrequency = 0;
 
    public enum Mode {
        NORMAL,SOLO,MULTI
    }

    
    /** 
     * @param mot2
     */
    public void insert_atbottom(Mot mot2){
        
        if(this.empty()) {
            this.push(mot2);
        }

        else {
 
            Mot mot = this.peek();
            this.pop();
           
            insert_atbottom(mot2);

            this.push(mot);

        }

    }
    public void reverse(){

        if(this.size() > 0){
            Mot word = this.peek();
            this.pop();
            reverse();

            insert_atbottom(word);
        }

    }

    
    /** 
     * Methode permettant la géneration d'un String 
     * @return String
     */
    public String generateRandomWords(){
        String result = "";

        String fileName = "src/main/resources/words.txt";

        Random random = new Random();
        
        int r = random.nextInt(499- 1)+ 1;
        
        try {
           
            List<String> filecontent= Files.readAllLines(Path.of(fileName, ""));
            
            for(int i = 0; i < length ; i ++){
            
                result = result + filecontent.get(r) + " ";
                r = random.nextInt(499- 1)+ 1;
    
            }
        
        } catch (IOException e) {


        }
       return result;
    

    }

    
    /** 
     * Methode permettant la création d'un MotSupply en fonction du mode de jeu
     * @param test
     * @param mode
     * @return MotsSupply
     */
    public static MotsSupply create(String test,Mode mode){ 

        Stream<Mot> creation = (mode == Mode.NORMAL) ? Stream.of(test.split(" "))
        .map(str-> Mot.createMot(str)) :  (mode == Mode.SOLO) ? Stream.of(test.split(" ")).map(str-> Mot.createMotBW(str)) : Stream.of(test.split(" ")).map(str-> Mot.createMotRBW(str))  ;
        MotsSupply result = creation.collect(Collectors.toCollection(MotsSupply::new));
        result.reverse();

        return result;
    }
    
    /** 
     * @param length
     */
    public void setLength(int length) {
        this.length = length;
    }

    
    /** 
     * @param bonusfrequency
     */
    public void setBonusfrequency(int bonusfrequency) {
        this.bonusfrequency = bonusfrequency;
    }

    
    /** 
     * @return int
     */
    public int getBonusfrequency() {
        return bonusfrequency;
    }

    
    /** 
     * @param s
     * @param n
     * @return String
     */
    public static String repeat(String s ,int n){
        String res = "";
        if(n>0){
        while(n>0){
            res += s+" " ; 
        }
        }
        return res;
    }

}
