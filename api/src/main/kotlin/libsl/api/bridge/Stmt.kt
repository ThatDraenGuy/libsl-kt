package libsl.api.bridge

import libsl.api.Registry
import libsl.api.ast.FfiData
import libsl.api.ast.InPlaceOp
import libsl.api.ast.Stmt
import libsl.api.ast.StmtNode
import libsl.api.ast.ffiId
import libsl.native.FfiStmtKind
import libsl.native.StmtAssign
import libsl.native.StmtCancel
import libsl.native.StmtIf
import libsl.native.InPlaceOp as FfiInPlaceOp
import libsl.native.Stmt as FfiStmt

internal fun StmtNode.toFfi(): FfiStmt = FfiStmt(
    ffiId,
    loc.toFfi(),
    value.toFfi()
)

internal fun Stmt.toFfi(): FfiStmtKind = when(this) {
    is Stmt.Assign -> FfiStmtKind.Assign(StmtAssign(
        lhs.ffiId,
        inPlaceOp?.toFfi(),
        rhs.ffiId
    ))
    Stmt.Cancel -> FfiStmtKind.Cancel(StmtCancel())
    is Stmt.Decl -> FfiStmtKind.Decl(stmt.ffiId)
    is Stmt.Expr -> FfiStmtKind.Expr(stmt.ffiId)
    is Stmt.If -> FfiStmtKind.If(StmtIf(
        cond.ffiId,
        thenBranch.map { it.ffiId },
        elseBranch.map { it.ffiId }
    ))
}

internal fun InPlaceOp.toFfi(): FfiInPlaceOp = when(this) {
    InPlaceOp.ADD -> FfiInPlaceOp.ADD
    InPlaceOp.SUB -> FfiInPlaceOp.SUB
    InPlaceOp.MUL -> FfiInPlaceOp.MUL
    InPlaceOp.DIV -> FfiInPlaceOp.DIV
    InPlaceOp.MOD -> FfiInPlaceOp.MOD
    InPlaceOp.BIT_AND -> FfiInPlaceOp.BIT_AND
    InPlaceOp.BIT_OR -> FfiInPlaceOp.BIT_OR
    InPlaceOp.BIT_XOR -> FfiInPlaceOp.BIT_XOR
    InPlaceOp.SAL -> FfiInPlaceOp.SAL
    InPlaceOp.SAR -> FfiInPlaceOp.SAR
}


internal fun FfiStmt.toDomain(registry: Registry): FfiData<Stmt> = FfiData(
    kind.toDomain(registry),
    loc.toDomain(registry)
)

internal fun FfiStmtKind.toDomain(registry: Registry): Stmt = when(this) {
    is FfiStmtKind.Assign -> Stmt.Assign(
        registry.getExpr(stmt.lhs),
        stmt.inPlaceOp?.toDomain(registry),
        registry.getExpr(stmt.rhs)
    )
    is FfiStmtKind.Cancel -> Stmt.Cancel
    is FfiStmtKind.Decl -> Stmt.Decl(registry.getDecl(stmt))
    FfiStmtKind.Dummy -> TODO()
    is FfiStmtKind.Expr -> Stmt.Expr(registry.getExpr(stmt))
    is FfiStmtKind.If -> Stmt.If(
        registry.getExpr(stmt.cond),
        stmt.thenBranch.map { registry.getStmt(it) },
        stmt.elseBranch.map { registry.getStmt(it) }
    )
}

internal fun FfiInPlaceOp.toDomain(registry: Registry): InPlaceOp = when(this) {
    FfiInPlaceOp.ADD -> InPlaceOp.ADD
    FfiInPlaceOp.SUB -> InPlaceOp.SUB
    FfiInPlaceOp.MUL -> InPlaceOp.MUL
    FfiInPlaceOp.DIV -> InPlaceOp.DIV
    FfiInPlaceOp.MOD -> InPlaceOp.MOD
    FfiInPlaceOp.BIT_AND -> InPlaceOp.BIT_AND
    FfiInPlaceOp.BIT_OR -> InPlaceOp.BIT_OR
    FfiInPlaceOp.BIT_XOR -> InPlaceOp.BIT_XOR
    FfiInPlaceOp.SAL -> InPlaceOp.SAL
    FfiInPlaceOp.SAR -> InPlaceOp.SAR
}
