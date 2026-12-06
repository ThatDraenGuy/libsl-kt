package libsl.api.bridge

import libsl.api.Registry
import libsl.api.ast.BinOp
import libsl.api.ast.Expr
import libsl.api.ast.ExprNode
import libsl.api.ast.FfiData
import libsl.api.ast.UnOp
import libsl.api.ast.ffiId
import libsl.native.ExprActionCall
import libsl.native.ExprArrayLit
import libsl.native.ExprBinary
import libsl.native.ExprCast
import libsl.native.ExprDeref
import libsl.native.ExprField
import libsl.native.ExprHasConcept
import libsl.native.ExprIndex
import libsl.native.ExprInstantiate
import libsl.native.ExprName
import libsl.native.ExprPrev
import libsl.native.ExprPrimitiveLit
import libsl.native.ExprProcCall
import libsl.native.ExprSetLit
import libsl.native.ExprTyCompare
import libsl.native.ExprUnary
import libsl.native.FfiExprKind
import libsl.native.BinOp as FfiBinOp
import libsl.native.Expr as FfiExpr
import libsl.native.UnOp as FfiUnOp


internal fun ExprNode.toFfi(): FfiExpr = FfiExpr(
    ffiId,
    loc.toFfi(),
    value.toFfi()
)

internal fun Expr.toFfi(): FfiExprKind = when(this) {
    is Expr.ActionCall -> FfiExprKind.ActionCall(ExprActionCall(
        name.toFfi(),
        generics?.map { it.toFfi() },
        args.map { it.ffiId }
    ))
    is Expr.ArrayLit -> FfiExprKind.ArrayLit(ExprArrayLit(
        elems.map { it.ffiId }
    ))
    is Expr.Binary -> FfiExprKind.Binary(ExprBinary(
        lhs.ffiId,
        op.toFfi(),
        rhs.ffiId
    ))
    is Expr.Cast -> FfiExprKind.Cast(ExprCast(
        expr.ffiId,
        tyExpr.ffiId
    ))
    is Expr.Deref -> FfiExprKind.Deref(ExprDeref(
        base.ffiId
    ))
    is Expr.Field -> FfiExprKind.Field(ExprField(
        base.ffiId,
        field.toFfi()
    ))
    is Expr.HasConcept -> FfiExprKind.HasConcept(ExprHasConcept(
        scrutinee.ffiId,
        negate,
        concept.toFfi()
    ))
    is Expr.Index -> FfiExprKind.Index(ExprIndex(
        base.ffiId,
        index.ffiId
    ))
    is Expr.Instantiate -> FfiExprKind.Instantiate(ExprInstantiate(
        name.toFfi(),
        generics?.map { it.toFfi() },
        args.map { it.toFfi() }
    ))
    is Expr.Name -> FfiExprKind.Name(ExprName(
        name.toFfi()
    ))
    is Expr.Prev -> FfiExprKind.Prev(ExprPrev(
        base.ffiId
    ))
    is Expr.PrimitiveLit -> FfiExprKind.PrimitiveLit(ExprPrimitiveLit(
        lit.toFfi()
    ))
    is Expr.ProcCall -> FfiExprKind.ProcCall(ExprProcCall(
        receiver?.ffiId,
        name.toFfi(),
        generics?.map { it.toFfi() },
        args.map { it.ffiId }
    ))
    is Expr.SetLit -> FfiExprKind.SetLit(ExprSetLit(
        elems.map { it.ffiId }
    ))
    is Expr.TyCompare -> FfiExprKind.TyCompare(ExprTyCompare(
        expr.ffiId,
        negate,
        tyExpr.ffiId
    ))
    is Expr.Unary -> FfiExprKind.Unary(ExprUnary(
        op.toFfi(),
        expr.ffiId
    ))
}

internal fun BinOp.toFfi(): FfiBinOp = when(this) {
    BinOp.MUL -> FfiBinOp.MUL
    BinOp.DIV -> FfiBinOp.DIV
    BinOp.MOD -> FfiBinOp.MOD
    BinOp.ADD -> FfiBinOp.ADD
    BinOp.SUB -> FfiBinOp.SUB
    BinOp.SAL -> FfiBinOp.SAL
    BinOp.SAR -> FfiBinOp.SAR
    BinOp.SHL -> FfiBinOp.SHL
    BinOp.SHR -> FfiBinOp.SHR
    BinOp.BIT_OR -> FfiBinOp.BIT_OR
    BinOp.BIT_XOR -> FfiBinOp.BIT_XOR
    BinOp.BIT_AND -> FfiBinOp.BIT_AND
    BinOp.LT -> FfiBinOp.LT
    BinOp.LE -> FfiBinOp.LE
    BinOp.GT -> FfiBinOp.GT
    BinOp.GE -> FfiBinOp.GE
    BinOp.EQ -> FfiBinOp.EQ
    BinOp.NE -> FfiBinOp.NE
    BinOp.IN -> FfiBinOp.IN
    BinOp.NOT_IN -> FfiBinOp.NOT_IN
    BinOp.OR -> FfiBinOp.OR
    BinOp.AND -> FfiBinOp.AND
}

