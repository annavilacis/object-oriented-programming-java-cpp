#ifndef INSTRUCTION     //evitem que l'arxiu s'inclueixi varis cops
#define INSTRUCTION

#include <string>
#include <sstream>

class Instruction {

protected: 
    std::string word;
    int lowerBound;
    int upperBound;

public:
    Instruction(const std::string& w, int lb, int ub)   //constructor
        : word(w), lowerBound(lb), upperBound(ub) {}

    Instruction(const std::string& w)   //constructor
        : word(w), lowerBound(0), upperBound(0) {}

    virtual ~Instruction() = default;   //destructor virtual

    std::string getWord() const {   //obtenim nom de la instrucció
        return word;
    }

    virtual bool isLegal(int p) const {     //verifiquem si un valor donat està dins el rang
        return p >= lowerBound && p <= upperBound;
    }

    virtual std::string toString() const {      //obtenim la info de la instrucció
        std::stringstream ss;
        ss << word << " [" << lowerBound << ", " << upperBound << "]";
        return ss.str();
    }
};

#endif