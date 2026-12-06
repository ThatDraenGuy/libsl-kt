package libsl.api.bridge

import libsl.api.Registry
import libsl.api.ast.ConstructorArg
import libsl.api.ast.FullName
import libsl.api.ast.Generic
import libsl.api.ast.Loc
import libsl.api.ast.Name
import libsl.api.ast.Span
import libsl.api.ast.TyArg
import libsl.api.ast.Variance
import libsl.api.ast.ffiId
import libsl.native.FfiConstructorArg
import libsl.native.FfiLoc
import libsl.native.FfiTyArg
import libsl.native.FullName as FfiFullName
import libsl.native.Generic as FfiGeneric
import libsl.native.Span as FfiSpan
import libsl.native.Variance as FfiVariance
import libsl.native.Name as FfiName

internal fun Loc.toFfi(): FfiLoc = when(this) {
    is Loc.LocSpan -> FfiLoc.LocSpan(span.toFfi())
    Loc.Synthetic -> FfiLoc.Synthetic
}

internal fun Span.toFfi(): FfiSpan = FfiSpan(
    this.start,
    this.len,
    this.file.ffiId,
    this.line,
    this.col
)

internal fun TyArg.toFfi(): FfiTyArg = when(this) {
    is TyArg.TyExpr -> FfiTyArg.TyExpr(
        variance?.toFfi(),
        tyExpr.ffiId
    )
    is TyArg.Wildcard -> FfiTyArg.Wildcard(
        loc.toFfi()
    )
}

internal fun Variance.toFfi(): FfiVariance = when(this) {
    Variance.COVARIANT -> FfiVariance.COVARIANT
    Variance.CONTRAVARIANT -> FfiVariance.CONTRAVARIANT
    Variance.INVARIANT -> FfiVariance.INVARIANT
}

internal fun ConstructorArg.toFfi(): FfiConstructorArg = when(this) {
    is ConstructorArg.State -> FfiConstructorArg.State(
        loc.toFfi(),
        name.toFfi()
    )
    is ConstructorArg.Var -> FfiConstructorArg.Var(
        loc.toFfi(),
        name.toFfi(),
        expr.ffiId
    )
}

internal fun Generic.toFfi(): FfiGeneric = FfiGeneric(
    variance?.toFfi(),
    name.toFfi()
)

internal fun Name.toFfi(): FfiName = FfiName(
    this.loc.toFfi(),
    this.name
)

internal fun FullName.toFfi(): FfiFullName = FfiFullName(
    loc.toFfi(),
    components.map { it.toFfi() }
)


internal fun FfiLoc.toDomain(registry: Registry): Loc = when(this) {
    is FfiLoc.LocSpan -> Loc.LocSpan(span.toDomain(registry))
    FfiLoc.Synthetic -> Loc.Synthetic
}

internal fun FfiSpan.toDomain(registry: Registry): Span = Span(
    this.start,
    this.len,
    registry.getFile(this.fileId),
    this.line,
    this.col
)

internal fun FfiTyArg.toDomain(registry: Registry): TyArg = when(this) {
    is FfiTyArg.TyExpr -> TyArg.TyExpr(
        variance?.toDomain(registry),
        registry.getTyExpr(tyExpr)
    )
    is FfiTyArg.Wildcard -> TyArg.Wildcard(loc.toDomain(registry))
}

internal fun FfiVariance.toDomain(registry: Registry): Variance = when(this) {
    FfiVariance.COVARIANT -> Variance.COVARIANT
    FfiVariance.CONTRAVARIANT -> Variance.CONTRAVARIANT
    FfiVariance.INVARIANT -> Variance.INVARIANT
}

internal fun FfiConstructorArg.toDomain(registry: Registry): ConstructorArg = when(this) {
    is FfiConstructorArg.State -> ConstructorArg.State(
        name.toDomain(registry),
        loc.toDomain(registry)
    )
    is FfiConstructorArg.Var -> ConstructorArg.Var(
        name.toDomain(registry),
        registry.getExpr(expr),
        loc.toDomain(registry)
    )
}

internal fun FfiGeneric.toDomain(registry: Registry): Generic = Generic(
    variance?.toDomain(registry),
    name.toDomain(registry)
)

internal fun FfiName.toDomain(registry: Registry): Name = Name(
    this.name,
    this.loc.toDomain(registry)
)

internal fun FfiFullName.toDomain(registry: Registry): FullName = FullName(
    components.map { it.toDomain(registry) },
    loc.toDomain(registry)
)
