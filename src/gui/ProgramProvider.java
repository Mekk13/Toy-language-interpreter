package gui;
import model.expression.*;
import model.statement.*;
import model.type.*;
import model.value.*;

import java.util.*;

public class ProgramProvider {
    public static Map<String,Statement> getAllPrograms(){
        Map<String,Statement> programs = new LinkedHashMap<>();

        //program: int v; v=2; Print(v);
        Statement ex1 =
                new CompoundStatement(
                        new VariableDeclarationStatement(new IntType(), "v"),
                        new CompoundStatement(
                                new AssignmentStatement("v",new ConstantExpression(new IntegerValue(2))),
                                new PrintStatement(new VariableExpression("v"))
                        )
                );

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

        // Ref int v; new(v,20); Ref Ref int a; new(a,v); print(v); print(a)
        Statement ex5 = new CompoundStatement(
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

        // Ref int v; new(v,20); Ref Ref int a; new(a,v); print(rH(v)); print(rH(rH(a))+5)
        Statement ex6 = new CompoundStatement(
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

        // Ref int v; new(v,20); print(rH(v)); wH(v,30); print(rH(v)+5)
        Statement ex7  = new CompoundStatement(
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

        // Garbage Collector Test Example: Ref int v;new(v,20);Ref Ref int a; new(a,v); new(v,30);print(rH(rH(a)))
        Statement ex8 = new CompoundStatement(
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

        // While Statement Example: int v; v=4; (while (v>0) print(v);v=v-1);print(v)
        Statement ex9 = new CompoundStatement(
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

        //Example:
//      int v; Ref int a; v=10;new(a,22);
//      fork(wH(a,30);v=32;print(v);print(rH(a)));
//      print(v);print(rH(a))
        Statement ex10 = new CompoundStatement(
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

        programs.put("ex1", ex1);
        programs.put("ex2", ex2);
        programs.put("ex3", ex3);
        programs.put("ex4", ex4);
        programs.put("ex5", ex5);
        programs.put("ex6", ex6);
        programs.put("ex7", ex7);
        programs.put("ex8", ex8);
        programs.put("ex9", ex9);
        programs.put("ex10", ex10);


        return programs;
    }
}
