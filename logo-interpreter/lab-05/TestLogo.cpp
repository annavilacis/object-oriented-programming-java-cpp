
#include "Logo.h"
#include "Program.h"
#include "Turtle.h"
#include <iostream>
#include <string>

int main() {
    //creem un objeto Logo
    Logo logo;

    //afegim instruccions de turtle
    logo.addTurtleInstruction("MOVE", 0, 1000);
    logo.addTurtleInstruction("TURN", -360, 360);
    logo.addTurtleInstruction("PEN", 0, 1);

    //creem un programa
    Program* programa = new Program();
    programa->addStatement("PEN", 1);
    programa->addStatement("MOVE", 100);
    programa->addStatement("TURN", 90);
    programa->addStatement("MOVE", 50);

    //afegim function al logo
    logo.addFunction("myFunction", programa);

    //executem el programa
    Instruction* funct = logo.getInstruction("myFunction");
    if (funct != nullptr) {
        Function* function = dynamic_cast<Function*>(funct);
        if (function != nullptr) {
            Program* funcProgram = function->getProgram();

            for (int i = 0; i < funcProgram->getSize(); ++i) {
                Statement* dec = funcProgram->getStatement(i);
                Instruction* instrTur = logo.getInstruction(dec->getWord());

                if (instrTur != nullptr) {
                    TurtleInstruction* turtleInstr = dynamic_cast<TurtleInstruction*>(instrTur);
                    if (turtleInstr != nullptr && instrTur->isLegal(dec->getParam())) {
                        turtleInstr->apply(dec->getParam());
                    } else {
                        std::cout << "Invàlid: " << dec->toString() << std::endl;
                    }
                } else {
                    std::cout << "Instrucció desconeguda: " << dec->getWord() << std::endl;
                }
            }
        }
    }

    //estat final de la tortuga
    std::cout << "Final Turtle State: " << logo.getInstruction("MOVE")->toString() << std::endl;

    return 0;
}

