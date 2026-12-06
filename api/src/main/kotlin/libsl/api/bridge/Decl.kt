package libsl.api.bridge

import libsl.api.Registry
import libsl.api.ast.ActionParam
import libsl.api.ast.AnnotationParam
import libsl.api.ast.Contract
import libsl.api.ast.Decl
import libsl.api.ast.DeclNode
import libsl.api.ast.EnumVariant
import libsl.api.ast.FfiData
import libsl.api.ast.FunctionBody
import libsl.api.ast.FunctionParam
import libsl.api.ast.QualifiedFunctionName
import libsl.api.ast.QualifiedTyName
import libsl.api.ast.SemanticTyEnumValue
import libsl.api.ast.SemanticTyKind
import libsl.api.ast.StateKind
import libsl.api.ast.TyConstraint
import libsl.api.ast.VariableKind
import libsl.api.ast.ffiId
import libsl.native.ContractAssigns
import libsl.native.ContractEnsures
import libsl.native.ContractRequires
import libsl.native.DeclAction
import libsl.native.DeclAnnotation
import libsl.native.DeclAutomaton
import libsl.native.DeclConstructor
import libsl.native.DeclDestructor
import libsl.native.DeclEnum
import libsl.native.DeclFunction
import libsl.native.DeclImport
import libsl.native.DeclInclude
import libsl.native.DeclPred
import libsl.native.DeclProc
import libsl.native.DeclSemanticTy
import libsl.native.DeclShift
import libsl.native.DeclState
import libsl.native.DeclStruct
import libsl.native.DeclTyAlias
import libsl.native.DeclVariable
import libsl.native.FfiDeclKind
import libsl.native.FfiContract
import libsl.native.FfiSemanticTyKind
import libsl.native.ActionParam as FfiActionParam
import libsl.native.AnnotationParam as FfiAnnotationParam
import libsl.native.Decl as FfiDecl
import libsl.native.EnumVariant as FfiEnumVariant
import libsl.native.FunctionParam as FfiFunctionParam
import libsl.native.FunctionBody as FfiFunctionBody
import libsl.native.SemanticTyEnumValue as FfiSemanticTyEnumValue
import libsl.native.StateKind as FfiStateKind
import libsl.native.TyConstraint as FfiTyConstraint
import libsl.native.VariableKind as FfiVariableKind
import libsl.native.QualifiedFunctionName as FfiQualifiedFunctionName
import libsl.native.QualifiedTyName as FfiQualifiedTyName


internal fun DeclNode.toFfi(): FfiDecl = FfiDecl(
    ffiId,
    loc.toFfi(),
    value.toFfi()
)

