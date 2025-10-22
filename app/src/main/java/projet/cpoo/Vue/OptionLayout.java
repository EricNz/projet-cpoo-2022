package projet.cpoo.Vue;

import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import projet.cpoo.Controller.OptionController;
import projet.cpoo.Modele.GameSolo;
import projet.cpoo.Modele.MotsSupply;
import projet.cpoo.Modele.GameNormal.GameNormalBuilder;
import projet.cpoo.Modele.GameSolo.GameSoloBuilder;
import projet.cpoo.Modele.MotsSupply.Mode;

public class OptionLayout {
    
    private Text text;
    private TextField textlength;

    private Font font = Font.loadFont("file:src/main/resources/Jost-Regular.ttf", 15);
    private Font font2 = Font.loadFont("file:src/main/resources/Jost-Regular.ttf", 60);
    private Font font3 = Font.loadFont("file:src/main/resources/WorkSans-Regular.ttf", 25);

    
    /** 
     * @param gameBuild
     * @param controller
     * @return ComboBox<String>
     */
    public static ComboBox<String> difficultyBox(GameSoloBuilder gameBuild,OptionController controller){
        
        ComboBox<String> difficultyPreset = new ComboBox<>();
        
        difficultyPreset.getItems().addAll("Easy","Normal","Hard","Hardcore");
        difficultyPreset.valueProperty().addListener(controller.difficultyPresetListener(gameBuild));
        
        return difficultyPreset;

    }
    
    
    /** 
     * @param gameBuild
     * @param controller
     * @return ComboBox<Integer>
     */
    public ComboBox<Integer> hpButton(GameSoloBuilder gameBuild,OptionController controller){
        
        ComboBox<Integer> hp = new ComboBox<>();
        
        hp.getItems().addAll(10,30,50,100);
        hp.valueProperty().addListener(controller.hpChangeListener(gameBuild));

        return hp;

    }

    
    /** 
     * @param gameBuild
     * @param controller
     * @return ComboBox<String>
     */
    public ComboBox<String> speedComboBox(GameSoloBuilder gameBuild,OptionController controller){

        ComboBox<String> speed = new ComboBox<>();
        speed.getItems().addAll("Low","Medium","High");
        speed.valueProperty().addListener(controller.speedChangeListener(gameBuild));

        return speed;
    }

    
    /** 
     * @param gameBuild
     * @param controller
     * @return ComboBox<String>
     */
    public ComboBox<String> bonusfrequencyComboBox(GameSoloBuilder gameBuild,OptionController controller){

        ComboBox<String> bonus_frequency = new ComboBox<>();
        bonus_frequency.getItems().addAll("High","Medium","Low");
        bonus_frequency.valueProperty().addListener(controller.bonusfrequencyChangeListener(gameBuild));

        return bonus_frequency;

    }

    
    /** 
     * @param gameBuild
     * @param controller
     * @param supply
     * @return Button
     */
    public Button randomizeButton(GameSoloBuilder gameBuild,OptionController controller,MotsSupply supply){
       
        Button randomize = new Button("Randomize");
        randomize.setOnMouseClicked(controller.randomizeEventHandler(supply, gameBuild, null));

        return randomize;
                
    }
    
