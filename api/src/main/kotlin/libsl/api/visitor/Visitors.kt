package libsl.api.visitor

import libsl.api.ast.ActionParam
import libsl.api.ast.Annotation
import libsl.api.ast.AnnotationArg
import libsl.api.ast.AnnotationParam
import libsl.api.ast.ConstructorArg
import libsl.api.ast.Contract
import libsl.api.ast.Decl
import libsl.api.ast.EnumVariant
import libsl.api.ast.Expr
import libsl.api.ast.File
import libsl.api.ast.FloatLit
import libsl.api.ast.FullName
import libsl.api.ast.FunctionBody
import libsl.api.ast.FunctionParam
import libsl.api.ast.Generic
import libsl.api.ast.Header
import libsl.api.ast.IntLit
import libsl.api.ast.Name
import libsl.api.ast.Node
import libsl.api.ast.Pred
import libsl.api.ast.PrimitiveLit
import libsl.api.ast.QualifiedFunctionName
import libsl.api.ast.QualifiedTyName
import libsl.api.ast.SemanticTyEnumValue
import libsl.api.ast.SemanticTyKind
import libsl.api.ast.Stmt
import libsl.api.ast.TyArg
import libsl.api.ast.TyConstraint
import libsl.api.ast.TyExpr


interface Visitable {
    fun<R, A> accept(v: GenericVisitor<R, A>, arg: A): R
}

/**
 * A visitor with a return value
 */
interface GenericVisitor<R, A> {
    // ===File===
    fun visit(n: File, arg: A): R
    fun visit(n: Header, arg: A): R

    // ===Annotation===
    fun visit(n: Annotation, arg: A): R
    fun visit(n: AnnotationArg, arg: A): R

    // ===Decl===
    fun visit(n: Decl.Import, arg: A): R
    fun visit(n: Decl.Include, arg: A): R
    fun visit(n: Decl.SemanticTy, arg: A): R
    fun visit(n: Decl.TyAlias, arg: A): R
    fun visit(n: Decl.Struct, arg: A): R
    fun visit(n: Decl.Enum, arg: A): R
    fun visit(n: Decl.Annotation, arg: A): R
    fun visit(n: Decl.Action, arg: A): R
    fun visit(n: Decl.Automaton, arg: A): R
    fun visit(n: Decl.Function, arg: A): R
    fun visit(n: Decl.Variable, arg: A): R
    fun visit(n: Decl.State, arg: A): R
    fun visit(n: Decl.Shift, arg: A): R
    fun visit(n: Decl.Constructor, arg: A): R
    fun visit(n: Decl.Destructor, arg: A): R
    fun visit(n: Decl.Proc, arg: A): R
    fun visit(n: Decl.Pred, arg: A): R

    fun visit(n: QualifiedTyName, arg: A): R
    fun visit(n: QualifiedFunctionName, arg: A): R
    fun visit(n: SemanticTyEnumValue, arg: A): R
    fun visit(n: SemanticTyKind.Simple, arg: A): R
    fun visit(n: SemanticTyKind.Enumerated, arg: A): R
    fun visit(n: TyConstraint, arg: A): R
    fun visit(n: EnumVariant, arg: A): R
    fun visit(n: AnnotationParam, arg: A): R
    fun visit(n: ActionParam, arg: A): R
    fun visit(n: FunctionParam, arg: A): R
    fun visit(n: Contract.Requires, arg: A): R
    fun visit(n: Contract.Ensures, arg: A): R
    fun visit(n: Contract.Assigns, arg: A): R
    fun visit(n: FunctionBody, arg: A): R

