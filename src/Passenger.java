package LA5Q;

public class Passenger {

    private String name;
    private String seat;

    public Passenger(String name) {
        this.name = name;
        this.seat = null; //assigned during boarding
    }

    public void assignSeat(String seat) {
        this.seat = seat;
    }

    public String getSeat() {
        return seat;
    }

    public String getName() {
        return name;
    }
}