    /** 
     * @param gameBuild
     * @param stage
     * @return Button
     */
    public Button startButton(GameSoloBuilder gameBuild,Stage stage){

        Button startButton = new Button("Start");

        startButton.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
                public void handle(MouseEvent event) {       
                        new GameSoloLayout().setsoloGameLayout(stage,gameBuild.build());

            }});
        
        return startButton;
    }
    
    
    /** 
     * @param controller
     * @param supply
     * @param gameBuild
     * @param gameBuild2
     * @return TextField
     */
    public TextField textField(OptionController controller,MotsSupply supply,GameSoloBuilder gameBuild,GameNormalBuilder gameBuild2){

        TextField textlength = new TextField();
        textlength.addEventHandler(KeyEvent.KEY_PRESSED, controller.textLengthEventHandler(supply, gameBuild, gameBuild2));
        
        return textlength;

    }
    
    /** 
     * @return Text
     */
    public Text getText(){
        return this.text;
    }

    
    /** 
     * @return TextField
     */
    public TextField getTextlength() {
        return textlength;
    }

    
    /** 
     * Methode permettant la mise en place du menu option mode jeu
     * @param stage
     */
    public void gameOptionsSolo(Stage stage){
        
        Text title = new Text(); 
        
        Text gamemode = new Text();
        
        gamemode.setFont(font3);
        gamemode.setText("Mode Jeu");
        gamemode.setFill(Color.WHITE);
        
        title.setFont(font2); 
        title.setText("QuickType");
        title.setFill( Color.WHITE);

        GameSoloBuilder gameBuild = new GameSolo.GameSoloBuilder();
        OptionController controller = new OptionController();
        
        controller.setLayout(this);

        Text txt = new Text();
        this.text = txt;
        StackPane container = new StackPane(txt);
        
        container.setPrefSize(400, 200);
        container.setMaxSize(400, 200);

        MotsSupply t = new MotsSupply();
        t.setLength(50);

        String words = t.generateRandomWords();
        MotsSupply t2 = MotsSupply.create(words,Mode.SOLO);
        
        txt.setText(words);
        txt.setFont(font);
        txt.setFill(Color.WHITE);
        txt.setTextAlignment(TextAlignment.CENTER);

        gameBuild.withSupply(t2);
        gameBuild.withWord_Number(15);
        gameBuild.withTime(500);

        TextField textlength = textField(controller, t2, gameBuild, null);
        this.textlength = textlength;

        textlength.setStyle( "-fx-text-fill: black; -fx-background-radius : 10px; -fx-background-color:#d4d4d4");

        textlength.setPromptText("Taille du Texte");
        
        ComboBox<String> bonus_frequency = bonusfrequencyComboBox(gameBuild, controller);  
        ComboBox<Integer> hp = hpButton(gameBuild, controller);
        ComboBox<String> speed = speedComboBox(gameBuild, controller);
        ComboBox<String> difficultyPreset = difficultyBox(gameBuild,controller);   

        bonus_frequency.setPromptText("Frequence Bonus");
        hp.setPromptText("Nombre de Vie");
        speed.setPromptText("Vitesse d'arrivé des mots");
        difficultyPreset.setPromptText("Preset de difficulté");

        Button startButton = startButton(gameBuild, stage);

        Button randomize = randomizeButton(gameBuild, controller, t2);
        
        Group root = new Group(difficultyPreset,speed,hp,bonus_frequency,startButton,container,randomize,textlength,title,gamemode);
        Scene scene = new Scene(root,1200,600); 

        difficultyPreset.getEditor().setFont(font);
        speed.getEditor().setFont(font);
        hp.getEditor().setFont(font);
        bonus_frequency.getEditor().setFont(font);

        difficultyPreset.layoutXProperty().bind(scene.widthProperty().subtract(505).divide(2));
        difficultyPreset.layoutYProperty().bind(scene.heightProperty().subtract(100).divide(2));
        difficultyPreset.setStyle("-fx-text-fill: black; -fx-background-radius : 10px; -fx-background-color:#d4d4d4");
        
        hp.layoutXProperty().bind(scene.widthProperty().subtract(505).divide(2));
        hp.layoutYProperty().bind(scene.heightProperty().subtract(20).divide(2));
        hp.setStyle("-fx-text-fill: black; -fx-background-radius : 10px; -fx-background-color:#d4d4d4");

        speed.layoutXProperty().bind(scene.widthProperty().subtract(505).divide(2));
        speed.layoutYProperty().bind(scene.heightProperty().add(60).divide(2));
        speed.setStyle("-fx-text-fill: black; -fx-background-radius : 10px; -fx-background-color:#d4d4d4");

        bonus_frequency.layoutXProperty().bind(scene.widthProperty().subtract(505).divide(2));
        bonus_frequency.layoutYProperty().bind(scene.heightProperty().add(160).divide(2));
        bonus_frequency.setStyle("-fx-text-fill: black; -fx-background-radius : 10px; -fx-background-color:#d4d4d4");

        startButton.layoutXProperty().bind(scene.widthProperty().subtract(200).divide(2));
        startButton.layoutYProperty().bind(scene.heightProperty().add(300).divide(2));        

        randomize.layoutXProperty().bind(scene.widthProperty().add(200).divide(2));
        randomize.layoutYProperty().bind(scene.heightProperty().subtract(300).divide(2));

        
        textlength.layoutXProperty().bind(scene.widthProperty().add(200).divide(2));
        textlength.layoutYProperty().bind(scene.heightProperty().add(300).divide(2));

        container.layoutXProperty().bind(scene.widthProperty().subtract(50).divide(2));
        container.layoutYProperty().bind(scene.heightProperty().subtract(150).divide(2));
        
        title.layoutXProperty().bind(scene.widthProperty().subtract(300).divide(2));
        title.layoutYProperty().bind(scene.heightProperty().subtract(400).divide(2));

        gamemode.layoutXProperty().bind(scene.widthProperty().subtract(140).divide(2));
        gamemode.layoutYProperty().bind(scene.heightProperty().subtract(320).divide(2));
        
        container.setStyle("-fx-text-fill: black; -fx-background-radius : 10px; -fx-background-color:#4e4f51");
        txt.setWrappingWidth(300);
        
        scene.setFill(Color.web("#2B2B2B"));
        scene.getStylesheets().add("file:src/main/resources/style.css");

        stage.setScene(scene);

    }
}
