

Scanner scn = new Scanner(System.in);
void main() {
    while (true) {
        printMenu();
        int input = scn.nextInt();
        if (input == 0)
            break;

        System.out.println("Enter first num");
        int num1 = scn.nextInt();
        System.out.println("Enter second num");
        int num2 = scn.nextInt();

        System.out.println(calculate(input, num1,num2));
    }
}

public double calculate(int type, double num1, double num2) {
    return switch (type) {
        case 1 -> multiply(num1, num2);
        case 2 -> divide(num1, num2);
        case 3 -> sum(num1, num2);
        case 4 -> subtract(num1, num2);
        default -> throw new IllegalArgumentException();
    };
}
public void printMenu()
{
    System.out.println("1. Vurma");
    System.out.println("2. Bolme");
    System.out.println("3. Toplama");
    System.out.println("4. Cixma");
    System.out.println("0. Exit");
}
public double sum(double num1, double num2){
    return num1 + num2;
}
public double multiply(double num1, double num2){
    if (num2 < 0)
        return 0;
    return num1 * num2;
}
public double divide(double num1, double num2){
    if (num2 == 0)
        return 0;
    return num1 / num2;
}
public double subtract(double num1, double num2){
    if (num2 > num1)
        return 0;
    return num1 - num2;
}


