package com.example.input;

import java.util.List;
import java.util.function.BiFunction;

/** unnamed variables and patterns ( java 22 ); declarations that are called '_' because
 * nobody is ever going to refer to them again.
 *
 * <p>One does not simply name a variable.
 */
public class UnnamedVariables {

    // gv-style: { @import "JavaToGraphviz.css"; }

    public sealed interface Member permits Hobbit, Elf, Dwarf {}
    public record Hobbit(String name) implements Member {}
    public record Elf(String name) implements Member {}
    public record Dwarf(String name, int beardLength) implements Member {}
    public record Pair(Object first, Object second) {}

    private int counter() {
        return 9;
    }

    // an unnamed catch parameter, local variable, and loop variable
    public void testOneDoesNotSimply(List<String> fellowship) {
        // gv: start of method
        try {
            Integer.parseInt("walk into mordor");
        } catch (NumberFormatException _) {
            System.out.println("one does not simply");
        }
        int _ = counter();
        int members = 0;
        for (var _ : fellowship) {
            members++;
        }
        System.out.println(members);
    }

    // an unnamed lambda parameter
    public String testLambda() {
        // gv: start of method
        BiFunction<String, Integer, String> greet = (name, _) -> "hello " + name;
        return greet.apply("frodo", 111);
    }

    // unnamed patterns, and multiple patterns in a single case ( which can't declare any variables )
    public String testPatterns(Member member, Pair pair) {
        // gv: start of method
        String result = switch (member) {
            case Hobbit _, Elf _ -> "not a dwarf";
            case Dwarf(String _, int beardLength) when beardLength > 10 -> "a dwarf with an impressive beard";
            case Dwarf _ -> "a dwarf";
        };
        if (pair instanceof Pair(String _, var second)) {
            result = result + " " + second;
        }
        return result;
    }

}
