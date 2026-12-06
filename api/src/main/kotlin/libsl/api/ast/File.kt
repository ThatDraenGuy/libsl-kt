package libsl.api.ast

import libsl.api.visitor.GenericVisitor
import libsl.api.visitor.TransformingVisitor
import kotlin.sequences.orEmpty
import kotlin.sequences.plus


/**
 * A single LibSL file.
 */
data class File(
    /**
     * The LibSL header declaration.
     */
    val header: Header?,
    /**
     * The top-level declarations in the file.
     */
    val decls: List<DeclNode>
): RootNode<File>() {
    init {
        attachNode(header) { this.copy(header = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A) = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = header?.let(::sequenceOf).orEmpty() + decls.asSequence()
}


/**
 * A LibSL header declaration.
 */
data class Header (
    /**
     * The specified LibSL version.
     *
     * LibSL export requires this to be a valid LibSL string.
     */
    val libslVersion: String,

    /**
     * The name of the library described by this specification.
     *
     * LibSL export requires this to be a valid LibSL identifier.
     */
    val libraryName: String,

    /**
     * The version of the library described by this specification.
     *
     * LibSL export requires this to be a valid LibSL string.
     */
    val version: String?,

    /**
     * The language the library described by this specification is implemented in.
     *
     * LibSL export requires this to be a valid LibSL string.
     */
    val language: String?,

    /**
     * The URL to the library.
     *
     * LibSL export requires this to be a valid LibSL string. Otherwise, no requirements on URL
     * validity are imposed.
     */
    val url: String?,

    /**
     * The header's location in the source text.
     */
    val loc: Loc = Loc.Synthetic
): Node<Header>() {
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A) = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = emptySequence()
}