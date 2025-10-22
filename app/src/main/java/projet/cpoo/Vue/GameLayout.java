package projet.cpoo.Vue;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import projet.cpoo.Controller.GameController;
import projet.cpoo.Modele.Game;
import projet.cpoo.Modele.GameSolo;

public class GameLayout {

    private TextField textField;
    private Text text;
    private Text text2;
   
    protected Game game;


    
    /** 
     * @param game
     */
    public void setGame(Game game) {
        this.game = game;
    }

    public void updateText(){
        this.textField.setText("");
        this.text.setText(game.getWords().toString());
    }

    
    /** 
     * @return TextField
     */
    public TextField getTextField() {
        return textField;
    }
   
    
    /** 
     * @param textField
     */
    public void setTextField(TextField textField) {
        this.textField = textField;
    }
   
    
    /** 
     * @return Text
     */
    public Text getText() {
        return text;
    }
   
    
    /** 
     * @param text
     */
    public void setText(Text text) {
        this.text = text;
    }
    
    /** 
     * @return Text
     */
    public Text getText2() {
        return text2;
    }

    
    /** 
     * @param text2
     */
    public void setText2(Text text2) {
        this.text2 = text2;
    }

    
    public void updateTextSolo(){
        GameSolo g = (GameSolo) game;
        this.text.setText((game.getWords().toString()));
        this.textField.setText(game.getInput());
        this.text2.setText("HP " +g.getVie().toString() + " WC " + g.getValidated_words());
    }

    
    /** 
     * Méthode permettant la création d'un bouton de fin de jeu
     * @param stage
     * @param controller
     * @param game
     * @return Button
     */
    public Button endGameButton(Stage stage, GameController controller,Game game){

        Button endGameButton = new Button("End");

        endGameButton.setOnMouseClicked( controller.endButtonHandler(stage, game));


        return endGameButton;
    }


    
}
