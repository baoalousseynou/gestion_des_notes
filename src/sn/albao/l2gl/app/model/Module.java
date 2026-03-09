package sn.albao.l2gl.app.model;

public class Module {
    private String code;
    private String libelle;
    private int coefficient;

    public Module(String code, String libelle, int coefficient) {
        if (code.isBlank() || libelle.isBlank() || coefficient < 0){
              throw new IllegalArgumentException("veuiller remplir tous les champs correctement (code, libelle)");
        }else {
            this.libelle = libelle;
            this.code = code;
            this.coefficient =coefficient;
        }
    }

    public String getCode() {
        return code;
    }

    public Module (String code, String libelle){
        this(code, libelle, 1);
    }

    public int getCoefficient() {
        return coefficient;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String toString() {
        return String.format("Module{code = %s, libelle = %s, coefficient = %d}",getCode(),getLibelle(),getCoefficient());
    }
}
