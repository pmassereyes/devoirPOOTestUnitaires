package sio.devoirsio.Model.Exo1;

public class DeveloppeurJunior extends Developpeur
{
    private Double tarifHoraire;
    private int nbHeures;

    public DeveloppeurJunior(int idDeveloppeur, String nomDeveloppeur, Double tarifHoraire, int nbHeures) {
        super(idDeveloppeur, nomDeveloppeur);
        this.tarifHoraire = tarifHoraire;
        this.nbHeures = nbHeures;
    }
    public Double getTarifHoraire()
        {
        return tarifHoraire;
        }

        @Override
    public Double calculerSalaire() {
        return super.calculerSalaire() + (nbHeures*tarifHoraire);
    }
    public Double getSalaireDeveloppeur(){
        return calculerSalaire();
    }

    public int getNbHeures() {
        return nbHeures;
    }
    @Override
    public String getInfos(){
        return getIdDeveloppeur() + " - " + getNomDeveloppeur() + " - " + getTarifHoraire() + " - " + getNbHeures() ;
    }

}
