# 1.0.8

## Updates

* add release notes ( src/site/release-notes.md and release-notes-all.md ), which are used for the github release
* bump common-public dependency to reduce CLI size; remove cli from central
* upgrade tests to junit 6 

# 1.0.5

## Updates

* upgrade the eclipse jdt parser; java-to-graphviz now needs java 21 or later to run, but can parse source code up to java 26
* new java constructs: switch expressions and arrow cases, pattern matching in switch and instanceof, guards, `case null, default`, unnamed variables, flexible constructor bodies, compact source files
* new nodes for enums, records, interfaces, initializer blocks, assert, throw, `for(;;)`, labelled statements, local classes and text blocks
* more examples and styles in the README
* known issue: the -cli.jar in this release is about 70MB, because the graalvm javascript engine was bundled by mistake; fixed in 1.0.8

# 1.0.3

## Updates

* reduce logging

# 1.0.2

## Updates

* escape string literals when generating dot output ( issue #2 )

# 1.0.1

## Updates

* bump log4j from 2.14.0 to 2.17.0

# 1.0.0

## Updates

* first release: converts java source code into graphviz diagrams
* diagrams can be annotated with specially-formatted comments, and styled with css style sheets
* command line interface
