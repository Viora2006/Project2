    public class Party {
    private String firstName;
    private String lastName;
    private int partySize;
    private int arrivalTime;
    private int seatingTime;

    public Party(String firstName, String lastName, int partySize, int arrivalTime){
        this.firstName = firstName;
        this.lastName = lastName;
        this.partySize = partySize;
        this.arrivalTime = arrivalTime;
        this.seatingTime = -1;
    }
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public int getPartySize() {
        return partySize;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public int getSeatingTime() {
        return seatingTime;
    }

    public void setSeatingTime(int seatingTime) {
        this.seatingTime = seatingTime;
    }

    public int getWaitTime() {
        if (seatingTime == -1) {
            return -1;
        }
        return seatingTime - arrivalTime;
    }

    public boolean hasBeenSeated() {
        return seatingTime != -1;
    }

    public String toString() {
        return getFullName() + " (" + partySize + ")";
    }

    
}
