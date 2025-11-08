public class TaxVisitor implements ProductVisitor {
    @Override
    public double visit(Book book) {
        // 10% tax
        return book.getPrice() * 0.1;
    }

    @Override
    public double visit(EBook eBook) {
        // 5% tax
        return eBook.getPrice() * 0.05;
    }

    @Override
    public double visit(Notebook notebook) {
        // 12% tax
        return notebook.getPrice() * 0.12;
    }
}
