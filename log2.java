public class log2 {
    public static void main(String[] args) {
        double[] temps = {2.5, 3.0, 15.0, 4.2, -1.0, 22.0, 3.8, 5.0};
        double sum = 0.0;
        int validSensorCount = 0;

        for (int i = 0; i < temps.length; i++) {
            if (temps[i] <= 10.0) {
                sum += temps[i];
                validSensorCount++;
            } else {
                System.out.println("Sensor " + i + ": " + temps[i] + "C - ERROR: Reading Ignored");
            }
        }

        double average = sum / validSensorCount;
        System.out.println("Total Valid Sensors Found: " + validSensorCount);
        System.out.println("Final Average Temperature: " + average + "C");
    }
}