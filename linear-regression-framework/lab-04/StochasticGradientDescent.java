import java.util.Random;

public class StochasticGradientDescent extends Algorithm {
    
    private int batchSize;
    private int iterations;
    private Random random;

    //constructor
    public StochasticGradientDescent(double lr, int bs, int it) {
        super(lr);      //crida al constructor d'Algorithm
        this.batchSize = bs;
        this.iterations = it;
        this.random = new Random();
    }

    //getters
    public int getBatchSize() {
        return batchSize;
    }

    public int getIterations() {
        return iterations;
    }

    //mètode stochasticGradient, per calcular el gradient estocàstic
    public Vector stochasticGradient(Dataset ds, Model m) {

        int bound = ds.getData().size();            //index màxim
        int copies = Math.min(batchSize, bound);    //nombre de mostres a agafar

        Vector gradient = new Vector((ds.getDim() + 1), 0.0); //inicialitzar gradient a zero

        Random random = new Random();
        int[] r = random.ints(0, bound).distinct().limit(copies).toArray();     //array d'índexs aleatoris

        //bucle for per a calcular el gradient estocàstic del mini batch
        for (int i = 0; i < r.length; i++) {
            Record rec = ds.getData().get(r[i]);

            Vector x = rec.getInput();
            double y = rec.getOutput();

            Vector x_augmented = x.augment();
            double predict = m.predict(x_augmented);

            Vector error = x_augmented.scalarmultiply(predict - y);

            gradient = gradient.add(error);
        }

        return gradient.scalardivide(copies);
    }

    //mètode abstracte solve
    @Override
    public Model solve(Dataset ds) {
        
        int d = ds.getDim();
        Model model = new Model(d + 1);

        //bucle per actualitzar el model
        for (int i = 0; i < iterations; i++) {
            Vector grad = stochasticGradient(ds, model);    //calcular gradient estocàstic
            model.update(grad, learningRate); 
        }

        return model;
    }
}
