package sn.albao.l2gl.app.model;

public class Etudiant {
    private static int compteur=0;
    private String matricule;
    private String nom;


    public static int getCompteur() {
        return compteur;
    }

    public String getMatricule() {
        return matricule;
    }

    public String getNom() {
       return nom;
    }

    public void setNom(String nom) {
        if (nom.isBlank()){
            throw new IllegalArgumentException("Nom invalide!");
        }else
            this.nom = nom;
    }





    public Etudiant(String matricule,String nom){
        if (nom.isBlank() || matricule.isBlank()){
            throw new IllegalArgumentException("Etudiant invalide!\nVeuillez ajouter le nom et le matricule correctement");
        }else {
            this.matricule = matricule;
            this.nom = nom;
            compteur++;
        }
    }

    public Etudiant(String matricule){
        this(matricule,"inconnu");
    }

    public void afficher(){
        System.out.println(matricule + " - " + nom);
    }

    @Override
    public String toString() {
        return String.format("Etudiant{Matricule = %s, Nom = %s}",getMatricule(),getNom());
    }
}
