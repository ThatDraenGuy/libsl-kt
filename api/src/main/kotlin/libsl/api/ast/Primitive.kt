package libsl.api.ast

import libsl.api.visitor.GenericVisitor
import libsl.api.visitor.TransformingVisitor

sealed class PrimitiveLit: Node<PrimitiveLit>() {
    data class Int(val lit: IntLit) : PrimitiveLit() {
        init {
            attachNode(lit) { this.copy(lit = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(lit)
    }

    /**
     * A floating-point number literal.
     */
    data class Float(val lit: FloatLit) : PrimitiveLit() {
        init {
            attachNode(lit) { this.copy(lit = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(lit)
    }


    /**
     * A string literal.
     */
    data class String(val lit: kotlin.String) : PrimitiveLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * A character literal.
     */
    data class Char(val lit: UInt) : PrimitiveLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * A boolean literal.
     */
    data class Bool(val lit: Boolean) : PrimitiveLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * The `null` literal.
     */
    class Null: PrimitiveLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }
}


sealed class FloatLit: Node<FloatLit>() {

    /**
     * A float literal (suffix `f`).
     */
    data class F32(val num: Float): FloatLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * A double literal (no suffix / suffix `d`).
     */
    data class F64(val num: Double): FloatLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }
}

sealed class IntLit: Node<IntLit>() {

    /**
     * A signed byte literal (suffix `x`).
     */
    data class I8(val num: Byte): IntLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * An unsigned byte literal (suffix `ux`).
     */
    data class U8(val num: UByte): IntLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * A signed short integer literal (suffix `s`).
     */
    data class I16(val num: Short): IntLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * An unsigned short integer literal (suffix `us`).
     */
    data class U16(val num: UShort): IntLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * A signed integer literal (no suffix).
     */
    data class I32(val num: Int): IntLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * An unsigned integer literal (suffix `u`).
     */
    data class U32(val num: UInt): IntLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * A signed long integer literal (suffix `l`/`L`).
     */
    data class I64(val num: Long): IntLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * An unsigned long integer literal (suffix `uL`).
     */
    data class U64(val num: ULong): IntLit() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }
}