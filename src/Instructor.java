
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
        this.assignedcourses = new ArrayList<>();
    }


    public String getInstructorNom(){return instructorNom;}
    public String getInstructorSpecialisation(){return instructorSpecialisation;}
    public int getInstructorId(){return instructorId;}


    public void setInstructorID(){this.instructorId = instructorId;}
    public void setInstructorNom(){this.instructorNom = instructorNom;}
    public void setInstructorSpecialisation(){this.instructorSpecialisation = instructorSpecialisation;}

    public void assignCours(Cours cours){assignedcourses.add(cours);}


    public void showcourses(){

        System.out.println("instructor: " + instructorNom +"\n specialty: "+ instructorSpecialisation);
        System.out.println("====assigned courses====");
        for (Cours c : assignedcourses){
            System.out.println("-" + c.Displayinfo());
        }
    }

}

