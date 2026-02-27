package repository;

import model.state.ProgramState;

import java.util.List;

public interface IRepository {
    void addProgram(ProgramState program);
    void logPrgStateExec(ProgramState state) throws Exception;
    List<ProgramState> getPrgList();
    void setPrgList(List<ProgramState> prgList);
}
