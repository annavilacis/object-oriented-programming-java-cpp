public class Algorithm {
    
    private double learningRate;
    private double stoppingCriterion;

    public Algorithm(double lr, double sc) {
        this.learningRate = lr;
        this.stoppingCriterion = sc;
    }

    public double getLearningRate() {
        return learningRate;
    }

    public double getStoppingCriterion() {
        return stoppingCriterion;
    }

    public Vector gradient(Dataset ds, Model m) {
        Vector gradient = new Vector((ds.getDim() + 1), 0.0); //inicialitzar gradient a zero
        
        int n = ds.getData().size();

        for (int i = 0; i < n; i++) {
            Record r = ds.getData().get(i);

            Vector x = r.getInput();
            double y = r.getOutput();

            Vector x_augmented = x.augment(); //augmentar el vector d'entrades
            double predict = m.predict(x_augmented); //predicció del model

            Vector error = x_augmented.scalarmultiply(predict - y);

            gradient = gradient.add(error);

        }

        return gradient.scalardivide(n);
    }

    public Model solve(Dataset ds) {

        int d = ds.getDim();
        Model model = new Model(d + 1); //crear model amb paràmetres a zero

        Vector grad = gradient(ds, model);

        while (grad.norm() >= stoppingCriterion) {
            model.update(grad, learningRate);
            grad = gradient(ds, model);     
        }

        return model;
    }
}
