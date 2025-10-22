package projet.cpoo.Modele;
/**
 * La classe Game est une classe abstraite qui permet de définir les méthodes communes à tous les jeux.
 */
public abstract class Game {
    /**
     * La classe Stat permet de stocker les statistiques du jeu.
     */
    private Stat statistique = new Stat(this);
    /**
     * La variable input permet de stocker la saisie de l'utilisateur.
     */
    private String input ="";
    /**
     * La variable word_number permet de stocker le nombre de mots qu'on peut saisir.
     */
    private int word_number;
    /**
     * La variable time permet de stocker le temps de jeu.
     */
    private int time;
    /**
     * La variable words permet de stocker les mots visible à saisir.
     */
    private MotsVisible words;
    /**
     *  La variable gameEnded permet de savoir si le jeu est terminé.
     */ 
    private volatile boolean gameEnded = false;
    /**
     * La variable index permet de stocker l'index de la lettre saisie.
     */
    private int index = 0;
    /**
     * La méthode abstraite validateWord permet de valider le mot saisi.
     */

    abstract public void validateWord();
    /**
     * La méthode generateScore permet de générer le score du jeu.
     */
    public void generateScore(){

        statistique.computeSpeed();
        statistique.computeRegularity();
        
        statistique.computeAverage();
        statistique.computePrecision();


    }
    /**
     * la methode getStatisque permet de récupérer les statistiques du jeu.
     * @return les statistiques du jeu.
     */
    public Stat getStatistique() {
        return statistique;
    }
    /**
     * La mehode getTime permet de récupérer le temps de jeu.
     * @return le temps de jeu.
     */
    public int getTime() {
        return time;
    }

    /**
     * La méthode getWordNumber permet de récupérer le nombre de mots qu'on peut saisir.
     * @return le nombre de mots qu'on peut saisir.
     */
     
    public int getWordNumber(){
        return word_number;
    }
    /**
     * La méthode clearInput permet de vider la saisie de l'utilisateur.
     */
    public void clearInput(){
        this.input = "";
    }

    /**
     * La méthode setStatistique permet de modifier les statistiques du jeu.
     * @param statistique
     */
    public void setStatistique(Stat statistique) {
        this.statistique = statistique;
    }

    /**
     * La méthode setTime permet de modifier le temps de jeu.
     * @param time
     */
    public void setTime(int time) {
        this.time = time;
    }

    /**
     * La méthode setWord_number permet de modifier le nombre de mots qu'on peut saisir.
     * @param word_number
     */
    public void setWord_number(int word_number) {
        this.word_number = word_number;
    }
    /**
     * La méthode setWords permet de modifier les mots visible à saisir.
     * @param words
     */
    public void setWords(MotsVisible words) {
        this.words = words;
    }

    /**
     * La méthode setInput permet de modifier la saisie de l'utilisateur.
     * @return
     */
    public String getInput(){
        
        String copy = this.input;
        return copy;
    }
    /**
     * La méthode getIndex permet de récupérer l'index de la lettre saisie.
     * @return un entier qui  est l'index de la lettre saisie.
     */
    public int getIndex() {
        return index;
    }
    /**
     * La méthode checkMotsChar permet de vérifier si la lettre saisie est correcte.
     * @return un booléen qui indique si la lettre saisie est correcte.
     */
    public boolean checkMotsChar(){
        if(!words.isEmpty()) {
            if(input.length() > words.peek().toString().length()) return false;
            return words.peek().checkLetter(input.charAt(index - 1), index-1);
        }
        return false;
    }

    /**
     * La méthode incrementIndex permet d'incrémenter l'index de la lettre saisie.
     */
    public void incrementIndex() {
        this.index++;
    }
    /**
     * La méthode decrementIndex permet de décrémenter l'index de la lettre saisie.
     */
     
    public void decrementIndex() {
        if(index != 0) this.index--;
        
    }
    /**
     * La méthode resetIndex permet de réinitialiser l'index de la lettre saisie.
     */
    public void resetIndex(){
        this.index= 0;
    }
    /**
     * La méthode setInput permet de modifier la saisie de l'utilisateur.
     * @param s
     */
    public void setInput(String s){
        this.input = s;
    }
    /**
     * La méthode removeLastChar permet de supprimer la dernière lettre saisie.
     */
    public void removeLastChar(){
        if(input.length() > 0) input = input.substring(0, input.length()-1);
    }
    
    /**
     * La méthode deleteInputChar permet de supprimer le dernier caractère saisie.
     */
    public void deleteInputChar(){
        decrementIndex();
        removeLastChar();
    }
    /**
     * La méthode updateStat permet de mettre à jour les statistiques du jeu.
     */
    public void updateStat(){
        incrementIndex();
        this.statistique.increment_keytyped();
                
        if(checkMotsChar()){
        
            this.statistique.increment_usefulchars();
        
        }
    }
    /**
     * La méthode getWords permet de récupérer les mots visible à saisir.
     * @return les mots visible à saisir.
     */
    public MotsVisible getWords(){
        return words;
    }
    /**
     * La méthode isGameEnded permet de savoir si le jeu est terminé.
     * @return un booléen qui indique si le jeu est terminé.
     */
    public boolean isGameEnded() {
        return gameEnded;
    }
    /**
     * La méthode endGame permet de terminer le jeu.
     */
    public void endGame(){
        this.gameEnded = true;
        generateScore();
    }


}
