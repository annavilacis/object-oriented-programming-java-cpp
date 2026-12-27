#ifndef __SUPERVISEDLEARNER__ 
#define __SUPERVISEDLEARNER__

#include "Algorithm.h"

class SupervisedLearner {
    private:
        Algorithm* algorithm; 
        Dataset dataset;
        Model model;
    
    public:
        SupervisedLearner(Algorithm* a, Dataset d): algorithm(a), dataset(d), model(d.getDim() + 1) {}
        
        void solve() {
            model = algorithm->solve(dataset);
        }

        double predict(Vector v) { 
            Vector augmented = v.augment();
            return model.predict(augmented);
        }

        friend std::ostream& operator<<(std::ostream& os, SupervisedLearner& sl) {
            os << "Model parameters: " << sl.model; 
            return os;
        }    
};

#endif