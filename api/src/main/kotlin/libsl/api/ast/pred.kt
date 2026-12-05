package libsl.api.ast

/**
 * An enumeration of all possible predicate kinds.
 */
sealed interface Pred: ASTNodeValue {
    /**
     * A predicate block, representing a conjunction of predicates.
     */
    data class Block(
        /**
         * The sub-predicates this predicate is composed of.
         */
        val preds: List<PredNode>
    ): Pred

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
    ): Pred

    /**
     * A variable declaration.
     */
    data class Decl(
        val pred: DeclNode
    ): Pred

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
    ): Pred

    /**
     * An expression predicate.
     */
    data class Expr(
        val pred: ExprNode
    ): Pred
}