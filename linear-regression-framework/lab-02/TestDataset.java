public class TestDataset {
    public static void main(String[] args) {
        //creació de record record d'exemple per a comprovar
        Vector vec1 = new Vector(2, 1.0);
        Vector vec2 = new Vector(2, 3.0);
        Vector vec3 = new Vector(2, 5.0);
        
        Record rec1 = new Record(vec1, 10.0);
        Record rec2 = new Record(vec2, 20.0);
        Record rec3 = new Record(vec3, 30.0);

        //creem un dataset i afegim els records per comprovar el mètode addRecord
        Dataset dataset = new Dataset(2);
        dataset.addRecord(rec1);
        dataset.addRecord(rec2);
        dataset.addRecord(rec3);

        //imprimim el dataset 
        System.out.println("Dataset:");
        System.out.println(dataset.toString());

        System.out.println("\n");

        //imprimim la mitjana i desviació estàndard de les entrades
        System.out.println("Mitjana de les entrades:");
        System.out.println(dataset.meanInput());
        System.out.println("Desviació estàndad de les entrades:");
        System.out.println(dataset.stdInput());

        System.out.println("\n");

        //imprimim la mitjana i desviació estàndard de les sortides
        System.out.println("Mitjana de les entrades:");
        System.out.println(dataset.meanOutput());
        System.out.println("Desviació estàndard de les sortides:");
        System.out.println(dataset.stdOutput());

        //creem un standarizedDataset a partir del dataset original i apliquem la standarització
        StandarizedDataset standarized = dataset.standardize();

        System.out.println("\n");

        //imprimim el dataset estandaritzat
        System.out.println("Dataset estandaritzat:");
        System.out.println(standarized.toString());

        System.out.println("\n");

        //comprovem que la mitjana i la desviació estàndard del standarizeddataset siguin 0 i 1
        System.out.println("Mitjana de les entrades del dataset estandaritzat:");
        System.out.println(standarized.meanInput());
        System.out.println("Desviació estàndard de les entrades en el dataset estandaritzat:");
        System.out.println(standarized.stdInput());
        System.out.println("Mitjana de les sortides del dataset estandaritzat:");
        System.out.println(standarized.meanOutput());
        System.out.println("Desviació estàndard de les sortides del dataset estandaritzat:");
        System.out.println(standarized.stdOutput());
    }
}
