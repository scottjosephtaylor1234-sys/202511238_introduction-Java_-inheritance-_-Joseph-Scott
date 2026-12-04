public class Computer {
    private String brand;
    private String processor;

    public Computer(String brand, String processor) {
        this.brand = brand;
        this.processor = processor;
    }

    public String getBrand() {
        return this.brand;
    }

    public String getProcessor() {
        return this.processor;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }
}