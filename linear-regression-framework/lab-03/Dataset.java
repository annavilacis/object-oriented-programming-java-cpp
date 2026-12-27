import java.util.ArrayList;

public class Dataset {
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

    //mètode per calcular la mitjana de les entrades
    public Vector meanInput() {

        if (getData().isEmpty()) {
            return null;    //si no hi ha dades retorna null
        }
        
        Vector suma = new Vector(getDim(), 0);  //vector de zeros per la suma

        //bucle for per sumar les entrades de tots els records
        for (int i = 0; i < getData().size(); i++) {
            Record r = getData().get(i);  
            suma = suma.add(r.getInput());  
        }

        return suma.scalardivide(getData().size()); //retorna la mitjana
    }

    //mètode per calcular la desviació estàndard de les entrades
    public Vector stdInput() {

        if (getData().isEmpty()) {
            return null;    //si no hi ha dades retorna null
        }

        Vector mean = meanInput();  //mitjana de les entrades
        Vector suma = new Vector(getDim(), 0);  //vector de zeros per la suma

        //for per calcular la fórmula de la desviació estàndard
        for (int i = 0; i < data.size(); i++) {
            Record r = getData().get(i);
            Vector sub = r.getInput().subtract(mean);
            Vector sq = sub.multiply(sub);
            suma = suma.add(sq);      
        };

        Vector std = suma.scalardivide(getData().size());
        return std.sqrt();  //retorna la desviació estàndard
    }

    //mètode per calcular la mitjana de les sortides
    public double meanOutput() {

        if (getData().isEmpty()) {
            return 0;   //si no hi ha dades retorna 0
        };

        double suma = 0;    //variable 0 per la suma

        for (int i = 0; i < getData().size(); i++) {
            suma += getData().get(i).getOutput();   //suma de les sortides 
        }

        return suma / getData().size(); 
    }

    //mètode per calcular la desviació estàndard de les sortides
    public double stdOutput() {

        if (getData().isEmpty()) {
            return 0;   //si no hi ha dades retorna 0
        }

        double mu = meanOutput();   //mitjana de les sortides
        double suma = 0;    //variable 0 per la suma

        for (int i = 0; i < getData().size(); i++) {
            double d = getData().get(i).getOutput() - mu;   //diferència entre la sortida i la mitjana 
            suma += d * d; 
        }

        return Math.sqrt(suma / getData().size());
    }

    //mètode per crear un dataset estandaritzat
    public StandarizedDataset standardize() {
       
        Vector mi = meanInput();    //mitjana entrades      
        Vector si = stdInput();     //desviació estàndard entrades
        double mo = meanOutput();   //mitjana sortides
        double so = stdOutput();    //desviació estàndard sortides

        //creem el StandarizedDataset buit
        StandarizedDataset standardized_d = new StandarizedDataset(this, mi, si, mo, so);

        //afegim els records estandaritzats al nou dataset
        for (int i = 0; i < getData().size(); i++) {
            Record r = getData().get(i); 
            Record transform = standardized_d.transform(r);
            standardized_d.addRecord(transform); 
        }

        return standardized_d; 
    }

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
