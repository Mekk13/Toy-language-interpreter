import controller.Controller;
import exceptions.TypeCheckFailedException;
import model.expression.*;
import model.state.*;
import model.statement.*;
import model.type.BoolType;
import model.type.IntType;
import model.type.RefType;
import model.type.StringType;
import model.value.BooleanValue;
import model.value.IntegerValue;
import model.value.StringValue;
import model.value.Value;
import repository.Repository;
import view.ExitCommand;
import view.RunExample;
import view.TextMenu;

import java.io.BufferedReader;
import java.util.concurrent.Executors;


public class Interpreter {

    private static Controller makeController(Statement program , String logfile){

        try{
            program.typecheck(new TypeDictionary<>());
        }catch (Exception e){
            throw new TypeCheckFailedException("Type check failed"+ program);
        }

        var exeStack = new StackExecutionStack<Statement>();
        var symTable = new MapSymbolTable<String, Value>();
        var out = new ListOut<Value>();
        var fileTable = new FileTable<String, BufferedReader>();
        var heap = new Heap<Integer, Value>();


        var prgState = new ProgramState(exeStack,symTable,out,program,fileTable,heap);

        prgState.getExecutionStack().push(program);

        var repo = new Repository(logfile);
        repo.addProgram(prgState);


        return new Controller(repo, Executors.newFixedThreadPool(2));
    }

