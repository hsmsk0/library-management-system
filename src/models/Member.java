package models;

public abstract class Member {

    private String id;
    private String name;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
    	return id; }
    public String getName() { return name; }

   
    public abstract int getMaxLoans();

    public void printInfo() {
        System.out.println(id + " | " + name + " | max loans: " + getMaxLoans());
    }
}
