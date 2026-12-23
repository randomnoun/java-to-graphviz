package com.randomnoun.build.javaToGraphviz.astToDag;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.randomnoun.build.javaToGraphviz.dag.DagNode;
import com.randomnoun.build.javaToGraphviz.dag.ExitEdge;

// a lexical scope corresponds to some boundary in the AST that we want to demarcate somehow.
// Scopes can be nested; a nested scope may inherit a subset of the parent scope's fields depending 
// on the type of scope.
public class LexicalScope {

    // a collection of edges from 'break' statements
    // these are always forward edges
    List<ExitEdge> breakEdges;

    // within this scope, the node that a 'continue' will continue to
    // an edge to a continueNode is always a back edge
    DagNode continueNode;
    // in a 'do' statement, continues jump forward, so we collect them instead
    // (forwardContinue = true)
    boolean continueForward = false;
    List<ExitEdge> continueEdges;
    
    // a collection of edges from 'return' statements
    // these are always forward edges
    List<ExitEdge> returnEdges;


    // a collection of edges from 'throw' statements
    // if we can get the exception type hierarchy out of this thing then
    // we could channel them into the right subgraph
    // these are always forward edges
    List<ExitEdge> throwEdges;

    // a collection of edges from 'yield' statements within a switch expression
    // these are always forward edges. This is null outside of switch expressions.
    List<ExitEdge> yieldEdges;

    // break/continue targets
    Map<String, LexicalScope> labeledScopes;
    
    
    // new method scope
    public LexicalScope() {
        breakEdges = new ArrayList<ExitEdge>();
        continueNode = null;
        continueForward = false;        
        returnEdges = new ArrayList<ExitEdge>();
        throwEdges = new ArrayList<ExitEdge>();
        yieldEdges = null;
        
        // I'm assuming the same label name can never be nested within a method
        // suppose it could if you had anonymous classes in this thing. yeesh. anonymous classes.
        // let's ignore that for now.
        labeledScopes = new HashMap<String, LexicalScope>();
    }
    
    // new lambda scope
    public LexicalScope newLambdaScope() {
        // pretty sure everything's contained in the lambda, control-flow wise
        LexicalScope next = new LexicalScope();
        next.breakEdges = new ArrayList<ExitEdge>();
        next.continueNode = null;
        next.continueForward = false;
        next.returnEdges = new ArrayList<ExitEdge>();
        next.throwEdges = new ArrayList<ExitEdge>();
        next.yieldEdges = null; // a yield can't cross a lambda boundary
        next.labeledScopes = new HashMap<String, LexicalScope>();
        return next;
    }
    
    // scope that bounds statements that can break/continue
    // e.g. for, while
    // the 'while' is labelled, but we continue to the expression in the while
    public LexicalScope newBreakContinueScope(DagNode labelledNode, DagNode continueNode) {
        LexicalScope next = new LexicalScope();
        next.breakEdges = new ArrayList<>();
        next.continueNode = continueNode;
        next.continueForward = false;
        next.returnEdges = this.returnEdges;
        next.throwEdges = this.throwEdges;
        next.yieldEdges = this.yieldEdges;
        next.labeledScopes = this.labeledScopes;
        
        // if this DagNode is labelled, add this scope to the labeledScopes map
        // @TODO remove these from the scope when the scope closes. If that's the right verb. wraps up.
        // @TODO maybe add these to the scope as we reach them in the Edger class
        if (labelledNode.javaLabel != null) {
            labeledScopes.put(labelledNode.javaLabel, next);
        }
        return next;
    }

