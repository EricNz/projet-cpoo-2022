package projet.cpoo.Vue;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import projet.cpoo.Controller.MainMenuController;

public class MainMenuLayout {

    private Font font = Font.loadFont("file:src/main/resources/Jost-Regular.ttf", 45);

    
    /** 
     * @param controller
     * @param stage
     * @return Button
     */
    public Button gameButton(MainMenuController controller,Stage stage){

        Button gameButton = new Button("Mode Jeu");   
        gameButton.setOnMouseClicked(controller.gameButton(stage));
        
        return gameButton;

    }

    
    /** 
     * @param controller
     * @param stage
     * @return Button
     */
    public Button normalButton(MainMenuController controller,Stage stage){

        Button normalButton = new Button("Mode Normal");

        normalButton.setOnMouseClicked(controller.normalButton(stage));

        return normalButton;
    }

    
    /** 
     * Methode permettant la mise en place du menu principal
     * @param primaryStage
     */
    public void setMainMenu(Stage primaryStage){
        Text text = new Text(); 

        // TODO : Régler le fait que la font ne soit pas détecter
        text.setFont(font); 
         
        text.setX(400); 
        text.setY(300);     

        MainMenuController controller = new MainMenuController();
         
        Button gameButton = gameButton(controller, primaryStage);
        Button normalGame = normalButton(controller, primaryStage);

        text.setText("QuickType");
        text.setFill( Color.WHITE);

        Group root = new Group(text,normalGame,gameButton);


        Scene scene = new Scene(root,1200,600);
        scene.setFill(Color.web("#2B2B2B"));
        scene.getStylesheets().add("file:src/main/resources/style.css");

        text.layoutXProperty().bind(scene.widthProperty().subtract(1000).divide(2));
        text.layoutYProperty().bind(scene.heightProperty().subtract(650).divide(2));

        gameButton.layoutXProperty().bind(scene.widthProperty().subtract(300).divide(2));
        gameButton.layoutYProperty().bind(scene.heightProperty().add(20).divide(2));

        normalGame.layoutXProperty().bind(scene.widthProperty().subtract(10).divide(2));
        normalGame.layoutYProperty().bind(scene.heightProperty().add(20).divide(2));
        

        primaryStage.setTitle("QuickType");

        primaryStage.setScene(scene);

        primaryStage.show();
    }
}
