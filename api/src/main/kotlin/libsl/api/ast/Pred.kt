package libsl.api.ast

import libsl.api.visitor.GenericVisitor
import libsl.api.visitor.TransformingVisitor

/**
 * An enumeration of all possible predicate kinds.
 */
sealed class Pred: RootNode<Pred>() {
    /**
     * A predicate block, representing a conjunction of predicates.
     */
    data class Block(
        /**
         * The sub-predicates this predicate is composed of.
         */
        val preds: List<PredNode>
    ): Pred() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = preds.asSequence()
    }

    /**
     * A predicate prefixed with a name.
     */
    data class Named(
        /**
         * The name assigned to this predicate.
         */
        val name: Name,

        /**
         * The predicate being named.
         */
        val pred: PredNode
    ): Pred() {
        init {
            attachNode(name) { this.copy(name = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(name, pred)
    }

    /**
     * A variable declaration.
     */
    data class Decl(
        val pred: DeclNode
    ): Pred() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(pred)
    }

    /**
     * A conditional predicate (representing an implication).
     */
    data class If(
        /**
         * The condition (the antecedent of the implication).
         */
        val cond: ExprNode,

        /**
         * The consequent of the implication, which determines the truth value of the predicate when the condition is true.
         */
        val thenBranch: PredNode,

        /**
         * The alternative, which determines the truth value of the predicate when the condition is
         * false.
         */
        val elseBranch: PredNode?
    ): Pred() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(cond, thenBranch) + elseBranch?.let(::sequenceOf).orEmpty()
    }

    /**
     * An expression predicate.
     */
    data class Expr(
        val pred: ExprNode
    ): Pred() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(pred)
    }
}