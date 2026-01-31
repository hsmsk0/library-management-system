package services;

import models.Book;
import models.Member;
import models.Loan;

public class LibrarySystem {

    private Book[] books = new Book[10];
    private Member[] members = new Member[10];
    private Loan[] loans = new Loan[10];

    private int bookCount = 0;
    private int memberCount = 0;
    private int loanCount = 0;

    public void addBook(Book book) {
        books[bookCount++] = book;
    }

    public void addMember(Member member) {
        members[memberCount++] = member;
    }

    public void listBooks() {
        for (int i = 0; i < bookCount; i++) {
            books[i].printInfo();
        }
    }

    public void listMembers() {
        for (int i = 0; i < memberCount; i++) {
            members[i].printInfo();
        }
    }

    
    public void borrowBook(String memberId, String bookId) {

        Book book = null;
        Member member = null;

      
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getId().equals(bookId)) {
                book = books[i];
                break;
            }
        }

        
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getId().equals(memberId)) {
                member = members[i];
                break;
            }
        }

        if (book == null || member == null) {
            System.out.println("Book or Member not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is not available.");
            return;
        }

        int activeLoans = 0;
        for (int i = 0; i < loanCount; i++) {
            if (loans[i].isActive() && loans[i].getMember().equals(member)) {
                activeLoans++;
            }
        }

        if (activeLoans >= member.getMaxLoans()) {
            System.out.println("Loan limit reached.");
            return;
        }

        Loan loan = new Loan("L" + (loanCount + 1), book, member);
        loans[loanCount++] = loan;
        book.setAvailable(false);

        System.out.println("Book borrowed successfully!");
    }

public void listLoans() {
    if (loanCount == 0) {
        System.out.println("No loans yet.");
        return;
    }

    for (int i = 0; i < loanCount; i++) {
        loans[i].printInfo();
    }
}
public void returnBook(String loanId) {

    for (int i = 0; i < loanCount; i++) {
        if (loans[i].getId().equals(loanId) && loans[i].isActive()) {
            loans[i].closeLoan();
            System.out.println("Book returned successfully!");
            return;
        }
    }

    System.out.println("Active loan not found.");
}

}