internal fun Decl.toFfi(): FfiDeclKind = when(this) {
    is Decl.Action -> FfiDeclKind.Action(DeclAction(
        annotations.map { it.ffiId },
        name.toFfi(),
        generics.map { it.toFfi() },
        params.map { it.toFfi() },
        retTyExpr?.ffiId,
        tyConstraints.map { it.toFfi() }
    ))
    is Decl.Annotation -> FfiDeclKind.Annotation(DeclAnnotation(
        name.toFfi(),
        params.map { it.toFfi() }
    ))
    is Decl.Automaton -> FfiDeclKind.Automaton(DeclAutomaton(
        annotations.map { it.ffiId },
        isConcept,
        name.toFfi(),
        constructorVariables.map { it.ffiId },
        tyExpr.ffiId,
        implementedConcepts.map { it.toFfi() },
        tyConstraints.map { it.toFfi() },
        decls.map { it.ffiId }
    ))
    is Decl.Constructor -> FfiDeclKind.Constructor(DeclConstructor(
        annotations.map { it.ffiId },
        isMethod,
        name?.toFfi(),
        kwLoc.toFfi(),
        params.map { it.toFfi() },
        retTyExpr?.ffiId,
        body?.toFfi()
    ))
    is Decl.Destructor -> FfiDeclKind.Destructor(DeclDestructor(
        annotations.map { it.ffiId },
        isMethod,
        name?.toFfi(),
        kwLoc.toFfi(),
        params.map { it.toFfi() },
        retTyExpr?.ffiId,
        body?.toFfi()
    ))
    is Decl.Enum -> FfiDeclKind.Enum(DeclEnum(
        annotations.map { it.ffiId },
        tyName.toFfi(),
        variants.map { it.toFfi() }
    ))
    is Decl.Function -> FfiDeclKind.Function(DeclFunction(
        annotations.map { it.ffiId },
        isStatic,
        extensionFor?.toFfi(),
        isMethod,
        name.toFfi(),
        generics.map { it.toFfi() },
        params.map { it.toFfi() },
        retTyExpr?.ffiId,
        tyConstraints.map { it.toFfi() },
        body?.toFfi()
    ))
    is Decl.Import -> FfiDeclKind.Import(DeclImport(
        path
    ))
    is Decl.Include -> FfiDeclKind.Include(DeclInclude(
        path
    ))
    is Decl.Pred -> FfiDeclKind.Pred(DeclPred(
        annotations.map { it.ffiId },
        name.toFfi(),
        generics.map { it.toFfi() },
        params.map { it.toFfi() },
        tyConstraints.map { it.toFfi() },
        body?.ffiId
    ))
    is Decl.Proc -> FfiDeclKind.Proc(DeclProc(
        annotations.map { it.ffiId },
        isPure,
        isMethod,
        name.toFfi(),
        generics.map { it.toFfi() },
        params.map { it.toFfi() },
        retTyExpr?.ffiId,
        tyConstraints.map { it.toFfi() },
        body?.toFfi()
    ))
    is Decl.SemanticTy -> FfiDeclKind.SemanticTy(DeclSemanticTy(
        annotations.map { it.ffiId },
        tyName.toFfi(),
        realTy.ffiId,
        kind.toFfi()
    ))
    is Decl.Shift -> FfiDeclKind.Shift(DeclShift(
        from.map { it.toFfi() },
        to.toFfi(),
        by.map { it.toFfi() }
    ))
    is Decl.State -> FfiDeclKind.State(DeclState(
        kind.toFfi(),
        name.toFfi()
    ))
    is Decl.Struct -> FfiDeclKind.Struct(DeclStruct(
        annotations.map { it.ffiId },
        tyName.toFfi(),
        isTy?.ffiId,
        forTys.map { it.ffiId },
        tyConstraints.map { it.toFfi() },
        decls.map { it.ffiId }
    ))
    is Decl.TyAlias -> FfiDeclKind.TyAlias(DeclTyAlias(
        annotations.map { it.ffiId },
        tyName.toFfi(),
        tyExpr.ffiId
    ))
    is Decl.Variable -> FfiDeclKind.Variable(DeclVariable(
        annotations.map { it.ffiId },
        kind.toFfi(),
        name.toFfi(),
        tyExpr?.ffiId,
        init?.ffiId
    ))
}

internal fun VariableKind.toFfi(): FfiVariableKind = when(this) {
    VariableKind.VAR -> FfiVariableKind.VAR
    VariableKind.VAL -> FfiVariableKind.VAL
}

internal fun StateKind.toFfi(): FfiStateKind = when(this) {
    StateKind.INITIAL -> FfiStateKind.INITIAL
    StateKind.REGULAR -> FfiStateKind.REGULAR
    StateKind.FINAL -> FfiStateKind.FINAL
}

internal fun QualifiedFunctionName.toFfi(): FfiQualifiedFunctionName = FfiQualifiedFunctionName(
    name.toFfi(),
    params?.map { it.ffiId }
)

internal fun FunctionBody.toFfi(): FfiFunctionBody = FfiFunctionBody(
    contracts.map { it.toFfi() },
    stmts.map { it.ffiId }
)

internal fun Contract.toFfi(): FfiContract = when(this) {
    is Contract.Assigns -> FfiContract.Assigns(ContractAssigns(
        name?.toFfi(),
        expr.ffiId
    ))
    is Contract.Ensures -> FfiContract.Ensures(ContractEnsures(
        pred.ffiId
    ))
    is Contract.Requires -> FfiContract.Requires(ContractRequires(
        pred.ffiId
    ))
}

internal fun FunctionParam.toFfi(): FfiFunctionParam = FfiFunctionParam(
    annotations.map { it.ffiId },
    name.toFfi(),
    tyExpr.ffiId
)

internal fun ActionParam.toFfi(): FfiActionParam = FfiActionParam(
    annotations.map { it.ffiId },
    name.toFfi(),
    tyExpr.ffiId
)

internal fun AnnotationParam.toFfi(): FfiAnnotationParam = FfiAnnotationParam(
    name.toFfi(),
    tyExpr.ffiId,
    default?.ffiId
)

internal fun EnumVariant.toFfi(): FfiEnumVariant = FfiEnumVariant(
    name.toFfi(),
    value.toFfi(),
    valueLoc.toFfi()
)

internal fun TyConstraint.toFfi(): FfiTyConstraint = FfiTyConstraint(
    param.toFfi(),
    bound.ffiId
)

internal fun SemanticTyKind.toFfi(): FfiSemanticTyKind = when(this) {
    is SemanticTyKind.Enumerated -> FfiSemanticTyKind.Enumerated(
        values.map { it.toFfi() }
    )
    SemanticTyKind.Simple -> FfiSemanticTyKind.Simple
}