    // scope that bounds statements that can break/continue, but where the continue is a forward edge
    // e.g. do
    public LexicalScope newBreakContinueScope(DagNode labelledNode) {
        LexicalScope next = new LexicalScope();
        next.breakEdges = new ArrayList<>();
        next.continueNode = null;
        next.continueForward = true;
        next.continueEdges = new ArrayList<>();
        next.returnEdges = this.returnEdges;
        next.throwEdges = this.throwEdges;
        next.yieldEdges = this.yieldEdges;
        next.labeledScopes = this.labeledScopes;
        
        // if this DagNode is labelled, add this scope to the labeledScopes map
        // @TODO remove these from the scope when the scope closes. If that's the right verb. wraps up.
        // @TODO maybe add these to the scope as we reach them in the Edger class
        if (labelledNode.javaLabel != null) {
            labeledScopes.put(labelledNode.javaLabel, next);
        }
        return next;
    }

    
    // scope that bounds statements that can break
    // e.g. case within a switch
    public LexicalScope newBreakScope() {
        LexicalScope next = new LexicalScope();
        next.breakEdges = new ArrayList<>();
        next.continueNode = this.continueNode;
        next.continueForward = this.continueForward;
        next.continueEdges = this.continueEdges;
        next.returnEdges = this.returnEdges;
        next.throwEdges = this.throwEdges;
        next.yieldEdges = this.yieldEdges;
        next.labeledScopes = this.labeledScopes;
        return next;
    }
    
    // scope that bounds a labelled statement that isn't a loop or a switch case e.g. a labelled block.
    // Only 'break label' statements are directed to this scope (they can't be 'continue'd to); 
    // everything else in the labelled statement continues to be handled by the enclosing scopes.
    // The returned scope is registered under the label, and its breakEdges are the edges that leave 
    // the labelled statement early.
    public LexicalScope newLabeledScope(String label) {
        LexicalScope next = newBreakScope();
        labeledScopes.put(label, next);
        return next;
    }

    // scope that bounds the body of a switch expression
    // 'yield' statements are collected in this scope's yieldEdges, and are the way out of the switch expression
    // (along with the exit edges of any rule-style cases). Break, continue and return can't leave 
    // a switch expression, but exceptions can.
    public LexicalScope newSwitchExpressionScope() {
        LexicalScope next = new LexicalScope();
        next.breakEdges = new ArrayList<>();
        next.continueNode = null;
        next.continueForward = false;
        next.returnEdges = new ArrayList<>();
        next.throwEdges = this.throwEdges;
        next.yieldEdges = new ArrayList<>();
        next.labeledScopes = new HashMap<String, LexicalScope>();
        return next;
    }

    // scope that bounds statements that can throw
    // return edges are also captured here so they can get routed into the finally
    public LexicalScope newThrowScope() {
        LexicalScope next = new LexicalScope();
        next.breakEdges = this.breakEdges;
        next.continueNode = this.continueNode;
        next.continueForward = this.continueForward;
        next.continueEdges = this.continueEdges;
        next.returnEdges = new ArrayList<>();
        next.throwEdges = new ArrayList<>();
        next.yieldEdges = this.yieldEdges;
        next.labeledScopes = this.labeledScopes;
        return next;
    }

    // new class, interface, inner class/interface, or anonymous class
    public LexicalScope newTypeScope() {
        // pretty sure everything's contained in the lambda, control-flow wise
        LexicalScope next = new LexicalScope();
        next.breakEdges = new ArrayList<ExitEdge>();
        next.continueNode = null;
        next.continueForward = false;
        next.returnEdges = new ArrayList<ExitEdge>();
        next.throwEdges = new ArrayList<ExitEdge>();
        next.labeledScopes = new HashMap<String, LexicalScope>();
        return next;
   }

    
    
    
    // scope for user-defined subgraphs, does not affect nodes and edges.
    // going to allow these around most grouping nodes, although I was hoping to do that when we apply CSS rules
    // which won't be possible if I'm doing this within blocks as well.
    // OK so maybe I allow subgraphs to be defined both within comments (constructed when the Dag is being constructed)
    // or via classes (constructed when the styles are being applied)
    // easy peasy.
    // am I going to allow unbalanced subgraphs ( subgraph boundaries that don't line up with AST boundaries ) ? probably not.
    /* OK so user-defined subgraphs don't create a scope
    public LexicalScope newSubgraphScope() {
        LexicalScope next = new LexicalScope();
        next.breakEdges = this.breakEdges;
        next.continueNode = this.continueNode;
        next.returnEdges = this.returnEdges;
        next.throwEdges = this.throwEdges;
        next.labeledScopes = this.labeledScopes;
        return next;
    }
    */
    

}