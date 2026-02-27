import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArithmeticOperation sumOperation = Integer::sum;
        ArithmeticOperation subtractOperation = (first, second) -> first - second;
        ArithmeticOperation multiplyOperation = (first, second) -> first * second;
        ArithmeticOperation divideOperation = (first, second) -> {
            double result;
            if (second != 0) {
                result = first / second;
            } else {
                throw new ArithmeticException("Арифметична помилка: Ділення на нуль!");
            }
            return result;
        };

        Scanner scanner = new Scanner(System.in);
        System.out.println();
        String operation;
        while (true) {
            double resultOfOperation;
            System.out.print("Введіть операцію: + , -, *, / " + System.lineSeparator() +
                             "або 'X', щоб вийти з програми: ");
            operation = scanner.nextLine();

            System.out.println();

            if (operation.equals("+") || operation.equals("-") || operation.equals("*") || operation.equals("/")) {
                System.out.print("Вкажіть значення першого операнда: ");
                int first = scanner.nextInt();
                System.out.print("Вкажіть значення другого операнда: ");
                int second = scanner.nextInt();

                try {
                    switch (operation) {
                        case "+":
                            resultOfOperation = sumOperation.action(first, second);
                            break;
                        case "-":
                            resultOfOperation = subtractOperation.action(first, second);
                            break;
                        case "*":
                            resultOfOperation = multiplyOperation.action(first, second);
                            break;
                        case "/":
                            try {
                                resultOfOperation = divideOperation.action(first, second);
                                break;
                            } catch (ArithmeticException e) {
                                throw new ArithmeticException(e.getMessage());
                            }
                        default:
                            resultOfOperation =  sumOperation.action(first, second);
                            break;
                    }
                    System.out.println();
                    System.out.println(first + "  " +  operation + " " + second + " = " + resultOfOperation);
                    System.out.println();
                } catch (Exception e) {
                    System.out.println();
                    System.out.println(e.getMessage());
                    System.out.println();
                }
                scanner.nextLine();
            } else if (operation.equalsIgnoreCase("X")) {
                break;
            } else {
                System.out.println("Зазначеної вами операції не існує");
                System.out.println();
            }
        }


    }
}
