public class project {
    static final int FINE_FOR_20_TO_40 = 500;
    static final int FINE_FOR_40_TO_60 = 1000;
    static final int FINE_FOR_60_TO_80 = 1500;
    static final int FINE_FOR_80_TO_100 = 2000;
    static final int TOWN_SPEED_LIMIT = 60;

    public static void main(String[] args) {
        int carSpeed = 130;
        int overSpeed = getOverSpeed(carSpeed);
        System.out.println("count of fines: " + countFines(carSpeed));
        System.out.println("over speed: " + overSpeed);
        printFine(overSpeed);
    }

    public static int countFines(int carSpeed) {
        int fineCount = 0;
        if (carSpeed > 120) {
            fineCount++;
        }
        return fineCount;
    }

    public static int getOverSpeed(int carSpeed) {
        return carSpeed - TOWN_SPEED_LIMIT;
    }
    public static void printFine(int overSpeed) {
        if(overSpeed > 20 && overSpeed <= 40) {
            System.out.println("Fine: " + FINE_FOR_20_TO_40);
        } else if(overSpeed > 40 && overSpeed <= 60) {
            System.out.println("Fine: " + FINE_FOR_40_TO_60);
        } else if(overSpeed > 60 && overSpeed <= 80) {
            System.out.println("Fine: " + FINE_FOR_60_TO_80);
        } else if(overSpeed > 80 && overSpeed <= 100) {
            System.out.println("Fine: " + FINE_FOR_80_TO_100);
        } else if(overSpeed > 100) {
            System.out.println("Fine: " + (FINE_FOR_80_TO_100 + (overSpeed - 100) * 50));
        } else {
            System.out.println("Fine: 0");
        }
    }
}
