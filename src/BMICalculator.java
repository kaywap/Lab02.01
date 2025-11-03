import java.util.Scanner;
import java.text.DecimalFormat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * BMI Calculator, calculates BMI with imperial units and converts to metric units
 * @author Kayla Cao
 * @version 11.03.2025
 * Flint session: https://app.flintk12.com/chats/c8676b34-913b-47ee-92c0-e7eb33baf599
 * MR. COCHRAN! TO GET 100% CODE COVERAGE, INPUT THESE VALUES IN THE ORDER GIVEN: 5'12", -5'10", 9'5", 0'11", abc, I am 5' 11" tall, -50, 0, 1500, I weigh 1 7 5 pounds
 * OR TO GET 90% CODE COVERAGE, INPUT: abc, 6'7", 130
 */

public class BMICalculator {
    /**
     * Convert imperial to metric units, perform the BMI calculation.
     *
     * @param inches
     * @param pounds
     * @return a person's BMI represented as kg/meters^2
     *
     */
    public static double computeBMI(int inches, int pounds) {
        double kg = pounds * 0.454;
        double meters = inches * 0.0254;
        return kg / (meters * meters);
    }

    /**
     * Uses a Scanner to prompt the user for info, process the
     * feet/inches conversion, calls the computeBMI method and prints the
     * correct information.
     *
     * @param args command line arguments, if needed
     *
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Matcher matcher = null;

        //height
        Pattern heightPattern = Pattern.compile("-?\\d+'\\d+\\\"");
        String height;
        int inches;

        System.out.print("Enter your height in feet and inches (Ex 6'1\"): ");
        while (true) {
            height = input.nextLine();
            height = height.replaceAll("\\s", ""); //get rid of spaces
            matcher = heightPattern.matcher(height); //checking height against heightPattern
            if (matcher.find()) {
                height = matcher.group();
            } else {
                System.out.print("Please input your height in the correct format (ex. 6'7\"): ");
                continue;
            }
            //parse string
            int feet = Integer.parseInt(height.substring(0, height.indexOf("\'"))); //from beginning of string to before '
            int tempInches = Integer.parseInt(height.substring(height.indexOf("\'") + 1, height.indexOf("\""))); //from after ' to "
            inches = feet * 12 + tempInches;

            //bad data
            if (tempInches >= 12) System.out.println("Do some math, carry the 1! " + tempInches + " inches isn't valid!");
            else if (feet < 0) System.out.println("You can't be negative height!");
            else if (feet > 8) System.out.println("Either a new world record or you're a liar! " + feet + " feet isn't valid!");
            else if (feet == 0) System.out.println("Either a new world record, you're a baby, or you're a liar! Our program doesn't support babies, go cry about it. " + feet + " feet isn't valid!");
            else break;
            System.out.print("Please input your height in the correct format (ex. 6'7\"): ");
        }
        //weight
        Pattern weightPattern = Pattern.compile("-?\\d+");
        String weight;
        int pounds;

        System.out.print("Enter your weight in pounds: ");
        while (true) {
            weight = input.nextLine();
            weight = weight.replaceAll("\\s", ""); //get rid of spaces
            matcher = weightPattern.matcher(weight); //checking weight against weightPattern
            if (matcher.find()) {
                weight = matcher.group();
            } else {
                System.out.print("Please input your weight in the correct format: ");
                continue;
            }
            //convert to integer
            pounds = Integer.parseInt(weight);
            if (pounds <= 0) System.out.println("You're weight must be greater than zero!");
            else if (pounds > 1400) System.out.println("Either a new world record or you're a liar! " + pounds + " pounds isn't valid!");
            else break;
            System.out.print("Please input your weight in the correct format: ");
        }
        //result
        DecimalFormat df = new DecimalFormat("0.00");
        System.out.println("Your BMI, expressed as weight(kg)/height(m)^2: " + df.format(computeBMI(inches, pounds)) + " kg/m^2");
    }
}