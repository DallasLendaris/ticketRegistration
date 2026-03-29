package project;
import java.util.ArrayList;


public class Competitions {
    ArrayList<String> options = new ArrayList();
    public ArrayList<String> chooseCompetition(User obj){
        // "girl" = 0, "boy" = 1
        int gender = obj.getGender();
        int age = obj.getAge();
        if(gender == 1 && age > 7 && age < 10){
            options.add("Storytelling");
        }
        else if(gender == 0 && age > 7 && age < 10){
            options.add("Drawing");
        }
        else if(gender == 1 && age > 11 && age < 15){
            options.add("Quiz");
        }
        else if(gender == 0 && age > 10 && age < 15){
            options.add("Essay Writing");
        }
        else if(age < 6){
            options.add("Rhyming");
        }
        else if(age > 20){
            options.add("Poetry");
        }
        return options;
    }
}
