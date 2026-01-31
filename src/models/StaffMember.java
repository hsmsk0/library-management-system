package models;

public class StaffMember extends Member {

    public StaffMember(String id, String name) {
        super(id, name);
    }

   
    public int getMaxLoans() {
        return 5;
    }
}
