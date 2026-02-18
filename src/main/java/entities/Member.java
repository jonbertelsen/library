package entities;

public class Member {
    private int id;
    private String name;
    private String address;
    private int postalCode;

    public Member(int id, String name, String address, int postalCode) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.postalCode = postalCode;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getPostalCode() {
        return postalCode;
    }

    @Override
    public String toString() {
        return  "id=" + id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", postalCode=" + postalCode;
    }
}
