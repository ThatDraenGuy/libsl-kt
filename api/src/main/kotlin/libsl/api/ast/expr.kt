package libsl.api.ast

sealed interface Expr: ASTNodeValue {
    /**
     * A literal expression of a primitive type.
     */
    data class PrimitiveLit(val lit: libsl.api.ast.PrimitiveLit): Expr

    /**
     * An array literal expression.
     */
    data class ArrayLit(val elems: List<ExprNode>): Expr

    /**
     * A set literal expression.
     */
    data class SetLit(val elems: List<ExprNode>): Expr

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
    ): Expr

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
    ): Expr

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
    ): Expr

    /**
     * A name expression.
     */
    data class Name(
        /**
         * The variable name.
         */
        val name: libsl.api.ast.Name
    ): Expr

    /**
     * A previous-state value expression.
     */
    data class Prev(
        /**
         * The variable/element referred to by this expression.
         */
        val base: ExprNode
    ): Expr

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
    ): Expr

    /**
     * A pointer dereference expression.
     */
    data class Deref(
        /**
         * The base part of the expression (preceding the dot).
         */
        val base: ExprNode
    ): Expr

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
    ): Expr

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
    ): Expr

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
    ): Expr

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
    ): Expr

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
    ): Expr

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
    ): Expr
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
