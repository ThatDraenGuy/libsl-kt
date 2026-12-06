package libsl.api.ast

import libsl.api.visitor.GenericVisitor
import libsl.api.visitor.TransformingVisitor

/**
 * A location in a source file.
 */
sealed interface Loc {
    /**
     * No location information available, for example for synthesized constructs.
     */
    object Synthetic: Loc {
        override fun toString(): String {
            return "Synthetic"
        }
    }

    /**
     * The location corresponds to a span in the source file.
     * Cannot be constructed by library user and is only returned by parser for constructs actually defined in a file
     */
    @ConsistentCopyVisibility
    data class LocSpan internal constructor(val span: Span): Loc
}


/**
 * A contiguous range of bytes in a source file.
 */
data class Span (
    /**
     * The starting byte's offset.
     */
    val start: ULong,

    /**
     * A length of the span in bytes.
     */
    val len: ULong,

    /**
     * A file identifier.
     */
    val file: FileNode,

    /**
     * A line number, counted from 1.
     */
    val line: ULong?,

    /**
     * A column number, counted from 1.
     */
    val col: ULong?
)

/**
 * A type argument for a generic type's type parameter.
 */
sealed class TyArg: Node<TyArg>() {

    /**
     * An arbitrary type expression.
     */
    data class TyExpr(val variance: Variance?, val tyExpr: TyExprNode): TyArg() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(tyExpr)
    }

    /**
     * A type wildcard, useful in situations where the exact type for the parameter is not
     * required.
     */
    data class Wildcard(val loc: Loc) : TyArg() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }
}

/**
 * An enumeration of possible variance specifications.
 */
enum class Variance {

    /**
     * Covariant: `U <: V` implies `T[U] <: T[V]`.
     *
     * Corresponds to TypeScript's `out` variance specifier.
     */
    COVARIANT,
    /**
     * Contravariant: `U <: V` implies `T[U] >: T[V]`.
     *
     * Corresponds to TypeScript's `in` variance specifier.
     */
    CONTRAVARIANT,
    /**
     * Invariant: a subtype relation between `U` and `V` does not imply anything about the subtype
     * relation between `T[U]` and `T[V]`.
     *
     * Corresponds to TypeScript's `in out` variance specifier.
     */
    INVARIANT
}

/**
 * An argument for an automaton instantiation expression.
 */
sealed class ConstructorArg: Node<ConstructorArg>() {

    /**
     * An automaton state assignment.
     */
    data class State(
        val name: Name,
        val loc: Loc = Loc.Synthetic
    ): ConstructorArg() {
        init {
            attachNode(name, { this.copy(name = it) })
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(name)
    }

    /**
     * A value for a constructor variable.
     */
    data class Var(
        val name: Name,
        val expr: ExprNode,
        val loc: Loc = Loc.Synthetic
    ): ConstructorArg() {
        init {
            attachNode(name, { this.copy(name = it) })
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(name, expr)
    }
}

/**
 * A type parameter (generic) declaration.
 */
data class Generic (
    /**
     * An explicit variance specification, if any.
     */
    val variance: Variance?,

    /**
     * The name of the type parameter.
     */
    val name: Name
): Node<Generic>() {
    init {
        attachNode(name) { this.copy(name = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = sequenceOf(name)
}

/**
 * A name in the source file paired with its location information.
 */
data class Name (
    /**
     * The name string.
     *
     * For LibSL export, must be a valid LibSL identifier.
     */
    val name: String,

    /**
     * The name's location in the source text.
     */
    val loc: Loc = Loc.Synthetic
): Node<Name>() {
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = emptySequence()
}

/**
 * A full name to an entity, consisting of several components separated with a period.
 */
data class FullName (
    /**
     * A list of the name's components.
     *
     * Each component is a single identifier in the period-separated sequence.
     */
    val components: List<Name>,

    /**
     * The name's location in the source text.
     */
    val loc: Loc = Loc.Synthetic
): Node<FullName>() {
    init {
        attachNodeList(FullName::components) { this.copy(components = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = components.asSequence()
}
