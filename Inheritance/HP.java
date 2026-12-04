public class HP extends Computer {
    private String model;

    public HP(String processor, String model) {
        super("HP", processor);
        this.model = model;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}