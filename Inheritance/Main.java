public class Main {
    public static void main(String[] args) {
        HP laptop = new HP("Intel Core i7", "Pavilion 15");

        System.out.println("Brand: " + laptop.getBrand());
        System.out.println("Processor: " + laptop.getProcessor());
        System.out.println("Model: " + laptop.getModel());
    }
}