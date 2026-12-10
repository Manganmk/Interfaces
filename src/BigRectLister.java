import java.awt.Rectangle;
import java.util.ArrayList;

public class BigRectLister
{

    public static void main(String[] args)
    {

        ArrayList<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle(0, 0, 1, 1));
        rectangles.add(new Rectangle(0, 0, 3, 3));
        rectangles.add(new Rectangle(0, 0, 2, 2));
        rectangles.add(new Rectangle(0, 0, 5, 5));
        rectangles.add(new Rectangle(0, 0, 1, 3));
        rectangles.add(new Rectangle(0, 0, 4, 2));
        rectangles.add(new Rectangle(0, 0, 2, 3));
        rectangles.add(new Rectangle(0, 0, 6, 4));
        rectangles.add(new Rectangle(0, 0, 1, 2));
        rectangles.add(new Rectangle(0, 0, 10, 1));

        Filter filter = new BigRectangleFilter();

        System.out.println("All 10 rectangles:");
        System.out.printf("%-4s %6s %7s %10s  %s%n", "#", "Width", "Height", "Perimeter", "Big?");
        System.out.println("=".repeat(40));
        int number = 1;
        for (Rectangle r : rectangles)
        {

            int perimeter = 2 * (r.width + r.height);
            String big = filter.accept(r) ? "YES" : "no";
            System.out.printf("%-4d %6d %7d %10d  %s%n", number, r.width, r.height, perimeter, big);
            number++;

        }

        System.out.println();
        System.out.println("Rectangles with a perimeter greater than 10:");
        System.out.printf("%-4s %6s %7s %10s%n", "#", "Width", "Height", "Perimeter");
        System.out.println("=".repeat(40));
        number = 1;
        int bigCount = 0;
        for (Rectangle r : rectangles)
        {

            if (filter.accept(r))
            {

                int perimeter = 2 * (r.width + r.height);
                System.out.printf("%-4d %6d %7d %10d%n", number, r.width, r.height, perimeter);
                bigCount++;

            }

            number++;

        }

        System.out.println("=".repeat(40));
        System.out.println(bigCount + " of " + rectangles.size() + " rectangles have a big perimeter.");

    }
}