#ifndef FUNCTION    //evitem que l'arxiu s'inclueixi varis cops
#define FUNCTION

#include "Program.h"

class Function : public Instruction {   //Function hereta d'Instruction

private:
    Program* program; // pointer a un objecte Program (representa cos funció)

public:
    Function(const std::string& w, Program* p)  //constructor
        : Instruction(w), program(p) {}

    Program* getProgram() const {   //obtenim el pointer al programa associat a la funció
        return program;
    }
};

#endif
