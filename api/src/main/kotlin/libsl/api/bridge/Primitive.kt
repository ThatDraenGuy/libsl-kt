package libsl.api.bridge

import libsl.api.Registry
import libsl.api.ast.FloatLit
import libsl.api.ast.IntLit
import libsl.api.ast.PrimitiveLit
import libsl.native.FfiFloatLit
import libsl.native.FfiIntLit
import libsl.native.FfiPrimitiveLit

internal fun PrimitiveLit.toFfi(): FfiPrimitiveLit = when(this) {
    is PrimitiveLit.Bool -> FfiPrimitiveLit.Bool(lit)
    is PrimitiveLit.Char -> FfiPrimitiveLit.Char(lit)
    is PrimitiveLit.Float -> FfiPrimitiveLit.Float(lit.toFfi())
    is PrimitiveLit.Int -> FfiPrimitiveLit.Int(lit.toFfi())
    is PrimitiveLit.Null -> FfiPrimitiveLit.Null
    is PrimitiveLit.String -> FfiPrimitiveLit.String(lit)
}

internal fun IntLit.toFfi(): FfiIntLit = when(this) {
    is IntLit.I16 -> FfiIntLit.I16(num)
    is IntLit.I32 -> FfiIntLit.I32(num)
    is IntLit.I64 -> FfiIntLit.I64(num)
    is IntLit.I8 -> FfiIntLit.I8(num)
    is IntLit.U16 -> FfiIntLit.U16(num)
    is IntLit.U32 -> FfiIntLit.U32(num)
    is IntLit.U64 -> FfiIntLit.U64(num)
    is IntLit.U8 -> FfiIntLit.U8(num)
}

internal fun FloatLit.toFfi(): FfiFloatLit = when(this) {
    is FloatLit.F32 -> FfiFloatLit.F32(num)
    is FloatLit.F64 -> FfiFloatLit.F64(num)
}



internal fun FfiPrimitiveLit.toDomain(registry: Registry): PrimitiveLit = when(this) {
    is FfiPrimitiveLit.Bool -> PrimitiveLit.Bool(lit)
    is FfiPrimitiveLit.Char -> PrimitiveLit.Char(lit)
    is FfiPrimitiveLit.Float -> PrimitiveLit.Float(lit.toDomain(registry))
    is FfiPrimitiveLit.Int -> PrimitiveLit.Int(lit.toDomain(registry))
    FfiPrimitiveLit.Null -> PrimitiveLit.Null()
    is FfiPrimitiveLit.String -> PrimitiveLit.String(lit)
}

internal fun FfiIntLit.toDomain(registry: Registry): IntLit = when(this) {
    is FfiIntLit.I16 -> IntLit.I16(num)
    is FfiIntLit.I32 -> IntLit.I32(num)
    is FfiIntLit.I64 -> IntLit.I64(num)
    is FfiIntLit.I8 -> IntLit.I8(num)
    is FfiIntLit.U16 -> IntLit.U16(num)
    is FfiIntLit.U32 -> IntLit.U32(num)
    is FfiIntLit.U64 -> IntLit.U64(num)
    is FfiIntLit.U8 -> IntLit.U8(num)
}

internal fun FfiFloatLit.toDomain(registry: Registry): FloatLit = when(this) {
    is FfiFloatLit.F32 -> FloatLit.F32(num)
    is FfiFloatLit.F64 -> FloatLit.F64(num)
}
