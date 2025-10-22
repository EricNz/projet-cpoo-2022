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
import projet.cpoo.Modele.Game;



public class GameNormalLayout extends GameLayout{
       
    private Font font = Font.loadFont("file:src/main/resources/GideonRoman-Regular.ttf", 21);
    private Font font2 = Font.loadFont("file:src/main/resources/Jost-Regular.ttf", 16);
    private Font font3 = Font.loadFont("file:src/main/resources/Lora-Regular.ttf", 30);
   

    
    /** 
     * Méthode permettant de mettre en place le layout d'une partie normal
     * @param primaryStage
     * @param game
     */
    public void setNormalGameLayout(Stage primaryStage,Game game){

        GameController controller = new GameController(game);
        
        controller.setLayout(this);
        
        setGame(game);
        Text text2 = new Text();
    
        TextField textField = new TextField();

        setText(text2);
        setTextField(textField);
   
        text2.setTextOrigin(VPos.TOP);
        text2.setText(game.getWords().toString());
        text2.setFill(Color.WHITE);

        Button endGameButton = endGameButton(primaryStage,controller,game);
        
        text2.setFont(font);

        Text chronometer = new Text();

        chronometer.setX(580);
        chronometer.setY(100);
        chronometer.setText(game.getTime() + "");
        chronometer.setFont(font3);
        chronometer.setFill(Color.WHITE);

        textField.addEventHandler(KeyEvent.KEY_PRESSED,controller.textFieldEventHandler(game, textField));

        textField.setStyle( "-fx-text-fill: black; -fx-background-radius : 10px; -fx-background-color:#d4d4d4");
        textField.setFont(font2);

        Group root = new Group(text2,textField,chronometer,endGameButton);

        Scene scene = new Scene(root,1200,600);

        text2.layoutXProperty().bind(scene.widthProperty().subtract(700).divide(2));
        text2.layoutYProperty().bind(scene.heightProperty().subtract(30).divide(2));

        text2.setWrappingWidth(800);

        textField.layoutXProperty().bind(scene.widthProperty().subtract(180).divide(2));
        textField.layoutYProperty().bind(scene.heightProperty().subtract(-250).divide(2));

        chronometer.layoutXProperty().bind(scene.widthProperty().subtract(1155).divide(2));
        chronometer.layoutYProperty().bind(scene.heightProperty().subtract(500).divide(2));
      
        endGameButton.layoutXProperty().bind(scene.widthProperty().subtract(30).divide(2));
        endGameButton.layoutYProperty().bind(scene.heightProperty().add(400).divide(2));

        scene.setFill(Color.web("#2B2B2B"));
        scene.getStylesheets().add("file:src/main/resources/style.css");

        primaryStage.setScene(scene);
        primaryStage.show();

        try {
            new TimeController(game, primaryStage).startTimer(chronometer,text2,textField,new Text());
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    
    }
    
}
