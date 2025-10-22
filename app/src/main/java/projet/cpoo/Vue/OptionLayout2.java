package projet.cpoo.Vue;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import projet.cpoo.Controller.OptionController;
import projet.cpoo.Modele.MotsSupply;
import projet.cpoo.Modele.GameNormal.GameNormalBuilder;
import projet.cpoo.Modele.MotsSupply.Mode;

public class OptionLayout2 {
    
    private Text text;
    private TextField textlength;
    private TextField time;
    private GameNormalBuilder builder;

    private Font font = Font.loadFont("file:src/main/resources/Jost-Regular.ttf", 15);
    private Font font2 = Font.loadFont("file:src/main/resources/Jost-Regular.ttf", 60);
    private Font font3 = Font.loadFont("file:src/main/resources/WorkSans-Regular.ttf", 25);

    
    
    /** 
     * @return GameNormalBuilder
     */
    public GameNormalBuilder getBuilder() {
        return builder;
    }
    
    /** 
     * @param builder
     */
    public void setBuilder(GameNormalBuilder builder) {
        this.builder = builder;
    }

    
    /** 
     * @param gameBuild
     * @param controller
     * @param supply
     * @return Button
     */
    public Button randomizeButton(GameNormalBuilder gameBuild,OptionController controller,MotsSupply supply){
       
        Button randomize = new Button("Randomize");
        randomize.setOnMouseClicked(controller.randomizeEventHandler(supply, null, gameBuild));

        return randomize;
                
    }
    
    /** 
     * @param stage
     * @param controller
     * @return Button
     */
    public Button startButton(Stage stage,OptionController controller){

        Button startButton = new Button("Start");

        startButton.setOnMouseClicked(controller.startBHandler(stage));
        
        return startButton;
    }

    
    /** 
     * @param controller
     * @param supply
     * @param gameBuild
     * @return TextField
     */
    public TextField textLength(OptionController controller,MotsSupply supply,GameNormalBuilder gameBuild){

        TextField textlength = new TextField();
        textlength.addEventHandler(KeyEvent.KEY_PRESSED, controller.textLengthEventHandler(supply, null, gameBuild));
        
        return textlength;

    }

    
    /** 
     * @param controller
     * @param gameBuild
     * @return TextField
     */
    public TextField textTime(OptionController controller,GameNormalBuilder gameBuild){

        TextField time = new TextField();
        time.addEventHandler(KeyEvent.KEY_PRESSED, controller.textTimeEventHandler(gameBuild));
        
        return time;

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
     * @return TextField
     */
    public TextField getTime() {
        return time;
    }

    
    /** 
     * Méthode permettant la mise en place du menu option mode normal
     * @param stage
     */
    public void gameOptionsNormal(Stage stage){
        
        Text title = new Text(); 
        
        Text gamemode = new Text();
        
        gamemode.setFont(font3);
        gamemode.setText("Mode Normal");
        gamemode.setFill(Color.WHITE);
        
        title.setFont(font2); 
        title.setText("QuickType");
        title.setFill( Color.WHITE);

        OptionController controller = new OptionController();
        
        GameNormalBuilder builder = new GameNormalBuilder();
        this.builder =builder;

        controller.setLayout2(this);

        Text txt = new Text();
        this.text = txt;

        StackPane container = new StackPane(txt);
        
        container.setPrefSize(400, 200);
        container.setMaxSize(400, 200);

        MotsSupply t = new MotsSupply();
        t.setLength(50);

        String words = t.generateRandomWords();
        MotsSupply t2 = MotsSupply.create(words,Mode.NORMAL);
        
        txt.setText(words);
        txt.setFont(font);
        txt.setFill(Color.WHITE);
        txt.setTextAlignment(TextAlignment.CENTER);

        builder = builder.withSupply(t2);

        TextField time = textTime(controller, builder);
        TextField textlength = textLength(controller, t2, builder);
        
        this.time = time;
        this.textlength = textlength;

        textlength.setStyle( "-fx-text-fill: black; -fx-background-radius : 10px; -fx-background-color:#d4d4d4");
        textlength.setPromptText("Taille du texte");
        time.setPromptText("Durée de la partie");

        Button startButton = startButton(stage,controller);

        Button randomize = randomizeButton(builder, controller, t2);
        
        Group root = new Group(time,startButton,container,randomize,textlength,title,gamemode);
        Scene scene = new Scene(root,1200,600); 

        time.layoutXProperty().bind(scene.widthProperty().subtract(505).divide(2));
        time.layoutYProperty().bind(scene.heightProperty().add(60).divide(2));
        time.setStyle("-fx-text-fill: black; -fx-background-radius : 10px; -fx-background-color:#d4d4d4");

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