    public static void main(String[] args) {
        //program: int v; v=2; Print(v);
        Statement ex1 = new CompoundStatement(
                new VariableDeclarationStatement(new IntType(), "v"),
                new CompoundStatement(
                        new AssignmentStatement("v",new ConstantExpression(new IntegerValue(2))),
                        new PrintStatement(new VariableExpression("v"))
                )
        );

        Controller ex1Controller = makeController(ex1,"log1.txt");

        /**
         * string varf;
         * varf="test.in";
         * openRFile(varf);
         * int varc;
         * readFile(varf,varc);print(varc);
         * readFile(varf,varc);print(varc)
         * closeRFile(varf)
         * */

        Statement ex2 = new CompoundStatement(
                new VariableDeclarationStatement(new StringType(), "varf"),
                new CompoundStatement(
                        new AssignmentStatement("varf", new ConstantExpression(new StringValue("test.in"))),
                        new CompoundStatement(
                                new openRFile(new VariableExpression("varf")),
                                new CompoundStatement(
                                        new VariableDeclarationStatement(new IntType(), "varc"),
                                        new CompoundStatement(
                                                new readFile(new VariableExpression("varf"), "varc"),
                                                new CompoundStatement(
                                                        new PrintStatement(new VariableExpression("varc")),
                                                        new CompoundStatement(
                                                                new readFile(new VariableExpression("varf"), "varc"),
                                                                new CompoundStatement(
                                                                        new PrintStatement(new VariableExpression("varc")),
                                                                        new closeRFile(new VariableExpression("varf"))
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );

        Controller ex2Controller = makeController(ex2,"log2.txt");

//        int a;
//        a=2+3*5;
//        int b;
//        b=a-4/2 + 7;
//        Print(b)

        Statement ex3 = new CompoundStatement(
                new VariableDeclarationStatement(new IntType(), "a"),
                new CompoundStatement(
                        new AssignmentStatement("a",
                                // a = 2 + (3 * 5)
                                new BinaryOperatorExpression("+",
                                        new ConstantExpression(new IntegerValue(2)),
                                        new BinaryOperatorExpression("*",
                                                new ConstantExpression(new IntegerValue(3)),
                                                new ConstantExpression(new IntegerValue(5))
                                        )
                                )
                        ),
                        new CompoundStatement(
                                new VariableDeclarationStatement(new IntType(), "b"),
                                new CompoundStatement(
                                        new AssignmentStatement("b",
                                                // b = a - (4 / 2) + 7
                                                new BinaryOperatorExpression("+",
                                                        new BinaryOperatorExpression("-",
                                                                new VariableExpression("a"),
                                                                new BinaryOperatorExpression("/",
                                                                        new ConstantExpression(new IntegerValue(4)),
                                                                        new ConstantExpression(new IntegerValue(2))
                                                                )
                                                        ),
                                                        new ConstantExpression(new IntegerValue(7))
                                                )
                                        ),
                                        new PrintStatement(new VariableExpression("b"))
                                )
                        )
                )
        );

        Controller ex3Controller = makeController(ex3,"log3.txt");

        Statement ex4 = new CompoundStatement(
                new VariableDeclarationStatement(new BoolType(), "a"),
                new CompoundStatement(
                        new AssignmentStatement("a", new ConstantExpression(new BooleanValue(false))),
                        new CompoundStatement(
                                new VariableDeclarationStatement(new IntType(), "v"),
                                new CompoundStatement(
                                        new IfStatement(
                                                new VariableExpression("a"),
                                                new AssignmentStatement("v",
                                                        new ConstantExpression(new IntegerValue(2))
                                                ),
                                                new AssignmentStatement("v",
                                                        new ConstantExpression(new IntegerValue(3))
                                                )
                                        ),
                                        new PrintStatement(new VariableExpression("v"))
                                )
                        )
                )
        );

        Controller ex4Controller = makeController(ex4,"log4.txt");

        // Ref int v; new(v,20); Ref Ref int a; new(a,v); print(v); print(a)
        Statement heapEx1 = new CompoundStatement(
                new VariableDeclarationStatement(new RefType(new IntType()), "v"),
                new CompoundStatement(
                        new NewStatement("v", new ConstantExpression(new IntegerValue(20))),
                        new CompoundStatement(
                                new VariableDeclarationStatement(new RefType(new RefType(new IntType())), "a"),
                                new CompoundStatement(
                                        new NewStatement("a", new VariableExpression("v")),
                                        new CompoundStatement(
                                                new PrintStatement(new VariableExpression("v")),
                                                new PrintStatement(new VariableExpression("a"))
                                        )
                                )
                        )
                )
        );
        Controller heapEx1Controller = makeController(heapEx1, "heapLog1.txt");

        // Ref int v; new(v,20); Ref Ref int a; new(a,v); print(rH(v)); print(rH(rH(a))+5)
        Statement heapEx2 = new CompoundStatement(
                new VariableDeclarationStatement(new RefType(new IntType()), "v"),
                new CompoundStatement(
                        new NewStatement("v", new ConstantExpression(new IntegerValue(20))),
                        new CompoundStatement(
                                new VariableDeclarationStatement(new RefType(new RefType(new IntType())), "a"),
                                new CompoundStatement(
                                        new NewStatement("a", new VariableExpression("v")),
                                        new CompoundStatement(
                                                new PrintStatement(new ReadHeapExpression(new VariableExpression("v"))),
                                                new PrintStatement(new BinaryOperatorExpression("+",
                                                        new ReadHeapExpression(new ReadHeapExpression(new VariableExpression("a"))),
                                                        new ConstantExpression(new IntegerValue(5))
                                                ))
                                        )
                                )
                        )
                )
        );
        Controller heapEx2Controller = makeController(heapEx2, "heapLog2.txt");


        // Ref int v; new(v,20); print(rH(v)); wH(v,30); print(rH(v)+5)
        Statement heapEx3 = new CompoundStatement(
                new VariableDeclarationStatement(new RefType(new IntType()), "v"),
                new CompoundStatement(
                        new NewStatement("v", new ConstantExpression(new IntegerValue(20))),
                        new CompoundStatement(
                                new PrintStatement(new ReadHeapExpression(new VariableExpression("v"))),
                                new CompoundStatement(
                                        new WriteHeapStatement("v", new ConstantExpression(new IntegerValue(30))),
                                        new PrintStatement(new BinaryOperatorExpression("+",
                                                new ReadHeapExpression(new VariableExpression("v")),
                                                new ConstantExpression(new IntegerValue(5))
                                        ))
                                )
                        )
                )
        );
        Controller heapEx3Controller = makeController(heapEx3, "heapLog3.txt");

        // Garbage Collector Test Example: Ref int v;new(v,20);Ref Ref int a; new(a,v); new(v,30);print(rH(rH(a)))
        Statement gcTestExample = new CompoundStatement(
                new VariableDeclarationStatement(new RefType(new IntType()), "v"),
                new CompoundStatement(
                        new NewStatement("v", new ConstantExpression(new IntegerValue(20))),
                        new CompoundStatement(
                                new VariableDeclarationStatement(new RefType(new RefType(new IntType())), "a"),
                                new CompoundStatement(
                                        new NewStatement("a", new VariableExpression("v")),
                                        new CompoundStatement(
                                                new NewStatement("v", new ConstantExpression(new IntegerValue(30))),
                                                new PrintStatement(
                                                        new ReadHeapExpression(
                                                                new ReadHeapExpression(new VariableExpression("a"))
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );
        Controller gcTestController = makeController(gcTestExample, "gcLog.txt");

        // While Statement Example: int v; v=4; (while (v>0) print(v);v=v-1);print(v)
        Statement whileExample = new CompoundStatement(
                new VariableDeclarationStatement(new IntType(), "v"),
                new CompoundStatement(
                        new AssignmentStatement("v", new ConstantExpression(new IntegerValue(4))),
                        new CompoundStatement(
                                new WhileStatement(
                                        new RelationalExpression(
                                                new VariableExpression("v"),
                                                new ConstantExpression(new IntegerValue(0)),
                                                ">"
                                        ),
                                        new CompoundStatement(
                                                new PrintStatement(new VariableExpression("v")),
                                                new AssignmentStatement("v",
                                                        new BinaryOperatorExpression("-",
                                                                new VariableExpression("v"),
                                                                new ConstantExpression(new IntegerValue(1))
                                                        )
                                                )
                                        )
                                ),
                                new PrintStatement(new VariableExpression("v"))
                        )
                )
        );
        Controller whileController = makeController(whileExample, "whileLog.txt");

        //Example:
//      int v; Ref int a; v=10;new(a,22);
//      fork(wH(a,30);v=32;print(v);print(rH(a)));
//      print(v);print(rH(a))
        Statement forkExample = new CompoundStatement(
                new VariableDeclarationStatement(new IntType(), "v"),
                new CompoundStatement(
                        new VariableDeclarationStatement(new RefType(new IntType()), "a"),
                        new CompoundStatement(
                                new AssignmentStatement("v", new ConstantExpression(new IntegerValue(10))),
                                new CompoundStatement(
                                        new NewStatement("a", new ConstantExpression(new IntegerValue(22))),
                                        new CompoundStatement(
                                                new forkStmt(
                                                        new CompoundStatement(
                                                                new WriteHeapStatement("a", new ConstantExpression(new IntegerValue(30))),
                                                                new CompoundStatement(
                                                                        new AssignmentStatement("v", new ConstantExpression(new IntegerValue(32))),
                                                                        new CompoundStatement(
                                                                                new PrintStatement(new VariableExpression("v")),
                                                                                new PrintStatement(new ReadHeapExpression(new VariableExpression("a")))
                                                                        )
                                                                )
                                                        )
                                                ),
                                                new CompoundStatement(
                                                        new PrintStatement(new VariableExpression("v")),
                                                        new PrintStatement(new ReadHeapExpression(new VariableExpression("a")))
                                                )
                                        )
                                )
                        )
                )
        );

        Controller forkController = makeController(forkExample, "fork.txt");

        TextMenu menu = new  TextMenu();
        menu.addCommand(new ExitCommand("0","Exit"));
        menu.addCommand(new RunExample("1","First Program",ex1Controller));
        menu.addCommand(new RunExample("2","Second Program",ex2Controller));
        menu.addCommand(new RunExample("3","Third Program",ex3Controller));
        menu.addCommand(new RunExample("4","Fourth Program",ex4Controller));
        menu.addCommand(new RunExample("5","Heap Allocation Example", heapEx1Controller));
        menu.addCommand(new RunExample("6","Heap Reading Example", heapEx2Controller));
        menu.addCommand(new RunExample("7","Heap Writing Example", heapEx3Controller));
        menu.addCommand(new RunExample("8","Garbage Collector Test", gcTestController));
        menu.addCommand(new RunExample("9","While Statement Example", whileController));
        menu.addCommand(new RunExample("10","Fork Example", forkController));

        menu.show();
    }
}