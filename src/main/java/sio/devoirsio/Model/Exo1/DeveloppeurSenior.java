package sio.devoirsio.Model.Exo1;

import java.util.ArrayList;

public class DeveloppeurSenior extends Developpeur
{
    private ArrayList<Mission> lesMissions;
    private Specialite laSpecialite;

    public DeveloppeurSenior(int idDeveloppeur,String nomDeveloppeur, Specialite laSpecialite) {
        super( idDeveloppeur, nomDeveloppeur);
        this.laSpecialite = laSpecialite;
        this.lesMissions = new ArrayList<>();
    }
    public void ajouterMission(Mission mission) {
        lesMissions.add(mission);
    }
    @Override
    public Double calculerSalaire(){
        int dureeMission = 0;
        for(Mission mission : lesMissions){
            dureeMission = mission.getDuree();
        }
        return super.calculerSalaire() +dureeMission*laSpecialite.getTarif();
    }
    public Double getSalaireDeveloppeur(){
        return calculerSalaire();
    }
    @Override
    public String getInfos(){
        return getIdDeveloppeur() + " - " + getNomDeveloppeur() + " - "  + laSpecialite.getNomSpecialite();
    }
}
