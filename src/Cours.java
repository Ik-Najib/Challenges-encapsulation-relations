public class Cours {
int coursId;
String coursTitre;
String coursDesc;

public Cours(int coursId, String coursTitre, String coursDesc){
    this.coursId = coursId;
    this.coursTitre = coursTitre;
    this.coursDesc = coursDesc;
}

    public int getCoursId() {return coursId;}
    public String getCoursTitre() {return coursTitre;}
    public String getCoursDesc() {return coursDesc;}

    public void setCoursId(int coursId) {this.coursId = coursId;}
    public void setCoursTitre(String coursTitre) {this.coursTitre = coursTitre;}
    public void setCoursDesc(String coursDesc) {this.coursDesc = coursDesc;}

    @Override
    public String toString() {
        return "Cours [ID = " + coursId + ", Titre = " + coursTitre + ", description = " + coursDesc + "]";
    }

    public String Displayinfo(){
        return "Cours [ID = " + coursId + ", Titre = " + coursTitre + ", description = "+ coursDesc+ "]";
    }
}
