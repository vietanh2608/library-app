void main() {
ArrayList<Book> books = new  ArrayList<Book>();
Book book1 = new Book("Harry Potter", "JK Rowling", Genre.FANTASY);
Book book2 = new Book("Dragon Ball", "Akira Toriyama", Genre.FANTASY);
Book book3 = new Book("Doraemon", "Fujiko F Fujio ", Genre.COMIC);

books.add(book1);
books.add(book2);
books.add(book3);

for(Book book : books) {
    System.out.println(book);
}




}
