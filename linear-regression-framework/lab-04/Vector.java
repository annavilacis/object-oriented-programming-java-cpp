public class Vector{
    private double[] elements;

    public Vector(double[] e) {
        this.elements = e;
    }

    public Vector(int dim, double val){
        this.elements = new double[dim];
        for(int i=0; i<dim; i++){
            this.elements[i] = val;
        }

    }

    public int getDim(){
        return elements.length;
    }

    public Vector add(Vector v){
        if(getDim() != v.getDim()){
            System.out.println("Els vectors han de tenir la mateixa dimensió per ser sumats.");
            return null;
        }
        double[] result = new double[getDim()];
        for(int i=0; i<getDim(); i++){
            result[i] = elements[i] + v.elements[i];
        }
        return new Vector(result);
    }

    public Vector subtract(Vector v){
        if(getDim() != v.getDim()){
            System.out.println("Els vectors han de tenir la mateixa dimensió per ser restats.");
            return null;
        }
        double[] result = new double[getDim()];
        for(int i=0; i<getDim(); i++){
            result[i] = elements[i] - v.elements[i];
        }
        return new Vector(result);
    }

    public Vector multiply(Vector v){
        if(getDim() != v.getDim()){
            System.out.println("Els vectors han de tenir la mateixa dimensió per ser multiplicats.");
            return null;
        }
        double[] result = new double[getDim()];
        for(int i=0; i<getDim(); i++){
            result[i] = elements[i] * v.elements[i];
        }
        return new Vector(result);
    }

    public Vector divide(Vector v){
        if(getDim() != v.getDim()){
            System.out.println("Els vectors han de tenir la mateixa dimensió per ser dividits.");
            return null;
        }
        double[] result = new double[getDim()];
        for(int i=0; i<getDim(); i++){
            result[i] = elements[i] / v.elements[i];
        }
        return new Vector(result);
    }

    public Vector scalarmultiply(double scalar){
        double[] result = new double[getDim()];
        for(int i=0; i<getDim(); i++){
            result[i] = elements[i] * scalar;
        }
        return new Vector(result);
    }

    public Vector scalardivide(double scalar){
        double[] result = new double[getDim()];
        for(int i=0; i<getDim(); i++){
            result[i] = elements[i] / scalar;
        }
        return new Vector(result);
    }

    public Vector sqrt(){
        double[] result = new double[getDim()];
        for(int i=0; i<getDim(); i++){
            result[i] = Math.sqrt(elements[i]);
        }
        return new Vector(result);
    }

    public double dot(Vector v){
        if(getDim() != v.getDim()){
            System.out.println("Els vectors han de tenir la mateixa dimensió per calcular el producte escalar.");
            return 0;
        }
        double result = 0;
        for(int i=0; i<getDim(); i++){
            result += elements[i] * v.elements[i];
        }
        return result;
    }

    public double norm(){
        double sum = 0;
        for(int i=0; i<getDim(); i++){
            sum += elements[i] * elements[i];
        }
        return Math.sqrt(sum);
    }

    public String toString(){
        String result = "[";
        for(int i=0; i<getDim(); i++){
            result += elements[i];
            if(i < getDim() - 1){
                result += ", ";
            }
        }
        result += "]";
        return result;
    }

    public Vector augment() {

        double[] v_augmentat = new double[getDim() + 1];    //creem un nou vector amb una dimensió més

        for (int i = 0; i < getDim(); i++) {    //copiem els elements del vector original al nou vector
            v_augmentat[i] = elements[i];
        }

        v_augmentat[getDim()] = 1.0;    //afegim valor 1.0 al final del nou vector

        return new Vector(v_augmentat);
    }
}
