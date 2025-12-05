package sio.devoirsio.Model.Exo2;

import java.util.ArrayList;

public class Projet
{
    private int idProjet;
    private String nomProjet;
    private ArrayList<Tache> lesTaches;

    public Projet(int idProjet, String nomProjet) {
        this.idProjet = idProjet;
        this.nomProjet = nomProjet;
        this.lesTaches = new ArrayList<>();
    }

    public ArrayList<Tache> getLesTaches() {
        return lesTaches;
    }

    public void ajouterUneTache(Tache tache)
    {
        lesTaches.add(tache);
    }

    // Cette méthode permet de savoir si le projet est terminé ou pas
    // Un projet est terminé si toutes ses tâches sont terminées
    public boolean projetTermine()
    {
        boolean statut = false;
        for(Tache tache : lesTaches){
            if(tache.isEstTerminee()){
                statut = true;
            }
            statut = false;
        }
        return statut;
    }

    // Cette méthode permet de déterminer le taux (en pourcentage)
    // d'avancement du projet.
    // Pour le calculer on détermine le nombre de tâches terminées
    // par rapport au nombre de tâches total
    // Le pourcentage sera arrondi à 2 chiffres après la virgule
    public double avancementProjet() {
        int nbTachesTerminees = 0;
        double taux = 0;
        for (Tache tache : lesTaches) {
            if (tache.isEstTerminee()) {
                nbTachesTerminees++;
            }
            taux = (lesTaches.size() - nbTachesTerminees)*100;
        }
        return taux;
    }
}
