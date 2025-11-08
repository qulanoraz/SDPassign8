public interface ProductVisitor {
    double visit(Book book);
    double visit(Notebook notebook);
    double visit(EBook eBook);
}
