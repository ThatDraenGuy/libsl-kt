package libsl.api

import libsl.api.ast.Annotation
import libsl.api.ast.AnnotationNode
import libsl.api.ast.Decl
import libsl.api.ast.DeclNode
import libsl.api.ast.Expr
import libsl.api.ast.ExprNode
import libsl.api.ast.FileNode
import libsl.api.ast.Loc
import libsl.api.ast.NodeRef
import libsl.api.ast.Pred
import libsl.api.ast.PredNode
import libsl.api.ast.Stmt
import libsl.api.ast.StmtNode
import libsl.api.ast.TyExpr
import libsl.api.ast.TyExprNode
import libsl.api.bridge.toDomain
import libsl.api.bridge.toFfi
import libsl.native.AnnotationId
import libsl.native.DeclId
import libsl.native.ExprId
import libsl.native.FfiLibSl
import libsl.native.FfiLoc
import libsl.native.FileId
import libsl.native.ForeignAnnotationCreator
import libsl.native.ForeignDeclCreator
import libsl.native.ForeignExprCreator
import libsl.native.ForeignPredCreator
import libsl.native.ForeignStmtCreator
import libsl.native.ForeignTyExprCreator
import libsl.native.PredId
import libsl.native.StmtId
import libsl.native.TyExprId


internal class Registry {
    val native: FfiLibSl = FfiLibSl()
    private val annotations: MutableMap<AnnotationId, AnnotationNode> = mutableMapOf()
    private val decls: MutableMap<DeclId, DeclNode> = mutableMapOf()
    private val exprs: MutableMap<ExprId, ExprNode> = mutableMapOf()
    private val files: MutableMap<FileId, FileNode> = mutableMapOf()
    private val preds: MutableMap<PredId, PredNode> = mutableMapOf()
    private val stmts: MutableMap<StmtId, StmtNode> = mutableMapOf()
    private val tyExprs: MutableMap<TyExprId, TyExprNode> = mutableMapOf()

    fun getAnnotation(id: AnnotationId): AnnotationNode = annotations.getOrPut(id) {
        newAnnotation(id)
    }

    fun putAnnotation(id: AnnotationId, value: Annotation): AnnotationNode = newAnnotation(id, value).also {
        annotations[id] = it
    }

    fun getDecl(id: DeclId): DeclNode = decls.getOrPut(id) { newDecl(id) }

    fun getExpr(id: ExprId): ExprNode = exprs.getOrPut(id) { newExpr(id) }

    fun getFile(id: FileId): FileNode = files.getOrPut(id) { newFile(id) }

    fun getPred(id: PredId): PredNode = preds.getOrPut(id) { newPred(id) }

    fun getStmt(id: StmtId): StmtNode = stmts.getOrPut(id) { newStmt(id) }

    fun getTyExpr(id: TyExprId): TyExprNode = tyExprs.getOrPut(id) { newTyExpr(id) }


    private fun newAnnotation(ffiId: ULong, value: Annotation? = null): AnnotationNode = NodeRef(
        { id -> native.getAnnotation(id).toDomain(this) },
        { node -> native.updateAnnotation(node.ffiId, node.toFfi()) },
        ffiId,
        value
    )

    private fun newDecl(ffiId: ULong): DeclNode = NodeRef(
        { id -> native.getDecl(id).toDomain(this) },
        { node -> native.updateDecl(node.ffiId, node.toFfi()) },
        ffiId
    )

    private fun newExpr(ffiId: ULong): ExprNode = NodeRef(
        { id -> native.getExpr(id).toDomain(this) },
        { node -> native.updateExpr(node.ffiId, node.toFfi()) },
        ffiId
    )

    private fun newFile(ffiId: ULong): FileNode = NodeRef(
        { id -> native.getFile(id).toDomain(this) },
        { node -> native.updateFile(node.ffiId, node.toFfi()) },
        ffiId
    )

    private fun newPred(ffiId: ULong): PredNode = NodeRef(
        { id -> native.getPred(id).toDomain(this) },
        { node -> native.updatePred(node.ffiId, node.toFfi()) },
        ffiId
    )

    private fun newStmt(ffiId: ULong): StmtNode = NodeRef(
        { id -> native.getStmt(id).toDomain(this) },
        { node -> native.updateStmt(node.ffiId, node.toFfi()) },
        ffiId
    )

    private fun newTyExpr(ffiId: ULong): TyExprNode = NodeRef(
        { id -> native.getTyExpr(id).toDomain(this) },
        { node -> native.updateTyExpr(node.ffiId, node.toFfi()) },
        ffiId
    )
}

class LibSl {
    private val registry: Registry = Registry()

    fun parseFile(name: String, contents: String): FileNode {
        val fileId = registry.native.parseFile(name, contents)
        return registry.getFile(fileId)
    }

    fun createAnnotation(annotation: Annotation): AnnotationNode {
        val id = registry.native.createAnnotation(object: ForeignAnnotationCreator {
            override fun create(id: AnnotationId): libsl.native.Annotation = annotation.toFfi(id, Loc.Synthetic)
        })
        return registry.putAnnotation(id, annotation)
    }

    fun createDecl(decl: Decl): DeclNode {
        val id = registry.native.createDecl(object: ForeignDeclCreator {
            override fun create(id: DeclId): libsl.native.Decl = libsl.native.Decl(id, FfiLoc.Synthetic, decl.toFfi())
        })
        return registry.getDecl(id)
    }

    fun createExpr(expr: Expr): ExprNode {
        val id = registry.native.createExpr(object: ForeignExprCreator {
            override fun create(id: ExprId): libsl.native.Expr = libsl.native.Expr(id, FfiLoc.Synthetic, expr.toFfi())
        })
        return registry.getExpr(id)
    }

    fun createPred(pred: Pred): PredNode {
        val id = registry.native.createPred(object: ForeignPredCreator {
            override fun create(id: PredId): libsl.native.Pred = libsl.native.Pred(id, FfiLoc.Synthetic, pred.toFfi())
        })
        return registry.getPred(id)
    }

    fun createStmt(stmt: Stmt): StmtNode {
        val id = registry.native.createStmt(object: ForeignStmtCreator {
            override fun create(id: StmtId): libsl.native.Stmt = libsl.native.Stmt(id, FfiLoc.Synthetic, stmt.toFfi())
        })
        return registry.getStmt(id)
    }

    fun createTyExpr(expr: TyExpr): TyExprNode {
        val id = registry.native.createTyExpr(object: ForeignTyExprCreator {
            override fun create(id: TyExprId): libsl.native.TyExpr = libsl.native.TyExpr(id, FfiLoc.Synthetic, expr.toFfi())
        })
        return registry.getTyExpr(id)
    }
}