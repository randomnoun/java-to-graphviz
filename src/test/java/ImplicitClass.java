// a compact source file ( java 25 ); there's no class declaration here, so everything in this file
// belongs to a class that the compiler makes up, and the entry point doesn't need to be public or static.
// ( which is quite appropriate, as this is about the class system )
//
// There's no package declaration either ( compact source files can't have one ), so the class that
// gets made up for this file is in the unnamed package, and the file lives at the root of the source tree.

// gv-style: { @import "JavaToGraphviz.css"; }

int upperClass = 3;
int middleClass = 2;
int lowerClass = 1;

String regard(int him) {
    // gv: start of method
    if (him > middleClass) {
        return "I look up to him because he is upper class";
    } else if (him < middleClass) {
        return "but I look down on him because he is lower class";
    }
    return "we're in the same boat";
}

void main() {
    // gv: start of main
    int[] society = { upperClass, middleClass, lowerClass };
    for (int him : society) {
        System.out.println(regard(him));
        if (him == lowerClass) {
            System.out.println("I know my place");
            break;
        }
    }
}
