import java.util.Scanner;
import static java.lang.Math.*;



public class TrigonometryLab {
    public static void main (String[] args) {
        Scanner input = new Scanner (System.in);


        // PROBLEM NUMBER 1
        System.out.print("1. ");
        System.out.print("Enter angle in degrees: ");
        double angleDeg = input.nextDouble();
        double angleRad = Math.toRadians(angleDeg); // this convert degrees to radians

        System.out.println("Choose a function: 1=sin, 2=cos, 3=tan, 4=cot, 5=sec, 6=csc");
        int function = input.nextInt();

        double result = 0;

        if (function == 1) {
            result = Math.sin(angleRad);
        } else if (function == 2) {
            result = Math.cos(angleRad);
        } else if (function == 3) {
            result = Math.tan(angleRad);
        } else if (function == 4) {
            result = 1.0 / Math.tan(angleRad);
        } else if (function == 5) {
            result = 1.0 / Math.cos(angleRad);
        } else if (function == 6) {
            result = 1.0 / Math.sin(angleRad);
        } else {
            System.out.println("Invalid choice.");
            return;
        }
        System.out.println("Result = " + result);

        /* Critical Thinking (Problem 1):
           1. I learned that Java's trig functions only work in radians,
              so I have to convert degrees to radians before using them.

           2. Some angles make the functions blow up (like tan(90)),
              and that’s because the denominator becomes zero.

           3. The reciprocal functions are just the inverse,
              so I used 1 divided by the normal trig function.
        */


        // ================================================================


        // PROBLEM NUMBER 2
        System.out.print("2. ");
        System.out.print("Enter angle in degrees (0-360): ");
        double angle = input.nextDouble();

        angle = angle % 360;

        if (angle == 0 || angle == 180 || angle == 360 || angle == 90 || angle == 270) {
            System.out.println("The angle lies on an axis.");
        } else if (angle > 0 && angle < 90) {
            System.out.println("Quadrant I");
        } else if (angle > 90 && angle < 180) {
            System.out.println("Quadrant II");
        } else if (angle > 180 && angle < 270) {
            System.out.println("Quadrant III");
        } else {
            System.out.println("Quadrant IV");
        }

        /* Critical Thinking (Problem 2):
           1. I realized we need to "normalize" angles so they always
              stay between 0 and 360 degrees, otherwise it’s confusing.

           2. The signs of sine, cosine, and tangent change depending
              on which quadrant the angle is in.

           3. Special cases like 90 or 180 are tricky because the angle
              lands exactly on the axis and doesn’t fit a quadrant.
        */


        // ================================================================


        // PROBLEM NUMBER 3
        System.out.print("3. ");
        System.out.print("Enter side a (0 if unknown): ");
        double a = input.nextDouble();

        System.out.print("Enter side b (0 if unknown): ");
        double b = input.nextDouble();

        System.out.print("Enter hypotenuse c (0 if unknown): ");
        double c = input.nextDouble();

        if (c == 0) {
            c = Math.sqrt(a*a + b*b);
        } else if (a == 0) {
            a = Math.sqrt(c*c - b*b);
        } else if (b == 0) {
            b = Math.sqrt(c*c - a*a);
        }
        System.out.println("a = " + a + ", b = " + b + ", c = " + c);

        /* Critical Thinking (Problem 3):
           1. I used the Pythagorean theorem (a² + b² = c²) to fill in
              the missing side. It’s simple but very powerful.

           2. I learned that the hypotenuse must always be the largest side,
              so I have to be careful with the values.

           3. Depending on which side is missing, the formula changes a bit,
              but it always comes from rearranging a² + b² = c².
        */


        // ================================================================


        // PROBLEM NUMBER 4
        System.out.print("4. ");
        System.out.print("Enter angle in degrees: ");
        double deg = input.nextDouble();
        double rad = Math.toRadians(deg);

        double sin = Math.sin(rad);
        double cos = Math.cos(rad);
        double lhs = sin*sin + cos*cos;

        System.out.println("sin²θ + cos²θ = " + lhs);
        System.out.println("Should equal 1");

        double tan = Math.tan(rad);
        double rhs = sin / cos;

        System.out.println("tanθ = " + tan);
        System.out.println("sinθ/cosθ = " + rhs);

         /* Critical Thinking (Problem 4):
           1. When I tested sin²θ + cos²θ, the answer wasn’t exactly 1
              but something very close, because of floating-point error.

           2. I saw that tanθ = sinθ/cosθ works except when cosθ = 0,
              which makes tan undefined.

           3. I think this same idea can be used to test other identities
              later once I learn more.
        */


        // ================================================================


        // PROBLEM NUMBER 5
        System.out.print("5. ");
        System.out.print("Enter amplitude: ");
        double A = input.nextDouble();

        System.out.print("Enter frequency (Hz): ");
        double f = input.nextDouble();

        System.out.print("Enter phase (degrees): ");
        double phaseDeg = input.nextDouble();
        double phaseRad = Math.toRadians(phaseDeg);

        System.out.print("Enter time t (seconds): ");
        double t = input.nextDouble();

        double y = A * Math.sin(2 * Math.PI * f * t + phaseRad);
        System.out.println("Wave value at time t = " + y);

        /* Critical Thinking (Problem 5):
           1. I found out that the wave "peaks" at the amplitude value
              and goes down to the negative amplitude at the trough.

           2. The amplitude just shows how high or low the wave can go
              from the middle line (rest position).

           3. Frequency made me realize how fast the wave repeats itself
              in one second, so higher frequency = faster oscillation/movement.
        */



    }

}
