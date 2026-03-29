package project;
import java.util.ArrayList;
import java.util.Scanner;
public class ticketSystem {
    public void start(){
        // This will have the operations of the ticket selling process
        // Request input for age
        // Request input for gender
        // Present all ticket purchasing possibilities
        // Have ther user
        Scanner scanner = new Scanner(System.in);
        User individual = new User(requestAge(scanner), requestGender(scanner));
        presentCompetitions(individual, scanner);
        displayTickets(individual);
        scanner.close();

        
    }
    private int requestAge(Scanner scanner){
        System.out.print("Enter your age: ");
        return scanner.nextInt();
    }

    private String requestGender(Scanner scanner){
        boolean correctGenderInput = false;
        String gender = "";
        while(!correctGenderInput){
            System.out.print("Enter your gender (girl or boy): ");
            gender = scanner.nextLine().toLowerCase();
            if(gender.equals("girl") || gender.equals("boy")){
                correctGenderInput = true;
            }
            else{
                System.out.println("Please enter girl or boy...");
            }
        }
        return gender;
    }

    private void presentCompetitions(User individual, Scanner scanner){
        Competitions comps = new Competitions();
        ArrayList<String> qualifiedComps = comps.chooseCompetition(individual);
        System.out.println("You qualify for the following: ");
        for(int i = 0; i < qualifiedComps.size(); i++){
            if(i == 0){
                System.out.print(qualifiedComps.get(i));
            }
            else if((i + 1) == qualifiedComps.size()){
                System.out.println(", " + qualifiedComps.get(i) + ".");
            }
            else{
                System.out.print(", " + qualifiedComps.get(i));
            }
        }
        boolean completeStop = false;
        while(true){
            System.out.println("What Competition would you like to register for? (Choose one at a time): ");
            for(int i = 0; i < qualifiedComps.size(); i++){
                if(scanner.nextLine().toLowerCase().equals(qualifiedComps.get(i))){
                    individual.addTicketsPurchased(qualifiedComps.get(i));
                    qualifiedComps.remove(i);
                    break;
                }
                else if((i+1) == qualifiedComps.size()){
                    System.out.println("Please choose an option that was presented...");
                }
            }
            while(true){
                System.out.print("Would you like to register for any other Competitions? (Y/N) ");
                if(scanner.nextLine().toLowerCase().equals("y")){
                    break;
                }
                else if(scanner.nextLine().toLowerCase().equals("n")){
                    completeStop = true;
                    break;
                }
            }
            if(completeStop){
                break;
            }
            
        }
        
    } 
    private void displayTickets(User individual){
        ArrayList tickets = individual.getTicketsPurchased();
        System.out.println("Tickets Purchased: ");
        for(int i = 0; i < tickets.size(); i++){
            if((i+1) == tickets.size()){
                System.out.print(", " + tickets.get(i) + ".\n");
            }
            else if(i == 0){
                System.out.print(tickets.get(i));
            }
            else{
                System.out.print(", " + tickets.get(i));
            }
        }
    }
}
