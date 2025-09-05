package mhung.chuong6_2;
public class Survey {
    private String firstName;
    private String lastName;
    private String email;
    private String contact;
    private String heardFrom; // đổi thành From viết hoa chữ F giữa
    private String update;

    // getters & setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public String getHeardFrom() { return heardFrom; }
    public void setHeardFrom(String heardFrom) { this.heardFrom = heardFrom; }

    public String getUpdate() { return update; }
    public void setUpdate(String update) { this.update = update; }
}
