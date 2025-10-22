package projet.cpoo.Controller;


import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import projet.cpoo.Vue.MainMenuLayout;

public class ScoreboardController {

    
    /** 
     * Gère l'evenement de retour au menu principal
     * @param primaryStage
     * @param menuLayout
     * @return EventHandler<MouseEvent>
     */
    public EventHandler<MouseEvent> menuButtonHandler(Stage primaryStage,MainMenuLayout menuLayout){

        EventHandler<MouseEvent> controller = new EventHandler<MouseEvent>(){
            @Override
            public void handle(MouseEvent event) {
               menuLayout.setMainMenu(primaryStage);
                }
        };
        return controller;
    }
    
}
