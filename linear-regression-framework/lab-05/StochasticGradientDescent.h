#ifndef __STOCHASTICGRADIENTDESCENT__
#define __STOCHASTICGRADIENTDESCENT__

#include "Algorithm.h"

class StochasticGradientDescent : public Algorithm {
private:
    int batchSize;
    int iterations;

public:
    StochasticGradientDescent(double lr, int bs, int it) 
        : Algorithm(lr, 0.0), batchSize(bs), iterations(it) {}

    Model solve(Dataset ds) override {
        int dim = ds.getDim();
        Model model(dim + 1);
        
        std::vector<Record> data = ds.getData();
        std::default_random_engine engine{ std::random_device{}() };

        for (int i = 0; i < iterations; ++i) {
            std::shuffle(data.begin(), data.end(), engine);
            
            std::vector<Record> batch;
            for (int j = 0; j < batchSize && j < data.size(); ++j) {
                batch.push_back(data[j]);
            }
            
            Vector g = stochasticGradient(batch, model);
            model.update(g, learningRate);
        }
        return model;
    }

    Vector stochasticGradient(std::vector<Record> batch, Model model) {
        Vector totalGradient(model.getParams().getDim(), 0.0);
        for (Record r : batch) {
            Vector x = r.getInput().augment();
            double error = model.predict(x) - r.getOutput();
            totalGradient = totalGradient.add(x.multiply(error));
        }
        return totalGradient.divide((double)batch.size());
    }
};

#endif