internal fun SemanticTyEnumValue.toFfi(): FfiSemanticTyEnumValue = FfiSemanticTyEnumValue(
    name.toFfi(),
    expr.ffiId
)

internal fun QualifiedTyName.toFfi(): FfiQualifiedTyName = FfiQualifiedTyName(
    tyName.toFfi(),
    generics.map { it.toFfi() }
)



internal fun FfiDecl.toDomain(registry: Registry): FfiData<Decl> = FfiData(
    kind.toDomain(registry),
    loc.toDomain(registry)
)

internal fun FfiDeclKind.toDomain(registry: Registry): Decl = when(this) {
    is FfiDeclKind.Action -> Decl.Action(
        decl.annotations.map { registry.getAnnotation(it) },
        decl.name.toDomain(registry),
        decl.generics.map { it.toDomain(registry) },
        decl.params.map { it.toDomain(registry) },
        decl.retTyExpr?.let { registry.getTyExpr(it) },
        decl.tyConstraints.map { it.toDomain(registry) }
    )
    is FfiDeclKind.Annotation -> Decl.Annotation(
        decl.name.toDomain(registry),
        decl.params.map { it.toDomain(registry) }
    )
    is FfiDeclKind.Automaton -> Decl.Automaton(
        decl.annotations.map { registry.getAnnotation(it) },
        decl.isConcept,
        decl.name.toDomain(registry),
        decl.constructorVariables.map { registry.getDecl(it) },
        registry.getTyExpr(decl.tyExpr),
        decl.implementedConcepts.map { it.toDomain(registry) },
        decl.tyConstraints.map { it.toDomain(registry) },
        decl.decls.map { registry.getDecl(it) }
    )
    is FfiDeclKind.Constructor -> Decl.Constructor(
        decl.annotations.map { registry.getAnnotation(it) },
        decl.isMethod,
        decl.name?.toDomain(registry),
        decl.params.map { it.toDomain(registry) },
        decl.retTyExpr?.let { registry.getTyExpr(it) },
        decl.body?.toDomain(registry),
        decl.kwLoc.toDomain(registry)
    )
    is FfiDeclKind.Destructor -> Decl.Destructor(
        decl.annotations.map { registry.getAnnotation(it) },
        decl.isMethod,
        decl.name?.toDomain(registry),
        decl.params.map { it.toDomain(registry) },
        decl.retTyExpr?.let { registry.getTyExpr(it) },
        decl.body?.toDomain(registry),
        decl.kwLoc.toDomain(registry)
    )
    FfiDeclKind.Dummy -> TODO()
    is FfiDeclKind.Enum -> Decl.Enum(
        decl.annotations.map { registry.getAnnotation(it) },
        decl.tyName.toDomain(registry),
        decl.variants.map { it.toDomain(registry) }
    )
    is FfiDeclKind.Function -> Decl.Function(
        decl.annotations.map { registry.getAnnotation(it) },
        decl.isStatic,
        decl.extensionFor?.toDomain(registry),
        decl.isMethod,
        decl.name.toDomain(registry),
        decl.generics.map { it.toDomain(registry) },
        decl.params.map { it.toDomain(registry) },
        decl.retTyExpr?.let { registry.getTyExpr(it) },
        decl.tyConstraints.map { it.toDomain(registry) },
        decl.body?.toDomain(registry)
    )
    is FfiDeclKind.Import -> Decl.Import(
        decl.path
    )
    is FfiDeclKind.Include -> Decl.Include(
        decl.path
    )
    is FfiDeclKind.Pred -> Decl.Pred(
        decl.annotations.map { registry.getAnnotation(it) },
        decl.name.toDomain(registry),
        decl.generics.map { it.toDomain(registry) },
        decl.params.map { it.toDomain(registry) },
        decl.tyConstraints.map { it.toDomain(registry) },
        decl.body?.let { registry.getPred(it) }
    )
    is FfiDeclKind.Proc -> Decl.Proc(
        decl.annotations.map { registry.getAnnotation(it) },
        decl.isPure,
        decl.isMethod,
        decl.name.toDomain(registry),
        decl.generics.map { it.toDomain(registry) },
        decl.params.map { it.toDomain(registry) },
        decl.retTyExpr?.let { registry.getTyExpr(it) },
        decl.tyConstraints.map { it.toDomain(registry) },
        decl.body?.toDomain(registry)
    )
    is FfiDeclKind.SemanticTy -> Decl.SemanticTy(
        decl.annotations.map { registry.getAnnotation(it) },
        decl.tyName.toDomain(registry),
        registry.getTyExpr(decl.realTy),
        decl.kind.toDomain(registry)
    )
    is FfiDeclKind.Shift -> Decl.Shift(
        decl.from.map { it.toDomain(registry) },
        decl.to.toDomain(registry),
        decl.by.map { it.toDomain(registry) }
    )
    is FfiDeclKind.State -> Decl.State(
        decl.kind.toDomain(registry),
        decl.name.toDomain(registry)
    )
    is FfiDeclKind.Struct -> Decl.Struct(
        decl.annotations.map { registry.getAnnotation(it) },
        decl.tyName.toDomain(registry),
        decl.isTy?.let { registry.getTyExpr(it) },
        decl.forTys.map { registry.getTyExpr(it) },
        decl.tyConstraints.map { it.toDomain(registry) },
        decl.decls.map { registry.getDecl(it) }
    )
    is FfiDeclKind.TyAlias -> Decl.TyAlias(
        decl.annotations.map { registry.getAnnotation(it) },
        decl.tyName.toDomain(registry),
        registry.getTyExpr(decl.tyExpr)
    )
    is FfiDeclKind.Variable -> Decl.Variable(
        decl.annotations.map { registry.getAnnotation(it) },
        decl.kind.toDomain(registry),
        decl.name.toDomain(registry),
        decl.tyExpr?.let { registry.getTyExpr(it) },
        decl.init?.let { registry.getExpr(it) }
    )
}

