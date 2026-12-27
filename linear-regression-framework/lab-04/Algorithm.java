public abstract class Algorithm {
    
    protected double learningRate;

    public Algorithm(double lr) {
        this.learningRate = lr;
    }

    public double getLearningRate() {
        return learningRate;
    }

    public abstract Model solve(Dataset ds);

}
