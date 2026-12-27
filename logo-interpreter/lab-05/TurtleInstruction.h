#ifndef TURTLEINSTRUCTION   //evitem que l'arxiu s'inclueixi varis cops
#define TURTLEINSTRUCTION

#include "Instruction.h"
#include "Turtle.h"

class TurtleInstruction : public Instruction {  //TurtleInstruction hereta de Instruction

private:
    Turtle* turtle; // pointer

public:
    TurtleInstruction(const std::string& w, int lb, int ub, Turtle* t)  //constructor
        : Instruction(w, lb, ub), turtle(t) {}

    void apply(int p) {     //aplicar les instruccions depenent del tipus
        if (getWord() == "MOVE") {  //endavant
            turtle->moveFwd(p);
        } else if (getWord() == "TURN") {   //girar
            turtle->rotate(p);
        } else if (getWord() == "PEN") {    //canviar estat boli
            turtle->setPen(p);
        }
    }
    std::string toString() const override {     //obtenim info de la instrucció per pantalla
        std::stringstream ss;
        ss << getWord() << " " << turtle->toString();
        return ss.str();
}

};

#endif