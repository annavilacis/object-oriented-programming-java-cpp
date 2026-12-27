public class Main {
    public static void main(String[] args) {
        //model
        Model mod1 = new Model(3);
        System.out.println("Paràmetres inicials: " + mod1.getParams());

        Vector x_aug = new Vector(new double[]{1.0, 2.0, 3.0});
        System.out.println("Predicció inicial: " + mod1.predict(x_aug));

        Vector gradient = new Vector(new double[]{0.1, 0.2, 0.3});
        mod1.update(gradient, 0.1);

        System.out.println("Paràmetres després de l'update: " + mod1.getParams());
        System.out.println("Paràmetres després de l'update: " + mod1.predict(x_aug));
        System.out.println();

        //algorithm
        Dataset ds = new Dataset(2);
        ds.addRecord(new Record(new Vector(new double[]{1, 1}), 2));
        ds.addRecord(new Record(new Vector(new double[]{2, 1}), 3));
        ds.addRecord(new Record(new Vector(new double[]{1, 3}), 4));

        StandarizedDataset sds = ds.standardize();

        Algorithm alg1 = new Algorithm(0.1, 0.001);
        
        Model solved = alg1.solve(sds);
        System.out.println("Model après (paràmetres): " + solved.getParams());
        System.out.println();

        //supervisedlearner
        SupervisedLearner learner = new SupervisedLearner(alg1, sds);
        learner.solve();

        System.out.println("Model del learner:");
        System.out.println(learner.getModel().getParams());

        Vector test = new Vector(new double[]{2, 2});
        double pred = learner.predict(test);

        System.out.println("Predicció del learner per [2,2]: " + pred);

    }
}
