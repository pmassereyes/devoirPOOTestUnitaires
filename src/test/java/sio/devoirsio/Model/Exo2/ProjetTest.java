package sio.devoirsio.Model.Exo2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProjetTest {

    Projet projet1;
    Developpeur developpeur1;
    Developpeur developpeur2;
    Tache tache1;Tache tache2;Tache tache3;Tache tache4;Tache tache5;
    @BeforeEach
    void setUp()
    {
        projet1 = new Projet(1,"Projet SLAM");

        developpeur1 = new Developpeur(1,"Enzo");
        developpeur2 = new Developpeur(2,"Noa");

        tache1 = new Tache(1,"Finir la feuille CSS","Faible",false,developpeur1);
        tache2 = new Tache(2,"Finir la page index.php","Urgente",false,developpeur1);
        tache3 = new Tache(3,"Modifier la BDD","Urgente",true,developpeur1);
        tache4 = new Tache(4,"Configurer DNS","Urgente",false,developpeur2);
        tache5 = new Tache(5,"Configurer DHCP","Moyenne",false,developpeur2);

        projet1.ajouterUneTache(tache1);projet1.ajouterUneTache(tache2);projet1.ajouterUneTache(tache3);
    }

    @Test
    void projetTermine()
    {
        // Cas n°1 : le projet 1 n'est pas terminé
        projet1.projetTermine();
        boolean actual = projet1.projetTermine();
        boolean expected = false;
        assertEquals(expected,actual);

        // Cas n°2 : le projet 1 est terminé
        // Modifier les tâches 1 et 2 afin qu'elles soient terminées
        /*tache1.setEstTerminee(true);
        tache2.setEstTerminee(true);
        projet1.projetTermine();
        actual = projet1.projetTermine();
        expected = true;
        assertEquals(expected,actual);*/


    }

    @Test
    void avancementProjet()
    {
        //Cas n°1 : 33.33% pour le projet 1
        projet1.avancementProjet();
        double actual = projet1.avancementProjet();
        double expected = 33.33;
        assertEquals(expected,actual);


        //Cas n°2 : 66.67% pour le projet 1
        // Modifier la tâche 1 pour qu'elle soit terminée



        //Cas n°3 : 100% pour le projet 1
        // Modifier la tâche 2 pour qu'elle soit terminée

    }
}