import java.util.ArrayList;

public abstract class Dataset {

    protected int dim;
    protected ArrayList<Record> data;

    //constructor
    public Dataset(int d) {
        this.dim = d; 
        this.data = new ArrayList<Record>(); 
    }  

    //getters
    public int getDim() {
        return dim;
    }

    public ArrayList<Record> getData() {   
        return data;
    }

    //mètode per afegir un record al dataset
    public void addRecord(Record r) {
        data.add(r);  
    }

    //mètode abstracte transform
    public abstract Record transform(Record r);

    //mètode abstracte output
    public abstract double output(double d);

    //mètode toString per imprimir el dataset
    public String toString() {
        String d = "Dataset (\n";

        for (int i = 0; i < getData().size(); i++) {
            Record r = getData().get(i); 
            d += r.getInput().toString() + ", " + r.getOutput();  
            if (i < getData().size() - 1) {
                d += ",\n";  
            }
        }

        d += "\n}";  
        return d; 
    }


}
