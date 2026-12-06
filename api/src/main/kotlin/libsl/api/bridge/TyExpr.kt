package libsl.api.bridge

import libsl.api.Registry
import libsl.api.ast.FfiData
import libsl.api.ast.TyExpr
import libsl.api.ast.TyExprNode
import libsl.api.ast.ffiId
import libsl.native.FfiTyExprKind
import libsl.native.TyExprIntersection
import libsl.native.TyExprName
import libsl.native.TyExprPointer
import libsl.native.TyExprPrimitiveLit
import libsl.native.TyExprUnion
import libsl.native.TyExpr as FfiTyExpr

internal fun TyExprNode.toFfi(): FfiTyExpr = FfiTyExpr(
    ffiId,
    loc.toFfi(),
    value.toFfi()
)

internal fun TyExpr.toFfi(): FfiTyExprKind = when(this) {
    is TyExpr.Intersection -> FfiTyExprKind.Intersection(TyExprIntersection(
        lhs.ffiId,
        rhs.ffiId
    ))
    is TyExpr.Name -> FfiTyExprKind.Name(TyExprName(
        tyName.toFfi(),
        generics?.map { it.toFfi() }
    ))
    is TyExpr.Pointer -> FfiTyExprKind.Pointer(TyExprPointer(base.ffiId))
    is TyExpr.PrimitiveLit -> FfiTyExprKind.PrimitiveLit(TyExprPrimitiveLit(lit.toFfi()))
    is TyExpr.Union -> FfiTyExprKind.Union(TyExprUnion(
        lhs.ffiId,
        rhs.ffiId
    ))
}


internal fun FfiTyExpr.toDomain(registry: Registry): FfiData<TyExpr> = FfiData(
    kind.toDomain(registry),
    loc.toDomain(registry)
)

internal fun FfiTyExprKind.toDomain(registry: Registry): TyExpr = when(this) {
    FfiTyExprKind.Dummy -> TODO()
    is FfiTyExprKind.Intersection -> TyExpr.Intersection(
        registry.getTyExpr(expr.lhs),
        registry.getTyExpr(expr.rhs)
    )
    is FfiTyExprKind.Name -> TyExpr.Name(
        expr.tyName.toDomain(registry),
        expr.generics?.map { it.toDomain(registry) }
    )
    is FfiTyExprKind.Pointer -> TyExpr.Pointer(
        registry.getTyExpr(expr.base)
    )
    is FfiTyExprKind.PrimitiveLit -> TyExpr.PrimitiveLit(
        expr.lit.toDomain(registry)
    )
    is FfiTyExprKind.Union -> TyExpr.Union(
        registry.getTyExpr(expr.lhs),
        registry.getTyExpr(expr.rhs)
    )
}
