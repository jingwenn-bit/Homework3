public class PositiveInteger {

    private int num;
    private PositiveInteger(int number){
        num = number;
    }

    public boolean isPerfect(){
        int sum = 0;
        for (int i = 1; i <=num / 2; i++){
            if (num % i == 0){
                sum += i;
            }
        }
        return sum == num;
    }

    public boolean isAbundant(){
        int sum = 0;
        for (int i = 1; i <= num / 2; i++){
            if (num % 1 == 0){
                sum += 1;
            }
        }
        return sum > num;
    }


}
