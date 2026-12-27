public class TestLearner {
    public static void main(String[] args) {

        //creació d'un model
        Model mod1 = new Model(3);
        System.out.println("Paràmetres inicials: " + mod1.getParams());

        Vector x_aug = new Vector(new double[]{1.0, 2.0, 3.0});
        System.out.println("Predicció inicial: " + mod1.predict(x_aug));

        Vector gradient = new Vector(new double[]{0.1, 0.2, 0.3});
        mod1.update(gradient, 0.1);

        System.out.println("Paràmetres després de l'update: " + mod1.getParams());
        System.out.println("Predicció després de l'update: " + mod1.predict(x_aug));
        System.out.println();

        //creació d'un raw dataset (el mateix que als altres laboratoris)
        RawDataset ds = new RawDataset(2);
        ds.addRecord(new Record(new Vector(new double[]{1, 1}), 2));
        ds.addRecord(new Record(new Vector(new double[]{2, 1}), 3));
        ds.addRecord(new Record(new Vector(new double[]{1, 3}), 4));

        //dataset estandarditzat a partir del raw dataset
        StandarizedDataset sds = ds.standardize();


        //gradient descent
        System.out.println("Mètode de Gradient Descent (GD):");

        Algorithm alg_gd = new GradientDescent(0.1, 0.001);   // lr, stoppingCriterion

        //prova mètode solve
        Model model_gd = alg_gd.solve(sds);
        System.out.println("Model après (paràmetres) amb GD:");
        System.out.println(model_gd.getParams());
        System.out.println();

        //prova mètode solve de SupervisedLearner
        SupervisedLearner learner_gd = new SupervisedLearner(alg_gd, sds);
        learner_gd.solve();

        System.out.println("Model del learner (GD + standardized):");
        System.out.println(learner_gd.getModel().getParams());

        //prova predict del SupervisedLearner
        Vector test = new Vector(new double[]{2, 2});
        double pred_gd = learner_gd.predict(test);
        System.out.println("Predicció del learner GD per [2,2]: " + pred_gd);
        System.out.println();

        //stochastic gradient descent
        System.out.println("STOCHASTIC GRADIENT DESCENT (SGD)");

        Algorithm alg_sgd = new StochasticGradientDescent(0.05, 2, 1000);

        //prova mètode solve
        Model model_sgd = alg_sgd.solve(sds);
        System.out.println("Model après (paràmetres) amb SGD:");
        System.out.println(model_sgd.getParams());
        System.out.println();

        //prova mètode solve de SupervisedLearner
        SupervisedLearner learner_sgd = new SupervisedLearner(alg_sgd, sds);
        learner_sgd.solve();
        System.out.println("Model del learner (SGD + standardized):");
        System.out.println(learner_sgd.getModel().getParams());

        //prova predict del SupervisedLearner
        double pred_sgd = learner_sgd.predict(test);
        System.out.println("Predicció del learner (SGD) per [2,2]: " + pred_sgd);
    }
}
