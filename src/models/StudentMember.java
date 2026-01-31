package models;

public class StudentMember extends Member {

    public StudentMember(String id, String name) {
        super(id, name);
    }

    
    public int getMaxLoans() {
        return 2;
    }
}
