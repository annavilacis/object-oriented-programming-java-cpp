public class SupervisedLearner {
    
    private Algorithm algorithm;
    private Dataset dataset;    
    private Model model;

    //constructor
    public SupervisedLearner(Algorithm algorithm, Dataset dataset) {
        this.algorithm = algorithm;
        this.dataset = dataset;
    }

    //getters
    public Dataset getDataset() {
        return dataset;
    }

    public Algorithm getAlgorithm() {
        return algorithm;
    }

    public Model getModel() {
        return model;
    }   

    public void solve() {
        this.model = algorithm.solve(dataset);
    }

    public double predict(Vector v) {
        Record dummy = new Record(v, 0.0);

        Record transformat = dataset.transform(dummy);              //transformar el record d'entrada
        Vector v_augmentat = transformat.getInput().augment();      //augmentar el vector d'entrades

        double pred = model.predict(v_augmentat);                  //predicció del model

        return dataset.output(pred);
    }

    public String toString() {
        return model.getParams().toString();
    }

}
