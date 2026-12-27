public class Model {
    
    private Vector params;

    public Model(int dim) {
        this.params = new Vector(dim, 0.0);  //inicialitzar els paràmetres a zero
    }

    public Vector getParams() {
        return params;
    }

    public double predict(Vector v_augmentat) {
        return params.dot(v_augmentat);  //producte escalar entre paràmetres i vector augmentat
    }

    public void update(Vector v_gradient, double rate) {
        Vector d = v_gradient.scalarmultiply(rate);
        params = params.subtract(d);  //actualitzar els paràmetres
    }

}
