package projet.cpoo.Controller;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import projet.cpoo.Modele.MotsSupply;
import projet.cpoo.Modele.GameNormal.GameNormalBuilder;
import projet.cpoo.Modele.GameSolo.GameSoloBuilder;
import projet.cpoo.Modele.MotsSupply.Mode;
import projet.cpoo.Vue.GameSoloLayout;
import projet.cpoo.Vue.GameNormalLayout;
import projet.cpoo.Vue.OptionLayout;
import projet.cpoo.Vue.OptionLayout2;

public class OptionController {

    private OptionLayout layout;
    private OptionLayout2 layout2;

    
    /** 
     * @param layout2
     */
    public void setLayout2(OptionLayout2 layout2) {
        this.layout2 = layout2;
    }

    
    /** 
     * @param layout
     */
    public void setLayout(OptionLayout layout) {
        this.layout = layout;
    }

    
    /** 
     * Gère les modifications du difficultyPreset, donne des presets spécifique au builder
     * @param gameBuild
     * @return ChangeListener<String>
     */
    public ChangeListener<String> difficultyPresetListener(GameSoloBuilder gameBuild){

        ChangeListener<String> controller = new ChangeListener<String>() {
            @Override
                public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                    switch(newValue){
                        case "Easy" : 
                        gameBuild.withVie(100).withFixedSpeed(20).withBonusFrequency(30);
                        break;
                        case "Normal" : 
                        gameBuild.withVie(50).withFixedSpeed(50).withBonusFrequency(30);
                        break;
                        case "Hard" : 
                        gameBuild.withVie(30).withFixedSpeed(75).withBonusFrequency(15);
                        break;
                        case "Hardcore":
                        gameBuild.withVie(10).withFixedSpeed(100).withBonusFrequency(10);   
                    }
                }  
            };
            return controller;

        }
        
        /** 
         * Gère les modifications du ComboBox Speed, modifie la fixedspeed du builder 
         * @param gameBuild
         * @return ChangeListener<String>
         */
        public ChangeListener<String> speedChangeListener(GameSoloBuilder gameBuild){
            ChangeListener<String> speedListener = new ChangeListener<String>() {
                @Override
                    public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                        switch(newValue){
                            case "Low" : gameBuild.withFixedSpeed(10);
                            break;
                            case "Medium" : gameBuild.withFixedSpeed(50);
                            break;
                            case "High" : gameBuild.withFixedSpeed(100);
                            break;
                        }
                    }
                };
                return speedListener;

        }

        
        /** 
         * Gère les modifications du ComboBox bonus frequency , modifie le builder
         * @param gameBuild
         * @return ChangeListener<String>
         */
        public ChangeListener<String> bonusfrequencyChangeListener(GameSoloBuilder gameBuild){

            ChangeListener<String> controller = new ChangeListener<String>() {
                @Override
                    public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                        switch(newValue){
                            case "Low" : gameBuild.withBonusFrequency(10);
                            break;
                            case "Medium" : gameBuild.withBonusFrequency(50);
                            break;
                            case "High" : gameBuild.withBonusFrequency(100);
                            break;
                        }
                    }         
                };
                return controller;

        }
        
        /** 
         * Gère les modifications du ComboBox HP, modifie le builder
         * @param gameBuild
         * @return ChangeListener<Integer>
         */
        public ChangeListener<Integer> hpChangeListener(GameSoloBuilder gameBuild){

            ChangeListener<Integer> controller = new ChangeListener<Integer>() {
                @Override
                
                public void changed(ObservableValue<? extends Integer> observable, Integer oldValue, Integer newValue) {
                    gameBuild.withVie(newValue);      
                }  
            };
            return controller;
        }

        
        /** 
         * Gère l'évènement de clique sur le bouton randomize permettant de randomiser le texte
         * @param t
         * @param gameBuild
         * @param gameBuild2
         * @return EventHandler<MouseEvent>
         */
        public EventHandler<MouseEvent> randomizeEventHandler(MotsSupply t,GameSoloBuilder gameBuild,GameNormalBuilder gameBuild2){

            EventHandler<MouseEvent> controller = new EventHandler<MouseEvent>() {            
                @Override
                    public void handle(MouseEvent event) {      
                        String words = t.generateRandomWords();
                        if(gameBuild != null) {
                            
                            layout.getText().setText(words);              
                            gameBuild.withSupply(MotsSupply.create(words,Mode.SOLO));

                        }
                        if(gameBuild2 != null) {
                            
                            layout2.getText().setText(words); 
                            
                            MotsSupply supply = MotsSupply.create(words,Mode.MULTI);
                            layout2.setBuilder( gameBuild2.withSupply(supply)); 

                        }
                }};
            return controller;
        }

        
        /** 
         * Gère l'évènement d'écriture dans le champ de texte permettant la définition de la taille de la partie
         * @param t
         * @param gameBuild
         * @param gameBuild2
         * @return EventHandler<KeyEvent>
         */
        public EventHandler<KeyEvent> textLengthEventHandler(MotsSupply t,GameSoloBuilder gameBuild,GameNormalBuilder gameBuild2){
            
            EventHandler<KeyEvent> controller = new EventHandler<KeyEvent>() { 
                @Override 
                public void handle(KeyEvent event) { 
                    if(event.getCode() == KeyCode.ENTER){
                       if(gameBuild != null) if(!layout.getText().getText().isEmpty()) {

                            int length = Integer.parseInt(layout.getTextlength().getText());
                        
                            if(length < 15) length = 15;
                        
                            t.setLength(length);}
                       
                        if(gameBuild2 != null) if(!layout2.getText().getText().isEmpty()) {
                        
                            int length = Integer.parseInt(layout2.getTextlength().getText());
                        
                            if(length < 15) length = 15;
                        
                            t.setLength(length);
                       }

                    }
                }           
            };

            return controller;
        }

        
        /** 
         * Gère l'évènement d'écriture dans le champ de texte permettant la définition de la durée de la partie
         * @param gameBuild
         * @return EventHandler<KeyEvent>
         */
        public EventHandler<KeyEvent> textTimeEventHandler(GameNormalBuilder gameBuild){
            EventHandler<KeyEvent> controller = new EventHandler<KeyEvent>() { 
            @Override
            public void handle(KeyEvent event) {
                // TODO Auto-generated method stub
                if(event.getCode() == KeyCode.ENTER){
                    if(!layout2.getTime().getText().isEmpty())
                    layout2.setBuilder(gameBuild.withTime(Integer.parseInt(layout2.getTime().getText()))); 
                }                
            }
            };
            return controller;

        }

         
         /** 
            * Gère l'évènement de commencement de partie mode normal en cas de clique sur bouton Start
          * @param stage
          * @return EventHandler<MouseEvent>
          */
         public EventHandler<MouseEvent> startBHandler(Stage stage){
            EventHandler<MouseEvent> controller = new EventHandler<MouseEvent>() {
                @Override
                    public void handle(MouseEvent event) {      
    
                        new GameNormalLayout().setNormalGameLayout(stage,layout2.getBuilder().build()); 
    
                }};

            return controller;

      }
      
      /** 
       * Gère l'évènement de commencement de partie mode jeu en cas de clique sur bouton Start
       * @param stage
       * @param gameBuild
       * @return EventHandler<MouseEvent>
       */
      public EventHandler<MouseEvent> startSoloBHandler(Stage stage,GameSoloBuilder gameBuild){
        EventHandler<MouseEvent> controller = new EventHandler<MouseEvent>() {
            @Override
                public void handle(MouseEvent event) {      
                    new GameSoloLayout().setsoloGameLayout(stage, gameBuild.build()); 

            }};

        return controller;

  }

    
            



}