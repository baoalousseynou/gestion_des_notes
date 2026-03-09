package sn.albao.l2gl.app.model;

import sn.albao.l2gl.app.model.Etudiant;
import sn.albao.l2gl.app.model.Module;
public class Note {

    private Etudiant etudiant;
    private Module module;
    private double valeur;

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Module getModule() {
        return module;
    }

    public double getValeur() {
        return valeur;
    }


    public void setValeur(double valeur) {
        this.valeur = valeur;
    }

    public Note(Etudiant etudiant, Module module, double valeur){
        if (etudiant == null || module == null || valeur >= 20 || valeur <= 0){
            throw new IllegalArgumentException("Note invalide!");
        }else {
            this.etudiant = etudiant;
            this.module = module;
            this.valeur = valeur;
        }
    }

    public double points(){
        return valeur * module.getCoefficient();
    }




    @Override
    public String toString() {
        return String.format("Note{etudiant = %s  module = %s, valeur = %.2f, points = %.2f}",etudiant.getMatricule(),module.getLibelle(),getValeur(),points());
    }
}
