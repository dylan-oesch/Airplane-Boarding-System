package LA5Q;

import java.util.*;

    /*
    BoardingSystem manages:
    1. check-in Queue > Queue(LinkedList)
    2. Seat Map > ArrayList (linear, index-based)
    3. Disembarking > Stack (LIFO, reverse of boarding)

    Rationale
    Queue: FIFO matches real-world first-come-first-served check-in.
    ArrayList: Seat map is a fixed size allowing easy seat assignment and printing.
    Stack: Passengers board back to front so the last passenger to board is at the
    top (front), so popping the stack gives a front-to-back exit.
     */

    public class BoardingSystem {

        //check in Queue
        private Queue<Passenger> checkInQueue = new LinkedList<>();

        //list for seat map (90 seats for 15 rows x 6 seats)
        private List<Passenger> seatMap = new ArrayList<>();

        //disembark stack
        private Stack<Passenger> disembarkStack = new Stack<>();

        //getter for the check-in queue
        public Queue<Passenger> getCheckInQueue() {
            return checkInQueue;
        }

        //assign fields for seat map
        private final int ROWS = 15;
        private final int COLS = 6;
        private final char[] COL_LETTERS = {'A', 'B', 'C', 'D', 'E', 'F'};


        public BoardingSystem() {

            //Initialize seat map with 90 null values
            for (int i = 0; i < ROWS * COLS; i++) {
                seatMap.add(null);
            }
        }

        //add passenger to check-in queue
        public void addPassenger(String name) {
            checkInQueue.add(new Passenger(name));
            System.out.println(name + " added to check-in queue.");
        }

        //remove passenger by name (supports batch removal)
        public void removePassengerByName(String name){
            Iterator<Passenger> it = checkInQueue.iterator();
            boolean found = false;
            while(it.hasNext()){
                Passenger p = it.next();
                if(p.getName().equalsIgnoreCase(name)){
                    it.remove();
                    System.out.println(name + " removed from the check-in queue.");
                    found = true;
                    break;
                }
            }
            if(!found){
                System.out.println(name + " not found in the check-in queue.");
            }
        }

        //print the check-in queue
        public void printQueue() {
            System.out.println("\nCurrent check-in queue:");

            if (checkInQueue.isEmpty()) {
                System.out.println("There are no passengers in the check-in queue.");
                return;
            }

            System.out.print("[");
            int count = 0;
            int size = checkInQueue.size();
            for (Passenger p : checkInQueue) {
                System.out.print(p.getName());
                if (count < size -1) System.out.print(", ");
                count++;
            }
            System.out.println("]");
        }

        //generate seat label (e.g., 3C)
        private String generateSeatLabel(int index) {
            int row = (index / COLS) + 1;
            int col = index % COLS;
            return row + "" + COL_LETTERS[col];
        }

        //board passengers into the first available seats (back to front)
        public void boardPassengers() {

            //check if there are any passengers to board
            if (checkInQueue.isEmpty()) {
                System.out.println("\nThere are no passengers in the check-in queue to board.");
                return;
            }

            System.out.println("\nBoarding now...");

            for (int i = seatMap.size() - 1; i >= 0; i--) {

                if (seatMap.get(i) == null && !checkInQueue.isEmpty()){
                    Passenger p = checkInQueue.remove();
                    String seatLabel = generateSeatLabel(i);
                    p.assignSeat(seatLabel);
                    seatMap.set(i, p);
                    disembarkStack.push(p);
                    System.out.println(p.getName() + " boarded -> Seat " + seatLabel);
                }
            }

            if (!checkInQueue.isEmpty()) {
                System.out.println("\nPlane is full! Remaining passengers could not board. ");
            }
        }

        //print seat map 15x6
        public void printSeatmap() {
            System.out.println("\n===== SEAT MAP (15 rows x 6 seats) =====");

            for (int row = 0; row < ROWS; row++) {
                System.out.printf("Row %2d: ", (row + 1));

                for (int col = 0; col < COLS; col++) {
                    int index = row * COLS + col;
                    Passenger p = seatMap.get(index);

                    String seatDisplay;
                    if (p == null) {
                        seatDisplay = generateSeatLabel(index) +" EMPTY";

                    } else {
                        seatDisplay = p.getSeat() + " " + p.getName();
                    }

                    //reserve 10 characters per seat for alignment
                    System.out.printf("[%-10s] ", seatDisplay);
                }
                System.out.println();
            }
        }


        //Disembark passengers front-to-back
        public void disembark() {

            if(disembarkStack.isEmpty()){

                //check if any passengers on the plane
                System.out.println("\nNo passengers on the plane to disembark.");
                return;
            }

            System.out.println("\nDisembarking passengers...");

            while (!disembarkStack.isEmpty()) {
                Passenger p = disembarkStack.pop();
                System.out.println(p.getName() + " left the plane (Seat " + p.getSeat() + ")");
            }

            for (int i = 0; i < seatMap.size(); i++) {
                seatMap.set(i, null);
            }
        }
    }
