public class CoatExperimentSimulator {

    private int numberOfPeople;

    public CoatExperimentSimulator(int numPpl){
        numberOfPeople = numPpl;
    }

    public int numPplWhoGotTheirCoat(int[] permutation){
        int count = 0;
        for (int i = 0; i < permutation.length; i++){
            if (permutation[i] == i + 1){
                count++;
            }
        }
        return count;
    }

    public int [] simulatecoatExperiment(int iterations){
        int[] results = new int[iterations];
        for (int i = 0; i < iterations; i++){
            int[] randomArrangement = RandomOrderGenerator.getRandomOrder(numberOfPeople);
            results[i] = numPplWhoGotTheirCoat(randomArrangement);
        }
        return results;
    }

    public double answerToQuestionOne(int[] results){
        int zeroCount = 0;
        for (int r : results){
            if (r == 0){
                zeroCount++;
            }
        }
        return (double) zeroCount / results.length;
    }


}
