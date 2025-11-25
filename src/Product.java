public class Product {
    String name;
    String description;
    final String ID;
    double cost;

    public Product(String name, String description, String ID, double cost) {
        this.name = String.format("%-35s", name);
        this.description = String.format("%-75s", description);
        this.ID = String.format("%-6s", ID);
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getID() {
        return ID;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getTrimmedData(String data){
        String[] untrimmedData = data.split(",");
        for(int i = 0; i < untrimmedData.length; i++){
            untrimmedData[i] = untrimmedData[i].trim();
        }
        return untrimmedData[0] + ", " + untrimmedData[1] + ", " + untrimmedData[2] + ", " + untrimmedData[3];
    }

    public String toCSV(){
        return ID + ", " + name + ", " + description + ", " + cost;
    }
}