internal fun UnOp.toFfi(): FfiUnOp = when(this) {
    UnOp.PLUS -> FfiUnOp.PLUS
    UnOp.NEG -> FfiUnOp.NEG
    UnOp.BIT_NOT -> FfiUnOp.BIT_NOT
    UnOp.NOT -> FfiUnOp.NOT
}



internal fun FfiExpr.toDomain(registry: Registry): FfiData<Expr> = FfiData(
    kind.toDomain(registry),
    loc.toDomain(registry)
)

internal fun FfiExprKind.toDomain(registry: Registry): Expr = when(this) {
    is FfiExprKind.ActionCall -> Expr.ActionCall(
        expr.name.toDomain(registry),
        expr.generics?.map { it.toDomain(registry) },
        expr.args.map { registry.getExpr(it) }
    )
    is FfiExprKind.ArrayLit -> Expr.ArrayLit(
        expr.elems.map { registry.getExpr(it) }
    )
    is FfiExprKind.Binary -> Expr.Binary(
        registry.getExpr(expr.lhs),
        expr.op.toDomain(registry),
        registry.getExpr(expr.rhs)
    )
    is FfiExprKind.Cast -> Expr.Cast(
        registry.getExpr(expr.expr),
        registry.getTyExpr(expr.tyExpr)
    )
    is FfiExprKind.Deref -> Expr.Deref(
        registry.getExpr(expr.base)
    )
    FfiExprKind.Dummy -> TODO()
    is FfiExprKind.Field -> Expr.Field(
        registry.getExpr(expr.base),
        expr.field.toDomain(registry)
    )
    is FfiExprKind.HasConcept -> Expr.HasConcept(
        registry.getExpr(expr.scrutinee),
        expr.negate,
        expr.concept.toDomain(registry)
    )
    is FfiExprKind.Index -> Expr.Index(
        registry.getExpr(expr.base),
        registry.getExpr(expr.index)
    )
    is FfiExprKind.Instantiate -> Expr.Instantiate(
        expr.name.toDomain(registry),
        expr.generics?.map { it.toDomain(registry) },
        expr.args.map { it.toDomain(registry) }
    )
    is FfiExprKind.Name -> Expr.Name(
        expr.name.toDomain(registry)
    )
    is FfiExprKind.Prev -> Expr.Prev(
        registry.getExpr(expr.base)
    )
    is FfiExprKind.PrimitiveLit -> Expr.PrimitiveLit(
        expr.lit.toDomain(registry)
    )
    is FfiExprKind.ProcCall -> Expr.ProcCall(
        expr.recv?.let { registry.getExpr(it) },
        expr.name.toDomain(registry),
        expr.generics?.map { it.toDomain(registry) },
        expr.args.map { registry.getExpr(it) }
    )
    is FfiExprKind.SetLit -> Expr.SetLit(
        expr.elems.map { registry.getExpr(it) }
    )
    is FfiExprKind.TyCompare -> Expr.TyCompare(
        registry.getExpr(expr.expr),
        expr.negate,
        registry.getTyExpr(expr.tyExpr)
    )
    is FfiExprKind.Unary -> Expr.Unary(
        expr.op.toDomain(registry),
        registry.getExpr(expr.expr)
    )
}

internal fun FfiBinOp.toDomain(registry: Registry): BinOp = when(this) {
    FfiBinOp.MUL -> BinOp.MUL
    FfiBinOp.DIV -> BinOp.DIV
    FfiBinOp.MOD -> BinOp.MOD
    FfiBinOp.ADD -> BinOp.ADD
    FfiBinOp.SUB -> BinOp.SUB
    FfiBinOp.SAL -> BinOp.SAL
    FfiBinOp.SAR -> BinOp.SAR
    FfiBinOp.SHL -> BinOp.SHL
    FfiBinOp.SHR -> BinOp.SHR
    FfiBinOp.BIT_OR -> BinOp.BIT_OR
    FfiBinOp.BIT_XOR -> BinOp.BIT_XOR
    FfiBinOp.BIT_AND -> BinOp.BIT_AND
    FfiBinOp.LT -> BinOp.LT
    FfiBinOp.LE -> BinOp.LE
    FfiBinOp.GT -> BinOp.GT
    FfiBinOp.GE -> BinOp.GE
    FfiBinOp.EQ -> BinOp.EQ
    FfiBinOp.NE -> BinOp.NE
    FfiBinOp.IN -> BinOp.IN
    FfiBinOp.NOT_IN -> BinOp.NOT_IN
    FfiBinOp.OR -> BinOp.OR
    FfiBinOp.AND -> BinOp.AND
}

internal fun FfiUnOp.toDomain(registry: Registry): UnOp = when(this) {
    FfiUnOp.PLUS -> UnOp.PLUS
    FfiUnOp.NEG -> UnOp.NEG
    FfiUnOp.BIT_NOT -> UnOp.BIT_NOT
    FfiUnOp.NOT -> UnOp.NOT
}
