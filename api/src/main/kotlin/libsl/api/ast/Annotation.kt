package libsl.api.ast

import libsl.api.visitor.GenericVisitor
import libsl.api.visitor.TransformingVisitor

/**
 * An annotation use.
 */
data class Annotation(
    /**
     * The name of the annotation.
     */
    val name: Name,

    /**
     * A list of arguments to this annotation.
     */
    val args: List<AnnotationArg>
): RootNode<Annotation>() {
    init {
        attachNode(name) { this.copy(name = it) }
        attachNodeList(Annotation::args) { this.copy(args = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A) = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = sequenceOf(name) + args.asSequence()
}

/**
 * An annotation argument supplied at the point of an annotation's use.
 */
data class AnnotationArg (
    /**
     * The name of the parameter.
     */
    val name: Name?,

    /**
     * The argument expression.
     */
    val expr: ExprNode
): Node<AnnotationArg>() {
    init {
        attachNode(name) { this.copy(name = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = name?.let(::sequenceOf).orEmpty() + sequenceOf(expr)
}