public class WarehouseMovement {

    private String movement_type;
    Pharmacy pharmacy;
    private int quantity;
    private String date;

    public WarehouseMovement(String movement_type,Pharmacy pharmacy,int quantity,String date){
        this.movement_type=movement_type;
        this.pharmacy=pharmacy;
        this.quantity=quantity;
        this.date=date;
    }

    public String getMovement_type() {
        return movement_type;
    }

    public void setMovement_type(String movement_type) {
        this.movement_type = movement_type;
    }

    public Pharmacy getPharmacy() {
        return pharmacy;
    }

    public void setPharmacy(Pharmacy pharmacy) {
        this.pharmacy = pharmacy;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String toString() {
        return "Κίνηση: " + movement_type +
                ", Φάρμακο: " + pharmacy.getName() +
                ", Ποσότητα: " + quantity +
                ", Ημερομηνία: " + date;
    }

}
