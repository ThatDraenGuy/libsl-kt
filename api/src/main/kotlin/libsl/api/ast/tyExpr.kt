package libsl.api.ast

sealed interface TyExpr: ASTNodeValue {
    /**
     * A literal expression of a primitive type.
     */
    data class PrimitiveLit(
        /**
         * The primitive literal comprising this type expression.
         */
        val lit: libsl.api.ast.PrimitiveLit
    ): TyExpr

    /**
     * A type name expression.
     */
    data class Name(
        /**
         * The referred type's name.
         */
        val tyName: FullName,

        /**
         * A list of type arguments for the referred type.
         */
        val generics: List<TyArg>?
    ): TyExpr

    /**
     * A pointer type expression.
     */
    data class Pointer(
        /**
         * A base type the pointer refers to.
         */
        val base: TyExprNode
    ): TyExpr

    /**
     * An intersection type expression.
     */
    data class Intersection(
        /**
         * The left type expression.
         */
        val lhs: TyExprNode,

        /**
         * The right type expression.
         */
        val rhs: TyExprNode
    ): TyExpr

    /**
     * A union type expression.
     */
    data class Union(
        /**
         * The left type expression.
         */
        val lhs: TyExprNode,

        /**
         * The right type expression.
         */
        val rhs: TyExprNode
    ): TyExpr
}
