public class Pharmacy {

    private String name;
    private int id;
    private double price;
    private int stock;
    PharmacyCategory category;

    public Pharmacy(String name,int id,double price,int stock,PharmacyCategory category){

        this.name=name;
        this.id=id;
        this.price=price;
        this.stock=stock;
        this.category=category;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public PharmacyCategory getCategory() {
        return category;
    }

    public void setCategory(PharmacyCategory category) {
        this.category = category;
    }

    public String toString(){
        return " Φάρμακο: " + name +
                " | Κωδικός: " + id +
                " | Τιμή: " + price +
                " | Απόθεμα: " + stock +
                " | Κατηγορία: " + category.getCategory();
    }
}
