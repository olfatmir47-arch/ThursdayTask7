public class Goods {

    private int id;
    private String name;
    private int priceDate;
    private int price;
    private boolean isBudget;
    private int quantity;
    private String unit;
    private boolean isWeighted;
    private boolean isBio;
    private boolean isAvailable;


    public Goods(int id, String name, int priceDate, int price, boolean isBudget, int quantity,
                 String unit, boolean isWeighted, boolean isBio, boolean isAvailable){
        this.id = id;
        this.name = name;
        this.priceDate = priceDate;
        this.price = price;
        this.isBudget = isBudget;
        this.quantity = quantity;
        this.unit = unit;
        this.isWeighted = isWeighted;
        this.isBio = isBio;
        this.isAvailable = isAvailable;

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPriceDate() {
        return priceDate;
    }

    public int getPrice() {
        return price;
    }

    public boolean isBudget() {
        return isBudget;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isWeighted() {
        return isWeighted;
    }

    public boolean isBio() {
        return isBio;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public int getTotalPrice(){
        int totalPrice;
        totalPrice = price*quantity;
        return totalPrice;
    }
}
