import java.util.Scanner;
    public class Shape {  public static void showMenu() {
        System.out.println("\n--- shapes ---");
        System.out.println("1. rectangle");
        System.out.println("2. triangle");
        System.out.println("3. circle");
        System.out.println("4. exit");
        System.out.print("choose a shape: ");
        }
        public static int getPositiveInt(Scanner input) { int value;
            do { value = input.nextInt(); if (value <= 0) { System.out.print("Enter positive number: ");
            }
            } while (value <= 0);
            return value;
        }
        public static double rectangleArea(double length, double width) { return length * width;}
        public static double rectanglePerimeter(double length, double width) { return 2 * (length + width);}
        public static double triangleArea(double base, double height) { return 0.5 * base * height;}
        public static double trianglePerimeter(double a, double b, double c) { return a + b + c;}
        public static double circleArea(double radius) {return Math.PI * radius * radius;}
        public static double circleCircumference(double radius) {return 2 * Math.PI * radius; }
        public static void main(String[] args) {Scanner input = new Scanner(System.in); int choice;
        do { showMenu(); choice = getPositiveInt(input); switch (choice) {
                    case 1:
                        System.out.print("area or perimeter ? ");
                        char r = input.next().toUpperCase().charAt(0);
                        System.out.print("length: ");
                        double l = getPositiveInt(input);
                        System.out.print("width: ");
                        double w = getPositiveInt(input); if (r == 'A')
                            System.out.println("area = " + rectangleArea(l, w));
                        else
                            System.out.println("perimeter = " + rectanglePerimeter(l, w));
                        break;
                    case 2:
                        System.out.print("area  or perimeter ? ");
                        char t = input.next().toUpperCase().charAt(0); if (t == 'A') {
                            System.out.print("length: ");
                            double b = getPositiveInt(input);
                            System.out.print("width : ");
                            double h = getPositiveInt(input);
                            System.out.println("area = " + triangleArea(b, h));
                        } else {
                            System.out.print("side a:");
                            double a = getPositiveInt(input);
                            System.out.print("side b:");
                            double bb = getPositiveInt(input);
                            System.out.print("side c:");
                            double c = getPositiveInt(input);
                            System.out.println("perimeter = " + trianglePerimeter(a, bb, c));
                        }
                        break;
                        case 3:
                        System.out.print("area  or circumference? ");
                        char cc = input.next().toUpperCase().charAt(0);
                        System.out.print("radius: "); double rds = getPositiveInt(input); if (cc == 'A')
                            System.out.println("area = " + circleArea(rds));
                        else
                            System.out.println("circumference = " + circleCircumference(rds)); break;
                    case 4:
                        System.out.println("bye!");break; }
            } while (choice != 4); input.close();
        }
    }