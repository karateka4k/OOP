public class Sum {
    public static void main(String[] args){
        double sum = 0;

        for (String arg: args) {
            if (!isInteger(arg)) {
                System.out.println("Ошибка: '" + arg + "' не является корректным целым числом");
                return;
            }
            sum += Double.parseDouble(arg);
        }

        System.out.println("Сумма = " + sum);
    }

    public static boolean isInteger(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }

        int start = 0;

        if (str.charAt(0) == '+' || str.charAt(0) == '-') {
            if (str.length() == 1) {
                return false;
            }
            start = 1;
        }

        for (int i = start; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}

