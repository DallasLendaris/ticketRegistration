package project;
import java.util.ArrayList;

public class User {
    private int age;
    private int gender;
    private ArrayList<String> ticketsPurchased = new ArrayList<>();

    public User(int a, String g){
        age = a;
        gender = convertGender(g);
    }

    public void addTicketsPurchased(String ticketType){
        ticketsPurchased.add(ticketType);
    }
    public ArrayList<String> getTicketsPurchased(){
        return ticketsPurchased;
    }
    public int getAge(){
        return age;
    }
    public int getGender(){
        // 0 = "girl"
        // 1 = "boy"
        return gender;
    }

    public int convertGender(String gender){
        if(gender.equals("girl")){
            return 0;
        }
        else if(gender.equals("boy")){
            return 1;
        }
        else{
            throw new IllegalArgumentException("Invalid gender input. Please use 'girl' or 'boy'.");
        }
    }
}
