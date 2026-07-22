/** A simple single-inheritance example: Author extends Book. */
public class BookAuthorDemo {
    public static void main(String[] args) {
        Author author = new Author("Clean Code", 2008, "Robert C. Martin", "Software engineer and author.");
        author.displayInfo();
    }

    static class Book {
        protected final String title;
        protected final int publicationYear;
        Book(String title, int publicationYear) { this.title = title; this.publicationYear = publicationYear; }
    }

    static class Author extends Book {
        private final String name;
        private final String bio;
        Author(String title, int publicationYear, String name, String bio) {
            super(title, publicationYear);
            this.name = name;
            this.bio = bio;
        }
        void displayInfo() {
            System.out.println("Title: " + title + " (" + publicationYear + ")");
            System.out.println("Author: " + name + "\nBio: " + bio);
        }
    }
}
