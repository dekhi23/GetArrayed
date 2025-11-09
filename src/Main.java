import java.util.Random;
import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        //1
        int[] dataPoints = new int[100];

        //2
        Random rnd = new Random();
        for (int i = 0; i < dataPoints.length; i++)
        {
            int val = rnd.nextInt(100)+1;
            dataPoints[i] = val;
            // System.out.println(dataPoints[i]);
        }

        // #3
        for(int i = 0; i < dataPoints.length; i++)
        {
            if(i != dataPoints.length - 1)
            {
                // System.out.print(dataPoints[i] + " | ");
            }
            else
            {
                // System.out.print(dataPoints[i] + "\n");
            }
        }

        //4
        int sum = 0;
        for(int i = 0; i < dataPoints.length; i++)
        {
            sum += dataPoints[i];
        }
        int average = sum / dataPoints.length;
        //  System.out.println("The sum of the random values in the array dataPoints is: " + sum);
        //  System.out.println("The average of the random values in the array dataPoints is: " + average);

        //5
        Scanner scan = new Scanner(System.in);
        // int intValue = SafeInput.getRangedInt(scan, "Enter an integer value between 1 and 100: ", 1, 100);

        // #6
        int occurrences = 0;
        for(int i = 0; i < dataPoints.length; i++)
        {
            // if(dataPoints[i] == intValue)
            {
                occurrences += 1;
            }
        }
        // System.out.println("The value you entered " + intValue + " occurred " + occurrences + " times within the dataPoints array."); // Return results for the number of occurrences

        // #7
        // int intValue2 = SafeInput.getRangedInt(scan, "Enter another integer value between 1 and 100: ", 1, 100);
        int firstPosition = -1;
        for(int i = 0; i < dataPoints.length; i++)
        {
            //  if(dataPoints[i] == intValue2)
            {
                firstPosition = i;
                break;
            }
        }
        if(firstPosition == -1)
        {
            // System.out.println("The value you entered "+intValue2+" is not in the array.");
        }
        else
        {
            //  System.out.println("The value you entered "+intValue2+" first occurred at array index "+firstPosition+".");
        }

        // #8
        int minimum = dataPoints[0];
        int maximum = dataPoints[0];
        for(int i = 1; i < dataPoints.length; i++)
        {
            if(dataPoints[i] < minimum)
            {
                minimum = dataPoints[i];
            }
            else if(dataPoints[i] > maximum)
            {
                maximum = dataPoints[i];
            }
        }
        //   System.out.println("The minimum and maximum values of the dataPoints array is "+minimum+" and "+maximum+", respectively."); // Return results for the minimum and maximum of dataPoints

        // #9
        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));

    }

    public static double getAverage(int[] values)
    {
        int sum = 0;
        for(int i = 0; i < values.length; i++)
        {
            sum += values[i];
        }
        int average = sum / values.length;
        return average;
    }
}