    // ===Expr===
    fun visit(n: Expr.PrimitiveLit, arg: A): R
    fun visit(n: Expr.ArrayLit, arg: A): R
    fun visit(n: Expr.SetLit, arg: A): R
    fun visit(n: Expr.ProcCall, arg: A): R
    fun visit(n: Expr.ActionCall, arg: A): R
    fun visit(n: Expr.Instantiate, arg: A): R
    fun visit(n: Expr.Name, arg: A): R
    fun visit(n: Expr.Prev, arg: A): R
    fun visit(n: Expr.Field, arg: A): R
    fun visit(n: Expr.Deref, arg: A): R
    fun visit(n: Expr.Index, arg: A): R
    fun visit(n: Expr.HasConcept, arg: A): R
    fun visit(n: Expr.Cast, arg: A): R
    fun visit(n: Expr.TyCompare, arg: A): R
    fun visit(n: Expr.Unary, arg: A): R
    fun visit(n: Expr.Binary, arg: A): R

    // ===Pred===
    fun visit(n: Pred.Block, arg: A): R
    fun visit(n: Pred.Named, arg: A): R
    fun visit(n: Pred.Decl, arg: A): R
    fun visit(n: Pred.If, arg: A): R
    fun visit(n: Pred.Expr, arg: A): R

    // ===Primitive===
    fun visit(n: IntLit.I8, arg: A): R
    fun visit(n: IntLit.I16, arg: A): R
    fun visit(n: IntLit.I32, arg: A): R
    fun visit(n: IntLit.I64, arg: A): R
    fun visit(n: IntLit.U8, arg: A): R
    fun visit(n: IntLit.U16, arg: A): R
    fun visit(n: IntLit.U32, arg: A): R
    fun visit(n: IntLit.U64, arg: A): R

    fun visit(n: FloatLit.F32, arg: A): R
    fun visit(n: FloatLit.F64, arg: A): R

    fun visit(n: PrimitiveLit.Int, arg: A): R
    fun visit(n: PrimitiveLit.Float, arg: A): R
    fun visit(n: PrimitiveLit.String, arg: A): R
    fun visit(n: PrimitiveLit.Char, arg: A): R
    fun visit(n: PrimitiveLit.Bool, arg: A): R
    fun visit(n: PrimitiveLit.Null, arg: A): R

    // ===Stmt===
    fun visit(n: Stmt.Decl, arg: A): R
    fun visit(n: Stmt.If, arg: A): R
    fun visit(n: Stmt.Assign, arg: A): R
    fun visit(n: Stmt.Cancel, arg: A): R
    fun visit(n: Stmt.Expr, arg: A): R

    // ===TyExpr===
    fun visit(n: TyExpr.PrimitiveLit, arg: A): R
    fun visit(n: TyExpr.Name, arg: A): R
    fun visit(n: TyExpr.Pointer, arg: A): R
    fun visit(n: TyExpr.Intersection, arg: A): R
    fun visit(n: TyExpr.Union, arg: A): R

    // ===Common===
    fun visit(n: FullName, arg: A): R
    fun visit(n: Name, arg: A): R
    fun visit(n: TyArg.TyExpr, arg: A): R
    fun visit(n: TyArg.Wildcard, arg: A): R
    fun visit(n: ConstructorArg.State, arg: A): R
    fun visit(n: ConstructorArg.Var, arg: A): R
    fun visit(n: Generic, arg: A): R
}

/**
 * A visitor with a default action performed for not overridden methods
 */
abstract class GenericVisitorWithDefault<R, A>: GenericVisitor<R, A> {
    abstract fun defaultAction(n: Node, arg: A): R

    override fun visit(n: File, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Header, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Annotation, arg: A): R = defaultAction(n, arg)

    override fun visit(n: AnnotationArg, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Import, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Include, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.SemanticTy, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.TyAlias, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Struct, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Enum, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Annotation, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Action, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Automaton, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Function, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Variable, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.State, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Shift, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Constructor, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Destructor, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Proc, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Decl.Pred, arg: A): R = defaultAction(n, arg)

    override fun visit(n: QualifiedTyName, arg: A): R = defaultAction(n, arg)

    override fun visit(n: QualifiedFunctionName, arg: A): R = defaultAction(n, arg)

    override fun visit(n: SemanticTyEnumValue, arg: A): R = defaultAction(n, arg)

