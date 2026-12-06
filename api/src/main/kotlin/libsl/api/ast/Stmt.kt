package libsl.api.ast

import libsl.api.visitor.GenericVisitor
import libsl.api.visitor.TransformingVisitor

/**
 * An enumeration of all possible statement kinds.
 */
sealed class Stmt: RootNode<Stmt>(){
    /**
     * A variable declaration.
     */
    data class Decl(
        val stmt: DeclNode
    ): Stmt() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(stmt)
    }

    /**
     * A conditional statement.
     */
    data class If(
        /**
         * The if statement's condition.
         */
        val cond: ExprNode,

        /**
         * A sequence of statements evaluated when the condition is true.
         */
        val thenBranch: List<StmtNode>,

        /**
         * A sequence of statements evaluated when the condition is false.
         */
        val elseBranch: List<StmtNode>
    ): Stmt() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(cond) + thenBranch.asSequence() + elseBranch.asSequence()
    }

    /**
     * A variable assignment statement.
     */
    data class Assign(
        /**
         * The place this statement assigns to. Either of:
         * - [`Expr.Name`]
         * - [`Expr.Field`]
         * - [`Expr.Index`]
         */
        val lhs: ExprNode,

        /**
         * An optional in-place update operator.
         */
        val inPlaceOp: InPlaceOp?,

        /**
         * The expression assigned to the place.
         */
        val rhs: ExprNode
    ): Stmt() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(lhs, rhs)
    }

    /**
     * A state transition cancellation statement.
     */
    class Cancel: Stmt() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * An expression statement.
     */
    data class Expr(
        val stmt: ExprNode
    ): Stmt() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(stmt)
    }
}

/**
 * An in-place update operator.
 */

enum class InPlaceOp {

    /**
     * Addition.
     */
    ADD,
    /**
     * Subtraction.
     */
    SUB,
    /**
     * Multiplication.
     */
    MUL,
    /**
     * Division.
     */
    DIV,
    /**
     * Modulus.
     */
    MOD,
    /**
     * Bitwise and.
     */
    BIT_AND,
    /**
     * Bitwise or.
     */
    BIT_OR,
    /**
     * Bitwise xor.
     */
    BIT_XOR,
    /**
     * Arithmetic (signed) left shift.
     */
    SAL,
    /**
     * Arithmetic (signed) right shift.
     */
    SAR
}
