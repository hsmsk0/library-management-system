package models;

public class Loan {

    private String id;
    private Book book;
    private Member member;
    private boolean active;

    public Loan(String id, Book book, Member member) {
        this.id = id;
        this.book = book;
        this.member = member;
        this.active = true;
    }

    public String getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public boolean isActive() {
        return active;
    }

    public void closeLoan() {
        this.active = false;
        book.setAvailable(true);
    }

    public void printInfo() {
        String status = active ? "ACTIVE" : "RETURNED";

        System.out.println(
            "Loan " + id +
            " | Book: " + book.getTitle() +
            " | Member: " + member.getName() +
            " | Status: " + status
        );
    }
}
