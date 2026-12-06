package libsl.api.bridge

import libsl.api.Registry
import libsl.api.ast.FfiData
import libsl.api.ast.Pred
import libsl.api.ast.PredNode
import libsl.api.ast.ffiId
import libsl.native.FfiPredKind
import libsl.native.PredBlock
import libsl.native.PredIf
import libsl.native.PredNamed
import libsl.native.Pred as FfiPred

internal fun PredNode.toFfi(): FfiPred = FfiPred(
    ffiId,
    loc.toFfi(),
    value.toFfi()
)

internal fun Pred.toFfi(): FfiPredKind = when(this) {
    is Pred.Block -> FfiPredKind.Block(PredBlock(
        preds.map { it.ffiId }
    ))
    is Pred.Decl -> FfiPredKind.Decl(pred.ffiId)
    is Pred.Expr -> FfiPredKind.Expr(pred.ffiId)
    is Pred.If -> FfiPredKind.If(PredIf(
        cond.ffiId,
        thenBranch.ffiId,
        elseBranch?.ffiId
    ))
    is Pred.Named -> FfiPredKind.Named(PredNamed(
        name.toFfi(),
        pred.ffiId
    ))
}



internal fun FfiPred.toDomain(registry: Registry): FfiData<Pred> = FfiData(
    kind.toDomain(registry),
    loc.toDomain(registry)
)

internal fun FfiPredKind.toDomain(registry: Registry): Pred = when(this) {
    is FfiPredKind.Block -> Pred.Block(
        pred.preds.map { registry.getPred(it) }
    )
    is FfiPredKind.Decl -> Pred.Decl(
        registry.getDecl(pred)
    )
    FfiPredKind.Dummy -> TODO()
    is FfiPredKind.Expr -> Pred.Expr(
        registry.getExpr(pred)
    )
    is FfiPredKind.If -> Pred.If(
        registry.getExpr(pred.cond),
        registry.getPred(pred.thenBranch),
        pred.elseBranch?.let { registry.getPred(it) }
    )
    is FfiPredKind.Named -> Pred.Named(
        pred.name.toDomain(registry),
        registry.getPred(pred.pred)
    )
}
