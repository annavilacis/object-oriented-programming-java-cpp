public class SupervisedLearner {
    
    private Algorithm algorithm;
    private Dataset dataset;    
    private Model model;

    public SupervisedLearner(Algorithm algorithm, Dataset dataset) {
        this.algorithm = algorithm;
        this.dataset = dataset;
    }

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
        Vector v_augmented = v.augment(); //augmentar el vector d'entrades
        return model.predict(v_augmented); //retornar la predicció del model
    }

    public String toString() {
        return model.getParams().toString();
    }

}
