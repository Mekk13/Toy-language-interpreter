package controller;

import exceptions.EmptyStackException;
import exceptions.MyException;
import model.state.IHeap;
import model.state.ProgramState;
import model.statement.Statement;
import model.value.Value;
import repository.IRepository;

import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class Controller implements IController {
    private final IRepository repository;
    private ExecutorService executor;

    public Controller(IRepository repository, ExecutorService executor) {
        this.repository = repository;
        this.executor = executor;
    }

    public void addProgram(ProgramState program) {
        repository.addProgram(program);
    }

    @Override
    public List<ProgramState> removeCompletedPrg(List<ProgramState> inPrgList) {
        return inPrgList.stream()
                .filter(p-> p.isNotCompleted())
                .collect(Collectors.toList());
    }

    @Override
    public void oneStepForAllPrg(List<ProgramState> prgList) {
        prgList.forEach(prg -> {
            try {
                repository.logPrgStateExec(prg);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        List<Callable<ProgramState>> callList = prgList.stream()
                .map((ProgramState p)->(Callable<ProgramState>)(() -> {return p.oneStepExec();} ))
                .toList();

        List<ProgramState> newPrgList = null;
        try {
            newPrgList = executor.invokeAll(callList).stream()
                    .map(future->{try{return future.get();} catch(Exception e){
                        System.err.println("Thread execution failed: " + e.getMessage());
                        return null;
                    }})
                    .filter(p->p!=null)
                    .toList();
        } catch (InterruptedException e) {
            throw new MyException(e.getMessage());
        }
        prgList.addAll(newPrgList);

        prgList.forEach(prg-> {
            try {
                repository.logPrgStateExec(prg);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        repository.setPrgList(prgList);
    }

    //wrapper without prg list as parameter - GUI friendly
    public void oneStepForAllPrg() {
        List<ProgramState> prgList = removeCompletedPrg(repository.getPrgList());
        if (prgList.isEmpty())
            return;

        oneStepForAllPrg(prgList);

        repository.setPrgList(prgList);
    }


    @Override
    public void allStepExec() throws Exception {
        executor = Executors.newFixedThreadPool(2);

        List<ProgramState> prgList = removeCompletedPrg(repository.getPrgList());
        while(prgList.size()>0){

            IHeap<Integer,Value> heap = prgList.get(0).getHeap();
            List<Value> symTableValues = prgList.stream()
                    .flatMap(p->p.getSymbolTable().getMap().values().stream())
                    .toList();

            Map<Integer, Value> newHeap = GarbageCollector.safeGarbageCollector(
                    GarbageCollector.getAddrFromSymTable(symTableValues),
                    heap.getContent()
            );
            heap.setContent(newHeap);

            oneStepForAllPrg(prgList);
            prgList = removeCompletedPrg(repository.getPrgList());
        }
        executor.shutdownNow();
        repository.setPrgList(prgList);


    }


    public List<ProgramState> getPrgList() {
        return repository.getPrgList();
    }
}



