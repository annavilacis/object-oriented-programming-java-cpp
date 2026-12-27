#ifndef LOGO    //evitem que l'arxiu s'inclueixi varis cops
#define LOGO

#include "Instruction.h"
#include "TurtleInstruction.h"
#include "Function.h"
#include <map>
#include <string>

class Logo {

private:
    Turtle turtle; 
    std::map<std::string, Instruction*> inst;    //emmagatzema les instruccions

public:
    Logo() {} //Constructor

    Instruction* getInstruction(const std::string& n) { //retorna la instrucció corresponent
        return inst[n];
    }

    void addFunction(const std::string& n, Program* p) {    //afegeix una funció
        inst[n] = new Function(n, p);
    }

    void addTurtleInstruction(const std::string& n, int lb, int ub) {   //afegeix una instrucció específica
        inst[n] = new TurtleInstruction(n, lb, ub, &turtle);
    }

    ~Logo() {   //allibera la mem dinàmica assignada per les instruccions
        for (auto& pair : inst) {
            delete pair.second;
        }
    }
};

#endif