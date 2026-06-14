package javaProject;

public class Record {

    private int id;
    private String name;
    private String contactNumber;
    private String category;
    private String status;

    public Record(int id, String name,
                  String contactNumber,
                  String category,
                  String status) {

        this.id = id;
        this.name = name;
        this.contactNumber = contactNumber;
        this.category = category;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getCategory() {
        return category;
    }

    public String getStatus() {
        return status;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {

        return "\nID : " + id +
               "\nName : " + name +
               "\nContact : " + contactNumber +
               "\nCategory : " + category +
               "\nStatus : " + status;
    }
}
