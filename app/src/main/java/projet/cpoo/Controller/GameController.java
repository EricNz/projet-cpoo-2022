package projet.cpoo.Controller;

import javafx.event.EventHandler;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import projet.cpoo.Modele.Game;
import projet.cpoo.Modele.GameNormal;
import projet.cpoo.Modele.GameSolo;
import projet.cpoo.Vue.GameSoloLayout;
import projet.cpoo.Vue.MainMenuLayout;
import projet.cpoo.Vue.GameNormalLayout;

public class GameController {

    private Game game;
    private GameNormalLayout layout;
    private GameSoloLayout layoutsolo;


    public GameController(Game game){

        this.game = game;

    }

    
    /** 
     * @param layout
     */
    public void setLayout(GameNormalLayout layout) {

        this.layout = layout;
    
    }
    
    /** 
     * @param layoutsolo
     */
    public void setLayoutsolo(GameSoloLayout layoutsolo) {
        
        this.layoutsolo = layoutsolo;
    
    }
    
    /** 
     * Gère l'évenement en cas de clique sur le bouton fin de partie
     * @param primaryStage
     * @param game
     * @return EventHandler<MouseEvent>
     */
    public EventHandler<MouseEvent> endButtonHandler(Stage primaryStage,Game game){

        EventHandler<MouseEvent> controller = new EventHandler<MouseEvent>(){
            @Override
            public void handle(MouseEvent event) {
                game.endGame();
                }
        };
        return controller;
    }
    
    
    /** 
     * Gère l'evenement en cas d'écriture sur le champ de texte
     * @param game
     * @param textField
     * @return EventHandler<KeyEvent>
     */
    public EventHandler<KeyEvent> textFieldEventHandler(Game game,TextField textField){

        EventHandler<KeyEvent> controller = new EventHandler<KeyEvent>() { 
            @Override 
            public void handle(KeyEvent event) { 
                if(event.getCode() == KeyCode.SPACE){
                    if(spaceEvent(event)) {
                        if(game instanceof GameNormal) layout.updateText();
                        if(game instanceof GameSolo) layoutsolo.updateText2();
                        
                    }
                }
                
                if(event.getCode() == KeyCode.BACK_SPACE){
                    if(!textField.getText().isEmpty()){
                    if(textField.getText().charAt(textField.getLength()-1) != ' '){
                        game.deleteInputChar();
                 
                    }
                }

                }
                if(event.getCode().isLetterKey() || event.getCode().isDigitKey()){
                    
                    game.setInput(game.getInput() + event.getText());
                    game.updateStat();

                    
                }
            
            }           
         
    
        }; 
        return controller;

    }
    
    /** 
     * Méthode permettant de vérifier si le mot a bien été supprimer suite à l'espace
     * @param event
     * @return boolean
     */
    public boolean spaceEvent(KeyEvent event){
        
        boolean word_deleted = false;

        event.consume();        
        game.validateWord();
        
        if(game.getInput().length() == 0) word_deleted = true;

        return word_deleted;
    
    }

}