internal fun FfiVariableKind.toDomain(registry: Registry): VariableKind = when(this) {
    FfiVariableKind.VAR -> VariableKind.VAR
    FfiVariableKind.VAL -> VariableKind.VAL
}

internal fun FfiStateKind.toDomain(registry: Registry): StateKind = when(this) {
    FfiStateKind.INITIAL -> StateKind.INITIAL
    FfiStateKind.REGULAR -> StateKind.REGULAR
    FfiStateKind.FINAL -> StateKind.FINAL
}

internal fun FfiQualifiedFunctionName.toDomain(registry: Registry): QualifiedFunctionName = QualifiedFunctionName(
    name.toDomain(registry),
    params?.map { registry.getTyExpr(it) }
)

internal fun FfiFunctionBody.toDomain(registry: Registry): FunctionBody = FunctionBody(
    contracts.map { it.toDomain(registry) },
    stmts.map { registry.getStmt(it) }
)

internal fun FfiContract.toDomain(registry: Registry): Contract = when(this) {
    is FfiContract.Assigns -> Contract.Assigns(
        contract.name?.toDomain(registry),
        registry.getExpr(contract.expr)
    )
    is FfiContract.Ensures -> Contract.Ensures(registry.getPred(contract.pred))
    is FfiContract.Requires -> Contract.Requires(registry.getPred(contract.pred))
}

internal fun FfiFunctionParam.toDomain(registry: Registry): FunctionParam = FunctionParam(
    annotations.map { registry.getAnnotation(it) },
    name.toDomain(registry),
    registry.getTyExpr(tyExpr)
)

internal fun FfiActionParam.toDomain(registry: Registry): ActionParam = ActionParam(
    annotations.map { registry.getAnnotation(it) },
    name.toDomain(registry),
    registry.getTyExpr(tyExpr)
)

internal fun FfiAnnotationParam.toDomain(registry: Registry): AnnotationParam = AnnotationParam(
    name.toDomain(registry),
    registry.getTyExpr(tyExpr),
    default?.let { registry.getExpr(it) }
)

internal fun FfiEnumVariant.toDomain(registry: Registry): EnumVariant = EnumVariant(
    name.toDomain(registry),
    value.toDomain(registry),
    valueLoc.toDomain(registry)
)

internal fun FfiTyConstraint.toDomain(registry: Registry): TyConstraint = TyConstraint(
    param.toDomain(registry),
    registry.getTyExpr(bound)
)

internal fun FfiSemanticTyKind.toDomain(registry: Registry): SemanticTyKind = when(this) {
    is FfiSemanticTyKind.Enumerated -> SemanticTyKind.Enumerated(
        values.map { it.toDomain(registry) }
    )
    FfiSemanticTyKind.Simple -> SemanticTyKind.Simple
}

internal fun FfiSemanticTyEnumValue.toDomain(registry: Registry): SemanticTyEnumValue = SemanticTyEnumValue(
    name.toDomain(registry),
    registry.getExpr(expr)
)

internal fun FfiQualifiedTyName.toDomain(registry: Registry): QualifiedTyName = QualifiedTyName(
    tyName.toDomain(registry),
    generics.map { it.toDomain(registry) }
)