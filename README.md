Assignment 8: Visitor Pattern Example

This project is Assignment 8. It demonstrates how the Visitor design pattern works in Java.


Project Purpose

The goal is to show how you can separate operations from object structure. In this example, product classes do not contain logic for taxes or other operations. Instead, a visitor decides how to process each type of product.


How the Code Works

There are several product classes: Book, EBook, and Notebook.


Each product has its own price (and title for books).


The ProductVisitor interface defines operations for all product types.


The TaxVisitor class implements the visitor and calculates tax for each product.


You use the accept() method: for each product, you pass in the visitor. The right visit() method handles the action.