    override fun visit(n: SemanticTyKind.Simple, arg: A): R = defaultAction(n, arg)

    override fun visit(n: SemanticTyKind.Enumerated, arg: A): R = defaultAction(n, arg)

    override fun visit(n: TyConstraint, arg: A): R = defaultAction(n, arg)

    override fun visit(n: EnumVariant, arg: A): R = defaultAction(n, arg)

    override fun visit(n: AnnotationParam, arg: A): R = defaultAction(n, arg)

    override fun visit(n: ActionParam, arg: A): R = defaultAction(n, arg)

    override fun visit(n: FunctionParam, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Contract.Requires, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Contract.Ensures, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Contract.Assigns, arg: A): R = defaultAction(n, arg)

    override fun visit(n: FunctionBody, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.PrimitiveLit, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.ArrayLit, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.SetLit, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.ProcCall, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.ActionCall, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.Instantiate, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.Name, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.Prev, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.Field, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.Deref, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.Index, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.HasConcept, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.Cast, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.TyCompare, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.Unary, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Expr.Binary, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Pred.Block, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Pred.Named, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Pred.Decl, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Pred.If, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Pred.Expr, arg: A): R = defaultAction(n, arg)

    override fun visit(n: IntLit.I8, arg: A): R = defaultAction(n, arg)

    override fun visit(n: IntLit.I16, arg: A): R = defaultAction(n, arg)

    override fun visit(n: IntLit.I32, arg: A): R = defaultAction(n, arg)

    override fun visit(n: IntLit.I64, arg: A): R = defaultAction(n, arg)

    override fun visit(n: IntLit.U8, arg: A): R = defaultAction(n, arg)

    override fun visit(n: IntLit.U16, arg: A): R = defaultAction(n, arg)

    override fun visit(n: IntLit.U32, arg: A): R = defaultAction(n, arg)

    override fun visit(n: IntLit.U64, arg: A): R = defaultAction(n, arg)

    override fun visit(n: FloatLit.F32, arg: A): R = defaultAction(n, arg)

    override fun visit(n: FloatLit.F64, arg: A): R = defaultAction(n, arg)

    override fun visit(n: PrimitiveLit.Int, arg: A): R = defaultAction(n, arg)

    override fun visit(n: PrimitiveLit.Float, arg: A): R = defaultAction(n, arg)

    override fun visit(n: PrimitiveLit.String, arg: A): R = defaultAction(n, arg)

    override fun visit(n: PrimitiveLit.Char, arg: A): R = defaultAction(n, arg)

    override fun visit(n: PrimitiveLit.Bool, arg: A): R = defaultAction(n, arg)

    override fun visit(n: PrimitiveLit.Null, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Stmt.Decl, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Stmt.If, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Stmt.Assign, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Stmt.Cancel, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Stmt.Expr, arg: A): R = defaultAction(n, arg)

    override fun visit(n: TyExpr.PrimitiveLit, arg: A): R = defaultAction(n, arg)

    override fun visit(n: TyExpr.Name, arg: A): R = defaultAction(n, arg)

    override fun visit(n: TyExpr.Pointer, arg: A): R = defaultAction(n, arg)

    override fun visit(n: TyExpr.Intersection, arg: A): R = defaultAction(n, arg)

    override fun visit(n: TyExpr.Union, arg: A): R = defaultAction(n, arg)

    override fun visit(n: FullName, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Name, arg: A): R = defaultAction(n, arg)

    override fun visit(n: TyArg.TyExpr, arg: A): R = defaultAction(n, arg)

    override fun visit(n: TyArg.Wildcard, arg: A): R = defaultAction(n, arg)

    override fun visit(n: ConstructorArg.State, arg: A): R = defaultAction(n, arg)

    override fun visit(n: ConstructorArg.Var, arg: A): R = defaultAction(n, arg)

    override fun visit(n: Generic, arg: A): R = defaultAction(n, arg)
}