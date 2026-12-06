package libsl.api.ast

import libsl.api.visitor.GenericVisitor
import libsl.api.visitor.TransformingVisitor

sealed class Expr: RootNode<Expr>() {
    /**
     * A literal expression of a primitive type.
     */
    data class PrimitiveLit(val lit: libsl.api.ast.PrimitiveLit): Expr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(lit)
    }

    /**
     * An array literal expression.
     */
    data class ArrayLit(val elems: List<ExprNode>): Expr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = elems.asSequence()
    }

    /**
     * A set literal expression.
     */
    data class SetLit(val elems: List<ExprNode>): Expr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = elems.asSequence()
    }

    /**
     * A procedure call expression.
     */
    data class ProcCall(
        /**
         * The receiver expression.
         */
        val receiver: ExprNode?,

        /**
         * The procedure called in this expression.
         */
        val name: libsl.api.ast.Name,

        /**
         * A list of type arguments for the callee.
         */
        val generics: List<TyArg>?,

        /**
         * A list of arguments to the procedure call.
         */
        val args: List<ExprNode>
    ): Expr() {
        init {
            attachNode(name) { this.copy(name = it) }
            attachNodeList(ProcCall::generics) { this.copy(generics = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = receiver?.let(::sequenceOf).orEmpty() +
                sequenceOf(name) +
                generics?.asSequence().orEmpty() +
                args.asSequence()
    }

    /**
     * An action invocation expression.
     */
    data class ActionCall(
        /**
         * The action invoked in this expression.
         */
        val name: libsl.api.ast.Name,

        /**
         * A list of type arguments for the action.
         */
        val generics: List<TyArg>?,

        /**
         * A list of arguments to the action invocation.
         */
        val args: List<ExprNode>
    ): Expr() {
        init {
            attachNode(name) { this.copy(name = it) }
            attachNodeList(ActionCall::generics) { this.copy(generics = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(name) +
                generics?.asSequence().orEmpty() +
                args.asSequence()
    }

    /**
     * An automaton instantiation expression.
     */
    data class Instantiate(
        /**
         * The name of an automaton.
         */
        val name: FullName,

        /**
         * A list of type arguments for the automaton.
         */
        val generics: List<TyArg>?,

        /**
         * A list of arguments to the automaton's constructor.
         */
        val args: List<ConstructorArg>
    ): Expr() {
        init {
            attachNode(name) { this.copy(name = it) }
            attachNodeList(Instantiate::generics) { this.copy(generics = it) }
            attachNodeList(Instantiate::args) { this.copy(args = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(name) +
                generics?.asSequence().orEmpty() +
                args.asSequence()
    }

    /**
     * A name expression.
     */
    data class Name(
        /**
         * The variable name.
         */
        val name: libsl.api.ast.Name
    ): Expr() {
        init {
            attachNode(name) { this.copy(name = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(name)
    }

    /**
     * A previous-state value expression.
     */
    data class Prev(
        /**
         * The variable/element referred to by this expression.
         */
        val base: ExprNode
    ): Expr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(base)
    }

    /**
     * A field access expression.
     */
    data class Field(
        /**
         * The base part of the expression (preceding the dot).
         */
        val base: ExprNode,

        /**
         * The name of the field.
         */
        val `field`: libsl.api.ast.Name
    ): Expr() {
        init {
            attachNode(field) { this.copy(field = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(base, field)
    }

    /**
     * A pointer dereference expression.
     */
    data class Deref(
        /**
         * The base part of the expression (preceding the dot).
         */
        val base: ExprNode
    ): Expr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(base)
    }

    /**
     * An index access expression.
     */
    data class Index(
        /**
         * The base part of the expression (preceding the brackets).
         */
        val base: ExprNode,

        /**
         * The index expression.
         */
        val index: ExprNode
    ): Expr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(base, index)
    }

    /**
     * A `has`-concept expression.
     */
    data class HasConcept(
        /**
         * An expression being tested.
         */
        val scrutinee: ExprNode,

        /**
         * Whether to invert the expectation (testing that the scrutinee does *not* have the concept).
         */
        val negate: Boolean,

        /**
         * A concept the scrutinee is tested for.
         */
        val concept: libsl.api.ast.Name
    ): Expr() {
        init {
            attachNode(concept) { this.copy(concept = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(scrutinee, concept)
    }

    /**
     * A cast expression.
     */
    data class Cast(
        /**
         * The expression being cast.
         */
        val expr: ExprNode,

        /**
         * A type the expression is cast to.
         */
        val tyExpr: TyExprNode
    ): Expr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(expr, tyExpr)
    }

    /**
     * A type comparison expression.
     */
    data class TyCompare(
        /**
         * The expression whose type is tested for.
         */
        val expr: ExprNode,

        /**
         * Whether to invert the expectation (testing that the expression does *not* have the type).
         */
        val negate: Boolean,

        /**
         * An expected expression type.
         */
        val tyExpr: TyExprNode
    ): Expr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(expr, tyExpr)
    }

    /**
     * A unary arithmetic/logical expression.
     */
    data class Unary(
        /**
         * A unary operator.
         */
        val op: UnOp,

        /**
         * The operand of the unary operator.
         */
        val expr: ExprNode
    ): Expr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(expr)
    }

    /**
     * A binary arithmetic/logical expression.
     */
    data class Binary(
        /**
         * The left operand of the operator.
         */
        val lhs: ExprNode,

        /**
         * A binary operator.
         */
        val op: BinOp,

        /**
         * The right operand of the operator.
         */
        val rhs: ExprNode
    ): Expr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(lhs, rhs)
    }
}

/**
 * An enumeration of all binary operators that can be used in [`ExprBinary`].
 */

enum class BinOp {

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
     * Addition.
     */
    ADD,
    /**
     * Subtraction.
     */
    SUB,
    /**
     * Arithmetic (signed) left shift.
     */
    SAL,
    /**
     * Arithmetic (signed) right shift.
     */
    SAR,
    /**
     * Logical (unsigned) left shift.
     */
    SHL,
    /**
     * Logical (unsigned) right shift.
     */
    SHR,
    /**
     * Bitwise or.
     */
    BIT_OR,
    /**
     * Bitwise xor.
     */
    BIT_XOR,
    /**
     * Bitwise and.
     */
    BIT_AND,
    /**
     * Less than.
     */
    LT,
    /**
     * Less than or equal to.
     */
    LE,
    /**
     * Greater than.
     */
    GT,
    /**
     * Greater than or equal to.
     */
    GE,
    /**
     * Equals.
     */
    EQ,
    /**
     * Not equals.
     */
    NE,
    /**
     * Member of.
     */
    IN,
    /**
     * Not member of.
     */
    NOT_IN,
    /**
     * Logical or.
     */
    OR,
    /**
     * Logical and.
     */
    AND
}

/**
 * An enumeration of all unary operators that can be used in [`ExprUnary`].
 */
enum class UnOp {

    /**
     * Unary plus.
     */
    PLUS,
    /**
     * Negation (unary minus).
     */
    NEG,
    /**
     * Bitwise negation.
     */
    BIT_NOT,
    /**
     * Logical negation.
     */
    NOT
}
