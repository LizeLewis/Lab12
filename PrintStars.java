/**
 * Provides methods to print a number of stars.
 */
public class PrintStars {

    /**
     * Prints 5 stars
     */
    public void print5Stars() {
        for (int i = 0; i < 5;) {
            System.out.print("*");
            i++;
        }
        System.out.println();
    }

    /**
     * printStars is the method that is calling the number of stars and printing out that
     * many stars you add as an interjer in the test cases. it does not print out a negative value
     * so a negative vaule has no effect
     *
     * @param numStar  this is giving the amount a stars to print out when
     *                 numStar is greater than 0.
     */
    public void printStars(int numStar){
        if(numStar>0){
            for(int i=0; i < numStar; i++){
                System.out.print("*");
            } System.out.println();
        }
}

    public static void main(String[] args) {
        PrintStars runner = new PrintStars();
        runner.print5Stars();
        runner.printStars(4);
        runner.printStars(10);
        runner.printStars(-3);
    }
}
