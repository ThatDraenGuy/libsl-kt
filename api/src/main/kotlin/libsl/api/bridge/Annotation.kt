package libsl.api.bridge

import libsl.api.Registry
import libsl.api.ast.Annotation
import libsl.api.ast.AnnotationArg
import libsl.api.ast.AnnotationNode
import libsl.api.ast.FfiData
import libsl.api.ast.Loc
import libsl.api.ast.ffiId
import libsl.native.Annotation as FfiAnnotation
import libsl.native.AnnotationArg as FfiAnnotationArg


internal fun AnnotationNode.toFfi(): FfiAnnotation = value.toFfi(ffiId, loc)

internal fun Annotation.toFfi(ffiId: ULong, loc: Loc) = FfiAnnotation(
    ffiId,
    loc.toFfi(),
    name.toFfi(),
    args.map { it.toFfi() }
)

internal fun AnnotationArg.toFfi(): FfiAnnotationArg = FfiAnnotationArg(
    this.name?.toFfi(),
    this.expr.ffiId
)


internal fun FfiAnnotation.toDomain(registry: Registry): FfiData<Annotation> = FfiData(
    Annotation(
        this.name.toDomain(registry),
        this.args.map { it.toDomain(registry) }
    ),
    this.loc.toDomain(registry)
)

internal fun FfiAnnotationArg.toDomain(registry: Registry): AnnotationArg = AnnotationArg(
    this.name?.toDomain(registry),
    registry.getExpr(this.expr)
)