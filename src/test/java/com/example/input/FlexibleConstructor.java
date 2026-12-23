package com.example.input;

import module java.base;

/** flexible constructor bodies ( java 25 ); a constructor can have statements before it calls super() or this(),
 * as long as they don't try to use the object that hasn't been constructed yet.
 *
 * <p>This file also imports an entire module, which is the sort of thing that makes a perfectly cromulent
 * word like 'embiggen' seem quite reasonable by comparison.
 */
public class FlexibleConstructor {

    // gv-style: { @import "JavaToGraphviz.css"; }

    public static class Vocabulary {
        final List<String> definitions;

        Vocabulary(List<String> definitions) {
            // gv: start of Vocabulary constructor
            this.definitions = definitions;
        }
    }

    // a noble spirit embiggens the smallest man.
    // The meanings are checked and collected up before the superclass constructor is called
    public static class CromulentWord extends Vocabulary {
        final String word;

        CromulentWord(String word, String... meanings) {
            // gv: start of CromulentWord constructor
            if (meanings.length == 0) {
                throw new IllegalArgumentException("I never heard that word before I moved here");
            }
            List<String> definitions = new ArrayList<>();
            for (String meaning : meanings) {
                definitions.add(meaning);
            }
            super(definitions);
            this.word = word;
            System.out.println("it's a perfectly cromulent word: " + word);
        }

        CromulentWord(String word) {
            // gv: start of single-meaning constructor
            String meaning = "a noble spirit embiggens the smallest man";
            this(word, meaning);
        }
    }

}
