package mentorship.roadmap.Java_Core.step6_Collections.topic2_Set.task2_TreeSet.subtask4_Books;

public record Book(String title, int year) implements Comparable<Book> {
    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", year=" + year +
                '}';
    }

    @Override
    public String title() {
        return title;
    }

    @Override
    public int year() {
        return year;
    }

    @Override
    public int compareTo(Book o) {
        return Integer.compare(year, o.year);
    }
}
