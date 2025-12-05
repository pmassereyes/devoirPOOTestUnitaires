package sio.devoirsio.Model.Exo1;

public class Developpeur implements ISalaire, Comparable<Developpeur>
{
    private int idDeveloppeur;
    private String nomDeveloppeur;

    public Developpeur( int idDeveloppeur, String nomDeveloppeur) {
        this.nomDeveloppeur = nomDeveloppeur;
        this.idDeveloppeur = idDeveloppeur;
    }


    public int getIdDeveloppeur() {
        return idDeveloppeur;
    }

    public String getNomDeveloppeur() {
        return nomDeveloppeur;
    }

    public String getInfos(){
        return nomDeveloppeur + " - " + idDeveloppeur;
    }

    @Override
    public int compareTo(Developpeur o) {
        return (o.getSalaireDeveloppeur().compareTo(getSalaireDeveloppeur()));
    }

    @Override
    public Double calculerSalaire() {
        return 1500.0;
    }
    public Double getSalaireDeveloppeur(){
        return calculerSalaire();
    }
}
