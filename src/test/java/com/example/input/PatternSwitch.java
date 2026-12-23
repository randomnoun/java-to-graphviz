package com.example.input;

/** pattern matching ( java 21 ); type patterns, record patterns and guards in switches and instanceofs,
 * and 'case null' and 'case null, default'.
 *
 * <p>Which is a lot like asking a shopkeeper what kind of cheese is on the shelf,
 * and finding out that it might not be any kind of cheese at all.
 */
public class PatternSwitch {

    // gv-style: { @import "JavaToGraphviz.css"; }

    public sealed interface Cheese permits Cheddar, Camembert, Stilton {}
    public record Cheddar(int ageInMonths) implements Cheese {}
    public record Camembert(boolean runny) implements Cheese {}
    public record Stilton(String origin) implements Cheese {}
    public record Shelf(Cheese cheese, int quantity) {}

    // type patterns, a guard on one of them, and 'case null'
    public String testWhatKindOfCheese(Object o) {
        // gv: start of method
        return switch (o) {
            case null -> "this is a cheese shop, and there is no cheese";
            case Cheddar c when c.ageInMonths() > 24 -> "mature cheddar";
            case Cheddar c -> "cheddar";
            case Camembert c -> "camembert";
            case Stilton s -> "stilton";
            default -> "not even slightly cheese";
        };
    }

    // record patterns, which deconstruct the cheese. no default; the cheeses are sealed, so this is exhaustive
    public String testHowRunnyIsIt(Cheese cheese) {
        // gv: start of method
        return switch (cheese) {
            case Cheddar(int age) when age < 1 -> "barely cheese";
            case Cheddar(int age) -> "aged " + age + " months";
            case Camembert(boolean runny) when runny -> "it's a bit runny";
            case Camembert(boolean runny) -> "it's not at all runny";
            case Stilton(String origin) -> "stilton from " + origin;
        };
    }

    // nested record patterns in a switch statement, and 'case null, default'
    public void testTheShelf(Shelf shelf) {
        // gv: start of method
        switch (shelf) {
            case Shelf(Cheddar(int age), int quantity) when quantity > 0 -> System.out.println("cheddar in stock, aged " + age);
            case Shelf(Cheese cheese, int quantity) when quantity > 0 -> System.out.println("some other cheese");
            case null, default -> System.out.println("the shelf is bare");
        }
        System.out.println("next customer please");
    }

    // old-style cases can have patterns as well
    public void testColonPatterns(Object o) {
        // gv: start of method
        switch (o) {
            case Cheddar c:
                System.out.println("cheddar");
                break;
            case Camembert c:
                System.out.println("camembert");
                break;
            default:
                System.out.println("no cheese");
        }
    }

    // a record pattern in an instanceof
    public boolean testIsThereAnyLeft(Object o) {
        // gv: start of method
        if (o instanceof Shelf(Cheddar(int age), int quantity) && quantity > 0) {
            return true;
        }
        return false;
    }

}
