#ifndef __ALGORITHM__
#define __ALGORITHM__

#include "Dataset.h"
#include "Model.h"

class Algorithm {
    protected:
        double learningRate;
    
    public:
        Algorithm(double lr, double sc): learningRate(lr) {}

        virtual ~Algorithm() {}

        virtual Model solve(Dataset ds) = 0;
    };

#endif
