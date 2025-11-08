public class EBook implements Product {
    private double price;
    private String title;

    public EBook(double price, String title) {
        this.price = price;
        this.title = title;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public double accept(ProductVisitor visitor) {
        return visitor.visit(this);
    }
}
