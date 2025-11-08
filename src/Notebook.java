public class Notebook implements Product {
    private double price;


    public Notebook(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public double accept(ProductVisitor visitor) {
        return visitor.visit(this);
    }
}
