import java.util.*;

public class Needle {
    private Random generator;

    public Needle(){
        generator = new Random();
    }

    public double runExperiment(int totalDrops){
        int hits = 0;

        for (int i = 0; i < totalDrops; i++){
            double yLow = 2.0 * generator.nextDouble();
            double alpha = Math.PI * generator.nextDouble();
            double yHigh = yLow + Math.sin(alpha);

            if (yHigh >= 2.0){
                hits++;
            }
        }

        if (hits == 0) return Double.POSITIVE_INFINITY;

        return (double) totalDrops / hits;
    }

    public static void main(String[] args){
        Needle n = new Needle();
        System.out.println(n.runExperiment(100_000));
    }
}
