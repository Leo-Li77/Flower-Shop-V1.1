public class Flower {

    //flower attributes
    private String name;   //flower name
    private double price;  //price
    private int stock;     //inventory
    private String category; //kind


    public Flower() {
    }

    public Flower(String name,double price,int stock,String category) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    } // 将赋值换成setters


    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }

    public double getPrice(){
        return price;
    }


    public void setPrice(double price){
        this.price = price;
    }

    public int getStock(){
        return stock;
    }

    public void setStock(int stock){
        this.stock = stock;
    }

    public String getCategory(){
        return category;
    }

    public void setCategory(String category){
        this.category = category;
    }

    public String toString(){
        return"flower name："+name+" | price："+price+"yuan | inventory："+stock+"spray | kind："+category;
    }
}
