package sn.albao.l2gl.app;

import sn.albao.l2gl.app.model.Etudiant;
import sn.albao.l2gl.app.model.Module;
import sn.albao.l2gl.app.model.Note;

public class Main {
    public static void main(String[] args){
        Etudiant e1 = new Etudiant("L2GLG3098","Al Ousseynou Bao ");

        e1.afficher();

        Module module1 = new Module("algo","Algorithme",3);
        Module module2 = new Module("math","Mathématique");

        Note note0001 = new Note(e1, module1, 18);
        note0001.points();
        Note note0002 = new Note(e1,module2,16);


        System.out.println(note0001);


    }
}
