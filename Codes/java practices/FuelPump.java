class FuelException extends Exception {
    FuelException(String message) {
        super(message);
    }
}

public class FuelPump {
    private int fillCount = 0;

    public int getFillCount() {
        return fillCount;
    }

    public void fill(int litres) throws FuelException {
        if (litres % 5 != 0) {
            throw new FuelException("Pump accepts multiples of 5 only");
        } else if (litres > 40) {
            throw new FuelException("Limit is 40 litres per fill");
        } else {
            fillCount++;
            System.out.println("Filled " + litres + " litres");
        }
    }

    public static void main(String[] args) {
        FuelPump p = new FuelPump();
        int[] requests = {25, 12, 60, 40};
        try {
            for (int litres : requests) {
                try {
                    p.fill(litres);
                } catch (FuelException e) {
                    System.out.println(e.getMessage());
                } finally {
                    System.out.println("Fill attempt finished.");
                }
            }
            System.out.println("ALL REQUESTS PROCESSED");
            System.out.println("Successful fills: " + p.getFillCount());
        } catch (Exception e) {
            System.out.println("Error occured: " + e.getMessage());
        }
    }
}