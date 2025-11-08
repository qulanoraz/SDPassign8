public class Main {
    public static void main(String[] args) {
        Product[] products = { new Book(10,"Great Gatsby"), new EBook(5,"Crime and Punishment"), new Notebook(15) };

        ProductVisitor taxVisitor = new TaxVisitor();

        double taxOverall = 0;
        for (Product product : products) {
            taxOverall += product.accept(taxVisitor);
        }

        System.out.println("Thanks for ordering! Taxes: $" + taxOverall);
    }
}
