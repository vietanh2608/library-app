void main() {
ArrayList<Book> books = new  ArrayList<Book>();
Book book1 = new Book("HARRY POTTER", "JK Rowling", Genre.FANTASY);
Book book2 = new Book("DRAGONBALL", "Akira Toriyama", Genre.FANTASY);
Book book3 = new Book("DORAEMON", "Fujiko F Fujio ", Genre.COMIC);






Scanner sc = new Scanner(System.in);
    System.out.println("Welcome to Book Management System");
    System.out.print("Press 1 to coninue or press 0 to exit: ");
    int choice = sc.nextInt();
    if(choice == 0) {
        System.out.println("Thank you for using Book Management System");
        System.exit(0);
    }else if(choice != 1) {
        System.out.println("No such option!");
        System.exit(0);
    }
    String title;
    String removedBook;

while (choice != 0) {
    System.out.println("=====MENU OF THE LIBRARY=====");
    System.out.println("1. Add your book in your library.");
    System.out.println("2. Searching...");
    System.out.println("3. Show the current book you have chosen.");
    System.out.println("4. Remove a book from personal library.");
    System.out.println("0. Exit");
    System.out.print("Enter your choice: ");
    choice = sc.nextInt();
    sc.nextLine();

    switch (choice) {
        case 1:
            System.out.println("""
                    1.Harry Potter
                    2.Dragon Ball
                    3.Doraemon""");
            System.out.print("Choose the book you would like to add: ");
            int selection = sc.nextInt();
            sc.nextLine();
            switch (selection) {
                case 1:
                    books.add(book1);
                    break;
                case 2:
                    books.add(book2);
                    break;
                case 3:
                books.add(book3);
                break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
            break;

        case 2:
            System.out.print("Searching: ");
            title = sc.nextLine().toUpperCase();

           try {
               if (title.equals("HARRY POTTER")) {

                   System.out.println(book1);
               } else if (title.equals("DRAGONBALL")) {

                   System.out.println(book2);
               } else if (title.equals("DORAEMON")) {
                       System.out.println(book3);
               }
           }catch(NoSuchElementException e) {
               System.out.println("No book found");
           }

            break;

        case 3:
            for(Book book : books) {
                System.out.println(book);
            }
            break;

        case 4:
            System.out.print("Choose the book to be removed: ");
            removedBook = sc.nextLine().toUpperCase().trim();
            try {
                if (removedBook.equals("HARRY POTTER")) {
                    books.remove(book1);
                }else if (removedBook.equals("DRAGONBALL")) {
                    books.remove(book2);
                }else if (removedBook.equals("DORAEMON")) {
                    books.remove(book3);
                }

            }catch (NoSuchElementException e) {
                System.out.println("No book found");
            }
            break;

        case 0:
            System.out.println("Thank you for using Book Management System");
            System.exit(0);
            break;
        default:
            System.out.println("Invalid choice");
            break;
    }



}




}
