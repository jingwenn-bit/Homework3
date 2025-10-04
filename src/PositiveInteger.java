public class PositiveInteger {

    private int num;

    private PositiveInteger(int number) {
        num = number;
    }

    public boolean isPerfect() {
        int sum = 0;
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }
        return sum == num;
    }

    public boolean isAbundant() {
        int sum = 0;
        for (int i = 1; i <= num / 2; i++) {
            if (num % 1 == 0) {
                sum += 1;
            }
        }
        return sum > num;
    }

    public boolean isNarcissistic() {
        int temp = num;
        int digits = String.valueOf(num).length();
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, digits);
            temp /= 10;
        }
        return sum == num;
    }

    public static void main(String[] args) {
        PositiveInteger n1 = new PositiveInteger(6);
        System.out.println("6 is perfect? " + n1.isPerfect());      // true
        System.out.println("6 is abundant? " + n1.isAbundant());    // false
        System.out.println("6 is narcissistic? " + n1.isNarcissistic()); // false

        PositiveInteger n2 = new PositiveInteger(12);
        System.out.println("12 is perfect? " + n2.isPerfect());     // false
        System.out.println("12 is abundant? " + n2.isAbundant());   // true

        PositiveInteger n3 = new PositiveInteger(153);
        System.out.println("153 is narcissistic? " + n3.isNarcissistic());
    }
}