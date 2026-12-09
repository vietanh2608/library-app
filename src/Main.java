void main() {
String filePath = "C:\\Users\\phamv\\IdeaProjects\\library-app\\Library";
Library library = new Library();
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
                    library.addBook(book1);
                    try(FileWriter writer = new FileWriter(filePath)) {
                        writer.write(library.getBooks().toString());

                    }catch(IOException e) {
                        System.out.println("fail to write file");
                    }
                    break;
                case 2:
                    library.addBook(book2);
                    try(FileWriter writer = new FileWriter(filePath)) {
                        writer.write(library.getBooks().toString());

                    }catch(IOException e) {
                        System.out.println("fail to write file");
                    }
                    break;
                case 3:
                    library.addBook(book3);
                    try(FileWriter writer = new FileWriter(filePath)) {
                        writer.write(library.getBooks().toString());

                    }catch(IOException e) {
                        System.out.println("fail to write file");
                    }
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
            break;

        case 2:
            System.out.print("Searching: ");
            title = sc.nextLine().toUpperCase().trim();
          Book found = library.findBook(title);
          if(found == null) {
              System.out.println("Invalid book");
          }else{
              System.out.println(found);
          }


            break;

        case 3:
            for(Book book : library.getBooks()) {
                System.out.println(book);
            }
            if(library.isEmpty()){
                System.out.println("no books in library");
            }

            try(BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
              String line;
              while ((line = reader.readLine()) != null) {
                  System.out.println(line);
              }
            }catch(IOException e) {
                System.out.println("fail to read file");
            }

            break;

        case 4:
            System.out.print("Choose the book to be removed: ");
            removedBook = sc.nextLine().toUpperCase().trim();
            Book removed = library.removeBook(removedBook);
            try(FileWriter writer = new FileWriter(filePath)) {
                writer.write(library.getBooks().toString());
            }catch (IOException e) {
                System.out.println("fail to write file");
            }
            if(removed == null){
                System.out.println("No book found");
            }else{
                System.out.println(removed + " has been removed");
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
