# Materia projet de Lodi Ylan

l'ensemble des classes est situé dans le dossier /src/main/java/poo/projet_poo  
Le projet à été initialisé comme un projet Maven avec Netbeans.

Le serveur ne fonctionne pas, il n'a pas été développé en entier, notamment la partie Threading.  
Selon moi, la partie client serveur devrait échanger les info, on a juste à faire des copier coller des parties des scipts du Text_PVE.java, en adaptant le tour du monstre en un tour de joueur. Ils s'échangent des code en majuscule, permettant de récupérer les infos transmise par rapport à ce code (un message de synchro renvoi le hero, un message d'erreur renvoi une string...)
J'ai rencontré des difficultés au niveau de la partie Thread pour y faire tourner la méthode horsCombatParallele, qui gère le shope, on pourrait le rendre successif, avec le premier joueur puis le deuxieme pour éviter le problème

Pour jouer en PVE, il suffit d'exécuter le main dans le fichier Test_PVE.java.
Il n'y a pas de fin à proprement parler, à part si on meurt.