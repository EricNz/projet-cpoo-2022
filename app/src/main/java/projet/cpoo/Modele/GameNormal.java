package projet.cpoo.Modele;
/**
 * La classe GameNormal est une classe herité de la classe game qui permet de définir les méthodes spécifiques au jeu normal.
 */
public class GameNormal extends Game{
    /**
     * La sous-classe GameNormalBuilder permet de construire un objet de type GameNormal.
     */
    public static class GameNormalBuilder{
        /**
         * L'attribut supply permet de stocker le fournisseur de mots.
         */
        private MotsSupply supply;
        /**
         * L'attribut word_number permet de stocker le nombre de mots qu'on peut saisir.
         */
        private int word_number = 15;
        /**
         * L'attribut time permet de stocker le temps de jeu.
         */
        private int time = 30;  
        /**
         * La méthode withWordNumber permet de définir le nombre de mots qu'on peut saisir.
         * @param words
         * @return un objet de type GameNormalBuilder.
         */
        public GameNormalBuilder withWordNumber(int words){
            
            this.word_number = words;
            return this;

        } 
        /**
         * La méthode withTime permet de définir le temps de jeu.
         * @param time
         * @return un objet de type GameNormalBuilder.
         */
        public GameNormalBuilder withTime(int time){
            
            this.time = time;
            return this;
        
        }
        /**
         * La méthode withSupply permet de définir le fournisseur de mots.
         * @param supply
         * @return un objet de type GameNormalBuilder.
         */
        public GameNormalBuilder withSupply(MotsSupply supply){

            this.supply = supply;
            
            return this;

        }
        /**
         * La méthode build permet de construire un objet de type GameNormal.
         * @return
         */
        public GameNormal build(){

            GameNormal game = new GameNormal();
            
            game.setWord_number(this.word_number);
            game.setTime(time);
            game.getStatistique().setTime(time);

            game.setWords(new MotsVisible(word_number, supply));

            return game;

        }

    }
    /**
     * La méthode validateWord permet de valider le mot saisi.
     */
    @Override
    public void validateWord() {

        MotsVisible words = getWords();
        
        if(!words.isEmpty()){
        if(words.peek().checkString(this.getInput())) {
            
            words.deleteElement();
            clearInput();
            
            if(words.getVisible_word()< getWordNumber()){
                
                words.addElement();
                words.incrementWordsAmount();

            }
            resetIndex();

            }
        }
    }
    
}
