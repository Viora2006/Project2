import java.util.ArrayList;
public class Table {
    private int tableId;
    private int seats;
    private ArrayList<Integer> combinableTableIds;
    private boolean available;
    private int availableAtTime;

    public Table(int tableId, int seats, ArrayList<Integer> combinableTableIds){
        this.tableId = tableId;
        this.seats = seats;
        this.combinableTableIds = combinableTableIds;
        this.available = true;
        this.availableAtTime = 0;
    }
    public int getTableId() {
        return tableId;
    }

        public int getSeats() {
        return seats;
    }

    
    public ArrayList<Integer> getCombinableTableIds() {
        return combinableTableIds;
    }

    public boolean isAvailable() {
        return available;
    }

    public int getAvailableAtTime() {
        return availableAtTime;
    }

    
    public void occupiedUntil(int time) {
     available = false;
     availableAtTime = time;
    }

    public void freeTable() {
        available = true;
         availableAtTime = 0;
    }

   
    public boolean canCombineWith(int otherTableId) {
    return combinableTableIds.contains(otherTableId);
    }

    
    
    public String toString() {
        return "Table " + tableId + " (" + seats + " seats)";
    }
}



