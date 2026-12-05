package libsl.api.ast

sealed interface PrimitiveLit {
    data class Int(val lit: IntLit) : PrimitiveLit

    /**
     * A floating-point number literal.
     */
    data class Float(val lit: FloatLit) : PrimitiveLit


    /**
     * A string literal.
     */
    data class String(val lit: kotlin.String) : PrimitiveLit

    /**
     * A character literal.
     */
    data class Char(val lit: UInt) : PrimitiveLit

    /**
     * A boolean literal.
     */
    data class Bool(val lit: Boolean) : PrimitiveLit

    /**
     * The `null` literal.
     */
    object Null: PrimitiveLit
}


sealed interface FloatLit {

    /**
     * A float literal (suffix `f`).
     */
    data class F32(val num: Float) : FloatLit

    /**
     * A double literal (no suffix / suffix `d`).
     */
    data class F64(val num: Double) : FloatLit
}

sealed interface IntLit {

    /**
     * A signed byte literal (suffix `x`).
     */
    data class I8(val num: Byte): IntLit

    /**
     * An unsigned byte literal (suffix `ux`).
     */
    data class U8(val num: UByte): IntLit

    /**
     * A signed short integer literal (suffix `s`).
     */
    data class I16(val num: Short): IntLit

    /**
     * An unsigned short integer literal (suffix `us`).
     */
    data class U16(val num: UShort): IntLit

    /**
     * A signed integer literal (no suffix).
     */
    data class I32(val num: Int): IntLit

    /**
     * An unsigned integer literal (suffix `u`).
     */
    data class U32(val num: UInt): IntLit

    /**
     * A signed long integer literal (suffix `l`/`L`).
     */
    data class I64(val num: Long): IntLit

    /**
     * An unsigned long integer literal (suffix `uL`).
     */
    data class U64(val num: ULong): IntLit
}