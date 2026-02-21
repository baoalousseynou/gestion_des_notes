package sn.albao.model;

public class Module {
    private String code;
    private String libelle;
    private double coefficient;

    public Module(String code, String libelle, double coefficient) {
        if(code.isBlank()){
            throw new IllegalArgumentException("Code invalide");
        }
        if(libelle.isBlank()){
            throw new IllegalArgumentException("Libelle invalide");
        }
        if(coefficient <=0){
            throw new IllegalArgumentException("Le coefficient doit etre superieur à 0");
        }

        this.code = code;
        this.libelle = libelle;
        this.coefficient = coefficient;
        }

    public String getCode() {
        return code;
    }

    public String getLibelle() {
        return libelle;
    }

    public double getCoefficient() {
        return coefficient;
    }

    public void setLibelle(String libelle) {
        if(libelle.isBlank()){
            throw new IllegalArgumentException("Libelle invalide");
        }
        this.libelle = libelle;
    }

    public Module(String code, String libelle) {
        this(code,libelle,1.0);
    }

    @Override
    public String toString() {
        return "Module{code=" + code + ", libelle=" + libelle + ", coefficient=" + coefficient + "}";
    }

    public void afficher() {
        System.out.println("Code : " + code + " Libelle : " + libelle + " Coefficient : " + coefficient);
    }
}