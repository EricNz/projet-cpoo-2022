package projet.cpoo.Vue;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import projet.cpoo.Controller.ScoreboardController;
import projet.cpoo.Modele.Game;
import projet.cpoo.Modele.GameSolo;

public class ScoreboardLayout {
   

    public static void scoreboard(Stage primaryStage,Game game){    

        game.endGame();
        
        Font font = Font.loadFont("file:src/main/resources/KohSantepheap-Regular.ttf", 30);

        float speed = game.getStatistique().getSpeed();
        float precision = game.getStatistique().getPrecision();
        float regularity = game.getStatistique().getRegularity();

        ScoreboardController controller = new ScoreboardController();

        Text text = new Text();
        Button menu = new Button("Menu");
                                 
        text.setX(80); 
        text.setY(230); 

        Text speedText = new Text();
        speedText.setText("Speed   "+ speed);
        speedText.setFont(font);
        speedText.setFill(Color.WHITE);

        Text precisionText = new Text();
        precisionText.setText("Precision   "+ precision);
        precisionText.setFont(font);
        precisionText.setFill(Color.WHITE);

      
        Text regularityText = new Text();
        regularityText.setText("Regularity   " + regularity );
        regularityText.setFont(font);
        regularityText.setFill(Color.WHITE);

        MainMenuLayout menuLayout = new MainMenuLayout();
        menu.setOnMouseClicked(controller.menuButtonHandler(primaryStage, menuLayout));

        Group root = new Group(speedText,precisionText,regularityText,menu);
        Scene scene = new Scene(root,1200,600);  

        menu.layoutXProperty().bind(scene.widthProperty().subtract(200).divide(2));
        menu.layoutYProperty().bind(scene.heightProperty().add(300).divide(2));

        speedText.layoutXProperty().bind(scene.widthProperty().subtract(505).divide(2));
        speedText.layoutYProperty().bind(scene.heightProperty().subtract(100).divide(2));
        
        precisionText.layoutXProperty().bind(scene.widthProperty().subtract(505).divide(2));
        precisionText.layoutYProperty().bind(scene.heightProperty().subtract(20).divide(2));
        
        regularityText.layoutXProperty().bind(scene.widthProperty().subtract(505).divide(2));
        regularityText.layoutYProperty().bind(scene.heightProperty().add(60).divide(2));

        scene.setFill(Color.web("#2B2B2B"));


        if(game instanceof GameSolo){
            GameSolo g =(GameSolo) game;
            Text wordCount= new Text();
            wordCount.setText("Word Count   "+ g.getValidated_words());
            wordCount.setFont(font);
            wordCount.setFill(Color.WHITE);
            
            
            wordCount.layoutXProperty().bind(scene.widthProperty().subtract(505).divide(2));
            wordCount.layoutYProperty().bind(scene.heightProperty().add(140).divide(2));
    
            root.getChildren().add(wordCount);
            scene.setFill(Color.web("#1C1F24"));
    
        }

        
        scene.getStylesheets().add("file:src/main/resources/style.css");
        
        primaryStage.setScene(scene);
        primaryStage.show();
          


    }
    
}
