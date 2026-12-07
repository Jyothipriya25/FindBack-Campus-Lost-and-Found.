
public class FoundItem {

    private String itemId;
    private String itemName;
    private String category;
    private String color;
    private String location;
    private String date;
    private String contact;

    public FoundItem(String itemId, String itemName,
                     String category, String color,
                     String location, String date,
                     String contact) {

        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.color = color;
        this.location = location;
        this.date = date;
        this.contact = contact;
    }

    public String getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }

    public String getColor() {
        return color;
    }

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

    public String getContact() {
        return contact;
    }

    public void displayItem() {

        System.out.println("Item ID: " + itemId);
        System.out.println("Item Name: " + itemName);
        System.out.println("Category: " + category);
        System.out.println("Colour: " + color);
        System.out.println("Location Found: " + location);
        System.out.println("Date Found: " + date);
        System.out.println("Contact: " + contact);
    }
}
