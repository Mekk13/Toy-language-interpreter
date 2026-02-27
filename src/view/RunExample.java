package view;

import controller.Controller;
import exceptions.ExecutionException;

public class RunExample extends Command {
    private final Controller controller;
    public RunExample(String key, String desc, Controller ctr) {
        super(key, desc);
        this.controller = ctr;
    }

    @Override
    public void execute() {
        try{
            controller.allStepExec();
        }
        catch(Exception e){
            throw new ExecutionException(e.getMessage());
        }
    }
}
