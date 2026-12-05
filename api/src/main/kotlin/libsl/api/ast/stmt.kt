package libsl.api.ast

/**
 * An enumeration of all possible statement kinds.
 */
sealed interface Stmt: ASTNodeValue {
    /**
     * A variable declaration.
     */
    data class Decl(
        val stmt: DeclNode
    ): Stmt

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
    ): Stmt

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
    ): Stmt

    /**
     * A state transition cancellation statement.
     */
    object Cancel: Stmt

    /**
     * An expression statement.
     */
    data class Expr(
        val stmt: ExprNode
    ): Stmt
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
