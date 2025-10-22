package projet.cpoo.Modele;

import java.util.concurrent.atomic.AtomicInteger;
/**
 * La classe GameSolo est une classe hérité de la classe Game qui permet de définir les méthodes spécifiques au jeu solo.
 */
 
public class GameSolo extends Game {
    /**
     * L'attribut vie permet de stocker le nombre de vies. La variable doit être accessible par tout les threads car si elle est a 0 on tue tt les threads
     */
    private AtomicInteger vie;
    /**
     * L'attribut fixedspeed permet de stocker la vitesse de défilement des mots.
     */
    private int fixedspeed;
    /**
     * L'attribut bonusfrequency permet de stocker la fréquence des bonus.
     */ 
    private int bonusfrequency;
    /**
     * L'attribut niveau permet de stocker le niveau du jeu.
     */
    private int niveau;
    /**
     * L'attribut validated_words permet de stocker le nombre de mots validés.
     */
    private int validated_words = 0;
    /**
     * La sous-classe GameSoloBuilder permet de construire un objet de type GameSolo.
     */
    public static class GameSoloBuilder{
        /**
         * L'attribut vie permet de stocker le nombre de vies. La variable doit être accessible par tout les threads car si elle est a 0 on tue tt les threads
         */
        private AtomicInteger vie = new AtomicInteger(30);
        /**
         * L'attribut fixedspeed permet de stocker la vitesse de défilement des mots.
         */
        private volatile int fixedspeed = 0;
        /**
         * L'attribut bonusfrequency permet de stocker la fréquence des bonus.
         */
        private int bonus_frequency;
        /**
         * L'attribut supply permet de stocker le fournisseur de mots.
         */
        private MotsSupply supply;
        /**
         * L'attribut time permet de stocker le temps de jeu.
         */
         
        private int time;
        /**
         * L'attribut input permet de stocker le mot saisi par l'utilisateur. 
         */
        private String input ="";
        /**
         * L'attribut word_number permet de stocker le nombre de mots qu'on peut saisir.
         */
        private int word_number;

        /**
         * La méthode withTime permet de définir le temps de jeu.
         * @param time
         * @return un objet de type GameSoloBuilder.
         */
        public GameSoloBuilder withTime(int time){
            this.time=time;
            return this;

        }
        /**
         * La méthode withSupply permet de définir le fournisseur de mots.
         * @param supply
         * @return un objet de type GameSoloBuilder.
         */
        public GameSoloBuilder withSupply(MotsSupply supply){
            this.supply = supply;
            return this;

        }
        /**
         * La méthode withBonusFrequency permet de définir la fréquence des bonus.
         * @param bonus
         * @return un objet de type GameSoloBuilder.
         */
        public GameSoloBuilder withBonusFrequency(int bonus){
            this.bonus_frequency = bonus;
            return this;

        }
        /**
         * La méthode withFixedSpeed permet de définir la vitesse de défilement des mots.
         * @param speed
         * @return un objet de type GameSoloBuilder.
         */
        public GameSoloBuilder withFixedSpeed(int speed){
           
            this.fixedspeed = speed;
            return this;
        }
        /** 
         * LA methode withVie permet de définir le nombre de vies.
         * @param lifepoints
         * @return un objet de type GameSoloBuilder.
         */
        public GameSoloBuilder withVie(int lifepoints){
            this.vie = new AtomicInteger(lifepoints);
            return this;

        }
        /**
         * La methode withWord_Number permet de définir le nombre de mots qu'on peut saisir.
         * @param num
         * @return un objet de type GameSoloBuilder.
         */
        public GameSoloBuilder withWord_Number(int num){
            this.word_number = num;
            return this;

        }
        /**
         * La méthode build permet de construire un objet de type GameSolo.
         * @return un objet de type GameSolo.
         */
        public GameSolo build(){
            GameSolo g = new GameSolo();
            g.setWords(new MotsVisible(word_number,this.supply));
            g.fixedspeed = fixedspeed;
            g.vie = this.vie;
            g.setTime(time);
            g.setWord_number(word_number);
            return g;
        }

    }
    /**
     * La méthode increaseSpeed permet d'augmenter la vitesse de défilement des mots.
     */
    public void increaseSpeed(){
        this.fixedspeed += 2;
    }
    /**
     * La methode checkWordsAmount permet de vérifier le nombre de mots visibles.
     */
    public void checkWordsAmount(){

        MotsVisible words = getWords();

        if(words.getVisible_word() <= getWordNumber()/2){
           
            words.addElement();
            words.incrementWordsAmount();
            if(words.isEmpty()) endGame();

        } 
    }
    /**
     * La methode getVie permet de retourner le nombre de vies.
     * @return un objet de type AtomicInteger.
     */
    public AtomicInteger getVie() {
        return vie;
    }
    /**
     * La methode getNiveau permet de retourner le niveau.
     * @return un entier correspondant au niveau.
     */
    public int getNiveau() {
        return niveau;
    }
    /**
     * La methode setNiveau permet de définir le niveau.
     * @param niveau
     */
    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }
    /** 
     * la methode getValidated_words permet de retourner le nombre de mots validés.
    */
    public int getValidated_words() {
        return validated_words;
    }
    /**
     * La methode validateWord permet de valider un mot.
     */
    @Override
    public void validateWord() {

        MotsVisible words = getWords();

        if(!words.isEmpty()){

        if(words.peek().checkString(this.getInput())) {

         if(words.peek().getColor() == Mot.Colors.BLUE) this.vie.addAndGet(words.peek().toString().length());
         if(words.peek().getColor() == Mot.Colors.GOLD) this.vie.addAndGet(words.peek().toString().length()*2);

            words.deleteElement();
            validated_words++;
            
            checkWordsAmount();
            
            if(validated_words >= 100){

                increaseSpeed();

            }
            clearInput();
            resetIndex();
            return;
        }

        int lost_hp = words.peek().countDifferences(this.getInput());
        if(words.peek().getColor() == Mot.Colors.PURPLE) lost_hp = lost_hp * 2;

        clearInput();
        resetIndex();
        
        words.deleteElement();
        checkWordsAmount();
        
        this.vie.addAndGet(-lost_hp);

        if(this.vie.get() <= 0) endGame();
        }

}
    /**
     * La methode getFixedspeed permet de retourner la vitesse de défilement des mots.
     * @return un entier correspondant à la vitesse de défilement des mots.
     */
    public int getFixedspeed() {
            return fixedspeed;
        }

    /**
     * la methode forceWordintoList permet de forcer un mot dans la liste.
     */
    public void forceWordintoList(){

        MotsVisible words = getWords();

        words.addElement();
        words.incrementWordsAmount();

        if( words.getVisible_word() - 5  > getWordNumber() ){
        int lost_hp = words.peek().countDifferences(this.getInput());
        
        if(words.peek().getColor() == Mot.Colors.PURPLE) lost_hp = lost_hp * 2;

        clearInput();
        
        words.deleteElement();

        this.vie.addAndGet(-lost_hp);

        if(this.vie.get() <= 0) endGame();
        }


    }
    


 

    
}
