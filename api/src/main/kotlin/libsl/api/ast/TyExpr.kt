package libsl.api.ast

import libsl.api.visitor.GenericVisitor

sealed interface TyExpr: RootNode {
    /**
     * A literal expression of a primitive type.
     */
    data class PrimitiveLit(
        /**
         * The primitive literal comprising this type expression.
         */
        val lit: libsl.api.ast.PrimitiveLit
    ): TyExpr {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun children(): Sequence<Node> = sequenceOf(lit)
    }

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
    ): TyExpr {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun children(): Sequence<Node> = sequenceOf(tyName) + generics?.asSequence().orEmpty()
    }

    /**
     * A pointer type expression.
     */
    data class Pointer(
        /**
         * A base type the pointer refers to.
         */
        val base: TyExprNode
    ): TyExpr {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun children(): Sequence<Node> = sequenceOf(base)
    }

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
    ): TyExpr {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun children(): Sequence<Node> = sequenceOf(lhs, rhs)
    }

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
    ): TyExpr {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun children(): Sequence<Node> = sequenceOf(lhs, rhs)
    }
}
