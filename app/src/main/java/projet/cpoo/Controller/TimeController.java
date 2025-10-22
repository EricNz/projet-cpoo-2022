package projet.cpoo.Controller;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import javafx.application.Platform;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import projet.cpoo.Modele.Game;
import projet.cpoo.Modele.GameSolo;
import projet.cpoo.Modele.Mot;
import projet.cpoo.Vue.GameSoloLayout;
import projet.cpoo.Vue.ScoreboardLayout;


public class TimeController{
    Game game;
    Stage stage;
    private int frequency;
    private GameSoloLayout layout;

    public TimeController(Game game, Stage stage){

        this.stage = stage;
        this.game = game;

    }

    
    /** 
     * Commence le timer de la partie en créant un Thread celui-ci est shutdown quand la partie est terminé
     * @param chronometer
     * @param text2
     * @param textField
     * @param text
     * @throws InterruptedException
     */
    public void startTimer(Text chronometer,Text text2,TextField textField,Text text) throws InterruptedException{
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(1);

        ScheduledFuture<?> task = executorService.scheduleAtFixedRate( new Runnable(){
            @Override
            public void run() {
                frequency++;
                if(game.getTime()>0) game.setTime(game.getTime() - 1);

                chronometer.setText(game.getTime() + "");
                if(game.isGameEnded() == true) {
                    Platform.runLater(() -> {
                    ScoreboardLayout.scoreboard(stage, game);
                    });
                    executorService.shutdownNow();

                }

                if(game instanceof GameSolo){
                    GameSolo g = (GameSolo) game;
                    if(frequency >= (float) 300/g.getFixedspeed()){
                        frequency = 0;
                        actualize(text2, g, textField,text);

                    }
                    
                }
                     
            }
        }
        , 0, 1, TimeUnit.SECONDS);
        executorService.schedule(new Runnable(){
            public void run() {
                task.cancel(true);
                executorService.shutdownNow();
                
                Platform.runLater(() -> {
                    stage.hide();
                    ScoreboardLayout.scoreboard(stage, game);
                });
            }
            
        }, game.getTime(), TimeUnit.SECONDS);
    }
    
    



    
    /**
     * Méthode permettant l'actualisation de la vue
     * @param text
     * @param game
     * @param textField
     * @param text2
     */
    public void actualize(Text text,GameSolo game,TextField textField,Text text2){

        Mot mot = game.getWords().peek();
        
        game.forceWordintoList();        
        text.setText(game.getWords().toString());

        text2.setText("HP " +game.getVie().toString() + " WC " + game.getValidated_words());

    }

    
}
