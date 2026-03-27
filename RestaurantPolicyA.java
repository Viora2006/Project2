import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
public class RestaurantPolicyA{
    private ArrayList<Table> tables;
    public RestaurantPolicyA(){
        tables = scanTables("tables.txt");
    }
    public ArrayList<Table> getTables(){
        return tables;
    }

    private ArrayList<Table> scanTables(String filename){
        ArrayList<Table> tables = new ArrayList<>();

        try {
            Scanner fileScanner = new Scanner(new File(filename));
            while(fileScanner.hasNextLine()){
                String line = fileScanner.nextLine();
                String[] parts = line.split(" ");
                int tableId = Integer.parseInt(parts[0]);
                int seats = Integer.parseInt(parts[1]);
                ArrayList<Integer> combinable = new ArrayList<>();
                for (int i = 2; i<parts.length; i++){
                    combinable.add(Integer.parseInt(parts[i]));
                }
                Table table = new Table(tableId, seats, combinable);
                tables.add(table);
            }
            fileScanner.close();
            }
            catch(Exception e){
            System.out.println("Error with reading the file");
            }
             return tables;

 }






public static void main(String args[]){
    int totalTimesToAddUp = 0;
    int totalServed = 0;
    int maxWait = 0;
    Scanner scanner = new Scanner(System.in);
    RestaurantPolicyA Restaurant = new RestaurantPolicyA();
    @SuppressWarnings("unchecked")
    LinkedQueue<Party> waitlist = new LinkedQueue();
    boolean endprogram = false;
    boolean timeAdvanced = false;
    int globalTime = 1;
    int waitlistLine = 0;
        System.out.println("H Print Help Message");
        System.out.println("J Join the waitlist(FirstName LastName PartySize)");
        System.out.println("V view the current waitlist");
        System.out.println("Q Quit");
    while (!endprogram){
        System.out.println("Time " + globalTime + ":");

        if (timeAdvanced){
        if(false == waitlist.isEmpty()){
        Party partyToSit  = waitlist.getFront();
        String firstName = partyToSit.getFirstName();
        String lastName = partyToSit.getLastName();
        int partySize = partyToSit.getPartySize();

        Table target = null;
        Table target2 =null;
        if (partySize<=4){
        for (int i = 0; i<Restaurant.getTables().size(); i++){
              Table current = Restaurant.getTables().get(i);
              if (current.getAvailableAtTime()<=globalTime){
                current.freeTable();

              }
              if ((target==null)&&(current.getSeats()>=partySize)&&(current.isAvailable())){
                target = current;
              }
              if ((target!=null)&&(current.getSeats()>=partySize)&&(current.getSeats()<target.getSeats())&&(current.isAvailable())){

                target = current;
              }




         }
        }
        if (partySize<=8 && partySize>4){
            
            for (int i = 0; i<Restaurant.getTables().size();i++){
                 Table current1 = Restaurant.getTables().get(i);
                 if (current1.getAvailableAtTime()<=globalTime){
                 current1.freeTable();
                }
                 if (current1.isAvailable()){
                
              
               ArrayList<Integer> possibleTables = current1.getCombinableTableIds();
               for (int j = 0; j<possibleTables.size();j++){
                   Table current2 = Restaurant.getTables().get(possibleTables.get(j)-1);
                if ((target2==null)&&(current1.getSeats()+current2.getSeats()>=partySize)&&(current1.isAvailable())&&(current2.isAvailable())){
                    target2 = current2;
                    target = current1;
                    continue;
                }
                 if ((target2!=null)&&(current1.getSeats()+current2.getSeats()>=partySize)&&(current1.isAvailable())&&(current2.isAvailable())){
                 int currentTotal = current1.getSeats() + current2.getSeats();
                 int targetTotal = target.getSeats() + target2.getSeats();

                 if (currentTotal < targetTotal){
                  target = current1;
                  target2 = current2;
                  continue;
                     }

                if (currentTotal == targetTotal){
                if (current1.getTableId() < target.getTableId()){
                      target = current1;
                     target2 = current2;
                     continue;
                 }

                 if ((current1.getTableId() == target.getTableId()) && (current2.getTableId() < target2.getTableId())){
                  target = current1;
                  target2 = current2;
                     continue;
            }
            }
            }


            }
            }
            }
            }


        if (target!=null){
            int waitTime = globalTime - partyToSit.getArrivalTime();
        if (target2 != null){
        System.out.println("Now Seating: " +firstName+" " + lastName + " (" + partySize +") at Tables " + target.getTableId() + " and " + target2.getTableId() + " | Wait Time: " + waitTime);
        }
        else{  System.out.println("Now Seating: " +firstName+" " + lastName + " (" + partySize +") at Table " + target.getTableId() + " | Wait Time: " + waitTime );

            }
            int whenTableOpens = globalTime + (10 + 2*partySize);
            target.occupiedUntil(whenTableOpens);
            if(target2!=null){
                target2.occupiedUntil(whenTableOpens);
            }
            
            if (maxWait==0 || maxWait<waitTime){
                maxWait = waitTime;

            }
            totalTimesToAddUp = totalTimesToAddUp +(globalTime-partyToSit.getArrivalTime());
            totalServed++;
            waitlist.dequeue();
            waitlistLine--;     
        }
    }
        
        timeAdvanced = false;
        }

        System.out.print("Please enter your choice: ");
        String input = scanner.nextLine();

         if (input.trim().isEmpty()){

                globalTime++;
                timeAdvanced = true;
                continue;

            }

        else{
        char command = input.charAt(0);
        if (command == 'H'){
        System.out.println("H Print Help Message");
        System.out.println("J Join the waitlist(FirstName LastName PartySize)");
        System.out.println("V view the current waitlist");
        System.out.println("Q Quit");
        timeAdvanced = true;
        globalTime++;
            continue;
            
        }

         if (command == 'J'){
            String[] parts = input.split(" ");
            if (parts.length==4){
                String firstName = parts[1];
                String lastName = parts[2];
                int partySize = Integer.parseInt(parts[3]);
                if (partySize>8||partySize<=0){
                    System.out.println("Party size is invalid");
                    continue;
                }

                Party newParty = new Party(firstName, lastName,partySize, globalTime);
                waitlist.enqueue(newParty);
                waitlistLine++;
                System.out.println(firstName + " " + lastName + " (" + partySize + ") has joined the waitlist.");
                System.out.println("You are currently #" + waitlistLine + " in line.");
                globalTime++;
                timeAdvanced = true;
                continue;

            }
            else {
                System.out.println("Incorrect input, press H for help.");
                continue;
            }

        }

        if (command == 'V'){
            LinkedQueue<Party> temp = new LinkedQueue<>();
            System.out.println("Current Waitlist:");
                // to prevent internal access!!!
                while (!waitlist.isEmpty()){
                Party p = waitlist.getFront();
                System.out.println(p);
                temp.enqueue(waitlist.dequeue());
            }

                
             while (!temp.isEmpty()){
             waitlist.enqueue(temp.dequeue());
            }
           
           timeAdvanced = true;
            globalTime++;

         }

        if (command =='Q'){
            if (totalServed>0){
            System.out.println("Goodbye");
            System.out.printf("Average wait time: %.2f\n",(totalTimesToAddUp/(double)totalServed));
            System.out.println("Maximum wait time: " + maxWait);
            System.out.println("Total parties served: " + totalServed);
            
            }
            else {System.out.println("No parties were served today.");

            }
            scanner.close();
            break;
        }

        }

    }

}
}