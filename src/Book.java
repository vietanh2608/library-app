public class Book {
   private final String title;
   private final String author;
   private final Genre genre;

     Book(String title, String author,  Genre genre) {
         this.title = title;
         this.author = author;
         this.genre = genre;
     }

   public String getTitle() {
         return title;
   }

    public String getAuthor() {
        return author;
    }

    public Genre getGenre() {
        return genre;
    }


    public String toString() {
      return this.title + " by " + this.author + " Type: " + this.genre;
    }

}
