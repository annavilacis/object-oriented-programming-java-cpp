#ifndef __GRADIENTDESCENT__
#define __GRADIENTDESCENT__

#include "Algorithm.h"

class GradientDescent : public Algorithm {
private:
    double stoppingCriterion;

public:
    GradientDescent(double lr, double sc) : Algorithm(lr, sc), stoppingCriterion(sc) {}

    Model solve(Dataset ds) override {
        int dim = ds.getDim();
        Vector initialParams(dim + 1, 0.0);
        
        Model model(initialParams); 
        
        bool converged = false;
        while (!converged) {
            Vector g = gradient(ds, model);
            
            model.update(g, learningRate);
            
            if (g.norm() < stoppingCriterion) {
                converged = true;
            }
        }
        return model;
    }

    Vector gradient(Dataset ds, Model model) {
        int dim = ds.getDim();
        Vector totalGradient(dim + 1, 0.0);
        std::vector<Record> data = ds.getData();
        
        for (const auto& record : data) {
            Vector x = record.getInput().augment();
            double prediction = model.predict(x);
            double error = prediction - record.getOutput();
            totalGradient = totalGradient.add(x.multiply(error));
        }
        return totalGradient.divide((double)data.size());
    }
};

#endif