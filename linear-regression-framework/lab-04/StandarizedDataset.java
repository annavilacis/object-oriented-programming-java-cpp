public class StandarizedDataset extends Dataset {
    
    private Vector mi;  //mitjana entrades
    private Vector si;  //desviació estàndard entrades
    private double mo;  //mitjana sortides
    private double so;  //desviació estàndard sortides

    //constructor
    public StandarizedDataset(Dataset d, Vector mi, Vector si, double mo, double so) {
        
        super(d.getDim());  //crida al constructor de Dataset

        this.mi = mi;
        this.si = si;
        this.mo = mo;
        this.so = so;
    }

    //mètode transform
    @Override
    public Record transform(Record r) {
    
        //transformació de les entrades
        Vector x = r.getInput();
        Vector xb = x.subtract(mi);
        Vector xbi = xb.divide(si);

        //transformació de la sortida
        double y = r.getOutput();
        double ybi = (y - mo) / so; 

        return new Record(xbi, ybi);
    }

    //mètode output
    @Override
    public double output(double d) {
        return d * so + mo;     //fòrmula inversa (al seminari 4)
    }
}
