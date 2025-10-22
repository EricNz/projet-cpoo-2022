package projet.cpoo.Controller;

import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import projet.cpoo.Vue.OptionLayout;
import projet.cpoo.Vue.OptionLayout2;
 

public class MainMenuController {

    
    /** 
     * Gère l'évènement en cas de clique sur bouton Mode Jeu du menu principal
     * @param primaryStage
     * @return EventHandler<MouseEvent>
     */
    public EventHandler<MouseEvent> gameButton(Stage primaryStage){
        
        OptionLayout options = new OptionLayout();
        
        EventHandler<MouseEvent> controller = new EventHandler<MouseEvent>() {            
            @Override
                public void handle(MouseEvent event) {
                   
                    options.gameOptionsSolo(primaryStage);

            }};
            return controller;

    }

    
    /** 
     * Gère l'évènement en cas de clique sur bouton Mode Normal du menu principal
     * @param primaryStage
     * @return EventHandler<MouseEvent>
     */
    public EventHandler<MouseEvent> normalButton(Stage primaryStage){
        OptionLayout2 options = new OptionLayout2();


        EventHandler<MouseEvent> controller = new EventHandler<MouseEvent>() {            
            @Override
                public void handle(MouseEvent event) {
                   
                    options.gameOptionsNormal(primaryStage);

            }};
            return controller;

    }


    
}
