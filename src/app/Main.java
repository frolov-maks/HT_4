package app;

public class Main {

    public static final String BLUE = "\u001B[34m";
    public static final String RESET = "\u001B[0m";

    public static void main(String[] args) {
        Customer customer = getCustomer(getData());
        String output = "%sCustomer: %s%s, phone %s%s%s"
                .formatted(
                        BLUE,
                        RESET,
                        customer.getName(),
                        BLUE,
                        customer.getPhone(),
                        RESET
                );
        getOutput(output);
    }

    public static String[] getData() {
        return new String[]{"Tom", "555 123-8596"};
    }

    public static Customer getCustomer(String[] data) {
        return new Customer(data[0], data[1]);
    }

    public static void getOutput(String output) {
        System.out.println(output);
    }
}