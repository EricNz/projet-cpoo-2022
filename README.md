# Projet CPOO 2022

Compilation et exécution du projet :


En pré-requis, il faudra installer et utiliser Gradle.


Une fois fait, exécutez sur un terminal la commande "Gradle run" pour lancer le jeu et son interface graphique.


Pour tester les méthodes qu'on a considéré comme "utile à tester", exécutez la commande "Gradle test".



Fonctionnalité implémentes :


- Choix de mode de jeu entre une partie normal, partie dans laquelle le système de vie et les mots dits "bleu", qui font gagner des point de vie équivalent au nombre de caractère de ce mot ne sont pas pris en compte et en la partie jeu où les mots bleus et le système de vie sont présent.



- Le mode jeu dispose d'une systeme d'option qui nous permet de chosir la diffculté qui pré-défini le nombre de vies , vitesse d'arrivée des mots, ce qu'on qu'on peut aussi definir manuellement. Ce mode dispose aussi d'un bouton "Randomize" qui permet de générer du texte de manière aléatoire et un champ de texte qui nous permets de choisir le nombre de mots total present dans une parite (on peut entre 15 et 10000 mots) et le bouton start qui nous permet de lancer la partie.



- Lors d'une partie, on a pu faire le système de validation de mots, la perte et le gain de vie équivalent au nombre de caractères du mot à écrire dans la partie jeu, et dans l'affichage qui nous enlève le mot validé et nous amène le suivant tout en amenant un nouveau mot au dernier emplacement du texte.



- Système de temps imparti établi et de statistique, qui nous donne la vitesse, la régularité et la précision à la fin d'une partie.



- Choix originaux de rajouter des mots en or, dit "gold" et des mot maléfiques, dit "purple" afin d'ajouter une touche personnelle et de la difficulté. Les mots gold ont le même effet qu'un mot bleu, mais x2 et le mots purple qui sont tout l'inverse en enlevant des points équivalant au double du nombre de caractère du mot en question.






