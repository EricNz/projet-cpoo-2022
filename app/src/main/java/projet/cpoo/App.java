package projet.cpoo;


import javafx.application.Application;
import javafx.stage.Stage;
import projet.cpoo.Vue.MainMenuLayout;


/* TODO : Trouver un moyen de récupérer chaque caractère taper pour ensuite -> 
Ajouter la bibliothèque RichTextFX pour ajouter la surbrillance des erreurs 

(En effet l'input de la classe game doit être la somme de plusieurs caractère ainsi
on peut savoir si le caractère actuel est équivalent au caractère i du Mot qu'on compare)

*/
public class App extends Application{

    

    @Override 
    public void start(Stage primaryStage) throws Exception {
        MainMenuLayout menu = new MainMenuLayout();
        menu.setMainMenu(primaryStage);
        
    }


    public static void main(String[] args) {
        launch(args);
    }
}