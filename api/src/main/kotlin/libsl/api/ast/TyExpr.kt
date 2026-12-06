package libsl.api.ast

import libsl.api.visitor.GenericVisitor
import libsl.api.visitor.TransformingVisitor

sealed class TyExpr: RootNode<TyExpr>() {
    /**
     * A literal expression of a primitive type.
     */
    data class PrimitiveLit(
        /**
         * The primitive literal comprising this type expression.
         */
        val lit: libsl.api.ast.PrimitiveLit
    ): TyExpr() {
        init {
            attachNode(lit) { this.copy(lit = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(lit)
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
    ): TyExpr() {
        init {
            attachNode(tyName) { this.copy(tyName = it) }
            attachNodeList(Name::generics) { this.copy(generics = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(tyName) + generics?.asSequence().orEmpty()
    }

    /**
     * A pointer type expression.
     */
    data class Pointer(
        /**
         * A base type the pointer refers to.
         */
        val base: TyExprNode
    ): TyExpr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(base)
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
    ): TyExpr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(lhs, rhs)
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
    ): TyExpr() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(lhs, rhs)
    }
}
