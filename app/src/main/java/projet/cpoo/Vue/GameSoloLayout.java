package projet.cpoo.Vue;

import javafx.geometry.VPos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import projet.cpoo.Controller.GameController;
import projet.cpoo.Controller.TimeController;
import projet.cpoo.Modele.GameSolo;
import javafx.scene.layout.FlowPane;
import projet.cpoo.Modele.Mot;
import java.util.ArrayList;

public class GameSoloLayout extends GameLayout{
    private FlowPane container = new FlowPane();
    private Font font = Font.loadFont("file:src/main/resources/GideonRoman-Regular.ttf", 21);
    private Font font2 = Font.loadFont("file:src/main/resources/Jost-Regular.ttf", 16);
    private Font font4 = Font.loadFont("file:src/main/resources/WorkSans-Regular.ttf", 30);

    public void updateText2(){
        this.updateText();
        this.updateTextSolo();
        //generateColoredFlowPane();

    }

    public void generateColoredFlowPane(){
        ArrayList<Text> content = new ArrayList<>();

        for(int i = 0 ; i < game.getWords().size() ; i ++){

            Mot word = game.getWords().wordatIndex(i);

            Text text = new Text(word.toString() + " ");
            text.setFont(font);

            switch(word.getColor()){
                case BLUE : text.setFill(Color.BLUE);
                break;
                case PURPLE : text.setFill(Color.PURPLE);
                break;
                case GOLD : text.setFill(Color.GOLD);
                break;
                default : text.setFill(Color.WHITE);
            }
            content.add(text);

        }
        container.getChildren().clear();
        container.getChildren().addAll(content);
    }
    
    
    
    /** 
     * Methode permettant la mise en place du layout d'une partie mode jeu
     * @param primaryStage
     * @param game
     */
    public void setsoloGameLayout(Stage primaryStage,GameSolo game){

        GameController controller = new GameController(game);
        setGame(game);

        controller.setLayoutsolo(this);

        Text text2 = new Text();
        Text text = new Text();
        TextField textField = new TextField();

        generateColoredFlowPane();
 
        
        controller.setLayoutsolo(this);

        setText(text2);
        setTextField(textField);
        setText2(text);        
   
        text2.setTextOrigin(VPos.TOP);
        text2.setText(game.getWords().toString());
        text2.setFill(Color.WHITE);

        container.setRowValignment(VPos.TOP);
        container.setPrefWrapLength(500);

        text.setFont(font4);
        text.setText("HP " + game.getVie().toString() + " WC " + game.getValidated_words());
        text.setFill(Color.WHITE);

        text2.setFont(font);
                
        Text chronometer = new Text();

        Button endGameButton = endGameButton(primaryStage,controller,game);
        endGameButton.setStyle("-fx-background-color:#485551; ");

        chronometer.setX(580);
        chronometer.setY(100);

        chronometer.setText(game.getTime() + "");
        chronometer.setFont(font4);
        chronometer.setFill(Color.WHITE);
        
        textField.addEventHandler(KeyEvent.KEY_PRESSED,controller.textFieldEventHandler(game, textField));

        textField.setLayoutX(500);
        textField.setLayoutY(400); 
        textField.setStyle( "-fx-text-fill: white; -fx-background-radius : 10px; -fx-background-color:#4e4f51");
        textField.setFont(font2);

        text2.setWrappingWidth(500);
        text.setWrappingWidth(120);

        Group root = new Group(text,textField,chronometer,endGameButton,text2);
  
        Scene scene = new Scene(root,1200,600);
    
        text2.layoutXProperty().bind(scene.widthProperty().subtract(400).divide(2));
        text2.layoutYProperty().bind(scene.heightProperty().subtract(60).divide(2));

        textField.layoutXProperty().bind(scene.widthProperty().subtract(180).divide(2));
        textField.layoutYProperty().bind(scene.heightProperty().subtract(-200).divide(2));

        text.layoutXProperty().bind(scene.widthProperty().subtract(70).divide(2));
        text.layoutYProperty().bind(scene.heightProperty().add(400).divide(2));

        chronometer.layoutXProperty().bind(scene.widthProperty().subtract(1155).divide(2));
        chronometer.layoutYProperty().bind(scene.heightProperty().subtract(500).divide(2));

        endGameButton.layoutXProperty().bind(scene.widthProperty().subtract(600).divide(2));
        endGameButton.layoutYProperty().bind(scene.heightProperty().add(400).divide(2));

        scene.setFill(Color.web("#1C1F24"));
        scene.getStylesheets().add("file:src/main/resources/style.css");

        primaryStage.setScene(scene);
        primaryStage.show();

        TimeController time_limit = new TimeController(game, primaryStage);
        //time_limit.setLayout(this);

        try {
            time_limit.startTimer(chronometer,text2,textField,text);;
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    
    }
    
}
