public class instructor_course {

    public static void main(String[] args){

        Instructor instructor1 = new Instructor(1, "random guy","linguistics");
        Cours cours1 = new Cours(1, "english", "this is a new cours");
        Cours cours2 = new Cours(2, "french", "this is another new cours");
        Cours cours3 = new Cours(3, "physics", "he is bad in physics");

        instructor1.assignCours(cours2);
        instructor1.assignCours(cours3);
        instructor1.showcourses();

    }

}
