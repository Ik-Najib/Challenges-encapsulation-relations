import java.util.ArrayList;

public class Instructor {
    int instructorId;
    String instructorNom;
    String instructorSpecialisation;
    ArrayList<Cours> assignedcourses;


    public Instructor(int instructorId, String instructorNom, String instructorSpecialisation) {
        this.instructorId = instructorId;
        this.instructorNom = instructorNom;
        this.instructorSpecialisation = instructorSpecialisation;
        this.assignedcourses = new ArrayList<Cours>();
    }


    public String getInstructorNom(){return instructorNom;}
    public String getInstructorSpecialisation(){return instructorSpecialisation;}
    public int getInstructorId(){return instructorId;}


    public void setInstructorID(){this.instructorId = instructorId;}
    public void setInstructorNom(){this.instructorNom = instructorNom;}
    public void setInstructorSpecialisation(){this.instructorSpecialisation = instructorSpecialisation;}

    public void ajouterCours(Cours c)(){
        assignedcourses.add(Cours c);
    }



}

