package controller;

import model.state.ProgramState;

import java.util.List;

public interface IController {
    //ProgramState oneStepExec(ProgramState state);
    void allStepExec() throws Exception;
    List<ProgramState> removeCompletedPrg(List<ProgramState> inPrgList);
    void oneStepForAllPrg(List<ProgramState> prgList);
}
