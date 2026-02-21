package sn.albao.app;

import sn.albao.model.Etudiant;
import sn.albao.model.Module;
import sn.albao.model.Note;
public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("ET01", "Elimane");
        Etudiant e5 = new Etudiant("ET05");
        e1.afficher();
        e5.afficher();

        Module m1 = new Module("MATH101", "Mathématiques", 5.0);
        m1.afficher();
        Module m2 =new Module("ALGO","ALGORITHMES");
        m2.afficher();

        Note n1 = new Note(e1, m1, 15);
        System.out.println("Points obtenus : " + n1.point());

        //Note n2 = new Note(e1, m1, 25);

        System.out.println(e1);
        System.out.println(m1);
        System.out.println(n1);

        System.out.println("\nBILAN TD2: Etudiants créés: "
                + Etudiant.getCompteur()
                + " Dernière note: " + n1.getValeur()
                + "/20 Points (coeff): " + n1.point());
    }

    }