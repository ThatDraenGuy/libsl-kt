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
    fun<A> accept(v: TransformingVisitor<A>, arg: A)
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
    abstract fun defaultAction(n: Node<*>, arg: A): R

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

interface TransformingVisitor<A> {
    // ===File===
    fun visit(n: File, arg: A): File?
    fun visit(n: Header, arg: A): Header?

    // ===Annotation===
    fun visit(n: Annotation, arg: A): Annotation?
    fun visit(n: AnnotationArg, arg: A): AnnotationArg?

    // ===Decl===
    fun visit(n: Decl.Import, arg: A): Decl?
    fun visit(n: Decl.Include, arg: A): Decl?
    fun visit(n: Decl.SemanticTy, arg: A): Decl?
    fun visit(n: Decl.TyAlias, arg: A): Decl?
    fun visit(n: Decl.Struct, arg: A): Decl?
    fun visit(n: Decl.Enum, arg: A): Decl?
    fun visit(n: Decl.Annotation, arg: A): Decl?
    fun visit(n: Decl.Action, arg: A): Decl?
    fun visit(n: Decl.Automaton, arg: A): Decl?
    fun visit(n: Decl.Function, arg: A): Decl?
    fun visit(n: Decl.Variable, arg: A): Decl?
    fun visit(n: Decl.State, arg: A): Decl?
    fun visit(n: Decl.Shift, arg: A): Decl?
    fun visit(n: Decl.Constructor, arg: A): Decl?
    fun visit(n: Decl.Destructor, arg: A): Decl?
    fun visit(n: Decl.Proc, arg: A): Decl?
    fun visit(n: Decl.Pred, arg: A): Decl?

    fun visit(n: QualifiedTyName, arg: A): QualifiedTyName?
    fun visit(n: QualifiedFunctionName, arg: A): QualifiedFunctionName?
    fun visit(n: SemanticTyEnumValue, arg: A): SemanticTyEnumValue?
    fun visit(n: SemanticTyKind.Simple, arg: A): SemanticTyKind?
    fun visit(n: SemanticTyKind.Enumerated, arg: A): SemanticTyKind?
    fun visit(n: TyConstraint, arg: A): TyConstraint?
    fun visit(n: EnumVariant, arg: A): EnumVariant?
    fun visit(n: AnnotationParam, arg: A): AnnotationParam?
    fun visit(n: ActionParam, arg: A): ActionParam?
    fun visit(n: FunctionParam, arg: A): FunctionParam?
    fun visit(n: Contract.Requires, arg: A): Contract?
    fun visit(n: Contract.Ensures, arg: A): Contract?
    fun visit(n: Contract.Assigns, arg: A): Contract?
    fun visit(n: FunctionBody, arg: A): FunctionBody?

    // ===Expr===
    fun visit(n: Expr.PrimitiveLit, arg: A): Expr?
    fun visit(n: Expr.ArrayLit, arg: A): Expr?
    fun visit(n: Expr.SetLit, arg: A): Expr?
    fun visit(n: Expr.ProcCall, arg: A): Expr?
    fun visit(n: Expr.ActionCall, arg: A): Expr?
    fun visit(n: Expr.Instantiate, arg: A): Expr?
    fun visit(n: Expr.Name, arg: A): Expr?
    fun visit(n: Expr.Prev, arg: A): Expr?
    fun visit(n: Expr.Field, arg: A): Expr?
    fun visit(n: Expr.Deref, arg: A): Expr?
    fun visit(n: Expr.Index, arg: A): Expr?
    fun visit(n: Expr.HasConcept, arg: A): Expr?
    fun visit(n: Expr.Cast, arg: A): Expr?
    fun visit(n: Expr.TyCompare, arg: A): Expr?
    fun visit(n: Expr.Unary, arg: A): Expr?
    fun visit(n: Expr.Binary, arg: A): Expr?

    // ===Pred===
    fun visit(n: Pred.Block, arg: A): Pred?
    fun visit(n: Pred.Named, arg: A): Pred?
    fun visit(n: Pred.Decl, arg: A): Pred?
    fun visit(n: Pred.If, arg: A): Pred?
    fun visit(n: Pred.Expr, arg: A): Pred?

    // ===Primitive===
    fun visit(n: IntLit.I8, arg: A): IntLit?
    fun visit(n: IntLit.I16, arg: A): IntLit?
    fun visit(n: IntLit.I32, arg: A): IntLit?
    fun visit(n: IntLit.I64, arg: A): IntLit?
    fun visit(n: IntLit.U8, arg: A): IntLit?
    fun visit(n: IntLit.U16, arg: A): IntLit?
    fun visit(n: IntLit.U32, arg: A): IntLit?
    fun visit(n: IntLit.U64, arg: A): IntLit?

    fun visit(n: FloatLit.F32, arg: A): FloatLit?
    fun visit(n: FloatLit.F64, arg: A): FloatLit?

    fun visit(n: PrimitiveLit.Int, arg: A): PrimitiveLit?
    fun visit(n: PrimitiveLit.Float, arg: A): PrimitiveLit?
    fun visit(n: PrimitiveLit.String, arg: A): PrimitiveLit?
    fun visit(n: PrimitiveLit.Char, arg: A): PrimitiveLit?
    fun visit(n: PrimitiveLit.Bool, arg: A): PrimitiveLit?
    fun visit(n: PrimitiveLit.Null, arg: A): PrimitiveLit?

    // ===Stmt===
    fun visit(n: Stmt.Decl, arg: A): Stmt?
    fun visit(n: Stmt.If, arg: A): Stmt?
    fun visit(n: Stmt.Assign, arg: A): Stmt?
    fun visit(n: Stmt.Cancel, arg: A): Stmt?
    fun visit(n: Stmt.Expr, arg: A): Stmt?

    // ===TyExpr===
    fun visit(n: TyExpr.PrimitiveLit, arg: A): TyExpr?
    fun visit(n: TyExpr.Name, arg: A): TyExpr?
    fun visit(n: TyExpr.Pointer, arg: A): TyExpr?
    fun visit(n: TyExpr.Intersection, arg: A): TyExpr?
    fun visit(n: TyExpr.Union, arg: A): TyExpr?

    // ===Common===
    fun visit(n: FullName, arg: A): FullName?
    fun visit(n: Name, arg: A): Name?
    fun visit(n: TyArg.TyExpr, arg: A): TyArg?
    fun visit(n: TyArg.Wildcard, arg: A): TyArg?
    fun visit(n: ConstructorArg.State, arg: A): ConstructorArg?
    fun visit(n: ConstructorArg.Var, arg: A): ConstructorArg?
    fun visit(n: Generic, arg: A): Generic?
}

open class TransformingVisitorAdapter<A>: TransformingVisitor<A> {
    fun defaultAction(n: Node<*>, arg: A): Nothing? {
        n.children().forEach { it.accept(this, arg) }
        return null
    }

    override fun visit(n: File, arg: A): File? = defaultAction(n, arg)

    override fun visit(n: Header, arg: A): Header? = defaultAction(n, arg)

    override fun visit(n: Annotation, arg: A): Annotation? = defaultAction(n, arg)

    override fun visit(n: AnnotationArg, arg: A): AnnotationArg? = defaultAction(n, arg)

    override fun visit(n: Decl.Import, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Include, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.SemanticTy, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.TyAlias, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Struct, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Enum, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Annotation, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Action, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Automaton, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Function, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Variable, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.State, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Shift, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Constructor, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Destructor, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Proc, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: Decl.Pred, arg: A): Decl? = defaultAction(n, arg)

    override fun visit(n: QualifiedTyName, arg: A): QualifiedTyName? = defaultAction(n, arg)

    override fun visit(n: QualifiedFunctionName, arg: A): QualifiedFunctionName? = defaultAction(n, arg)

    override fun visit(n: SemanticTyEnumValue, arg: A): SemanticTyEnumValue? = defaultAction(n, arg)

    override fun visit(n: SemanticTyKind.Simple, arg: A): SemanticTyKind? = defaultAction(n, arg)

    override fun visit(n: SemanticTyKind.Enumerated, arg: A): SemanticTyKind? = defaultAction(n, arg)

    override fun visit(n: TyConstraint, arg: A): TyConstraint? = defaultAction(n, arg)

    override fun visit(n: EnumVariant, arg: A): EnumVariant? = defaultAction(n, arg)

    override fun visit(n: AnnotationParam, arg: A): AnnotationParam? = defaultAction(n, arg)

    override fun visit(n: ActionParam, arg: A): ActionParam? = defaultAction(n, arg)

    override fun visit(n: FunctionParam, arg: A): FunctionParam? = defaultAction(n, arg)

    override fun visit(n: Contract.Requires, arg: A): Contract? = defaultAction(n, arg)

    override fun visit(n: Contract.Ensures, arg: A): Contract? = defaultAction(n, arg)

    override fun visit(n: Contract.Assigns, arg: A): Contract? = defaultAction(n, arg)

    override fun visit(n: FunctionBody, arg: A): FunctionBody? = defaultAction(n, arg)

    override fun visit(n: Expr.PrimitiveLit, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.ArrayLit, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.SetLit, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.ProcCall, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.ActionCall, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.Instantiate, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.Name, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.Prev, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.Field, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.Deref, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.Index, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.HasConcept, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.Cast, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.TyCompare, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.Unary, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Expr.Binary, arg: A): Expr? = defaultAction(n, arg)

    override fun visit(n: Pred.Block, arg: A): Pred? = defaultAction(n, arg)

    override fun visit(n: Pred.Named, arg: A): Pred? = defaultAction(n, arg)

    override fun visit(n: Pred.Decl, arg: A): Pred? = defaultAction(n, arg)

    override fun visit(n: Pred.If, arg: A): Pred? = defaultAction(n, arg)

    override fun visit(n: Pred.Expr, arg: A): Pred? = defaultAction(n, arg)

    override fun visit(n: IntLit.I8, arg: A): IntLit? = defaultAction(n, arg)

    override fun visit(n: IntLit.I16, arg: A): IntLit? = defaultAction(n, arg)

    override fun visit(n: IntLit.I32, arg: A): IntLit? = defaultAction(n, arg)

    override fun visit(n: IntLit.I64, arg: A): IntLit? = defaultAction(n, arg)

    override fun visit(n: IntLit.U8, arg: A): IntLit? = defaultAction(n, arg)

    override fun visit(n: IntLit.U16, arg: A): IntLit? = defaultAction(n, arg)

    override fun visit(n: IntLit.U32, arg: A): IntLit? = defaultAction(n, arg)

    override fun visit(n: IntLit.U64, arg: A): IntLit? = defaultAction(n, arg)

    override fun visit(n: FloatLit.F32, arg: A): FloatLit? = defaultAction(n, arg)

    override fun visit(n: FloatLit.F64, arg: A): FloatLit? = defaultAction(n, arg)

    override fun visit(n: PrimitiveLit.Int, arg: A): PrimitiveLit? = defaultAction(n, arg)

    override fun visit(n: PrimitiveLit.Float, arg: A): PrimitiveLit? = defaultAction(n, arg)

    override fun visit(n: PrimitiveLit.String, arg: A): PrimitiveLit? = defaultAction(n, arg)

    override fun visit(n: PrimitiveLit.Char, arg: A): PrimitiveLit? = defaultAction(n, arg)

    override fun visit(n: PrimitiveLit.Bool, arg: A): PrimitiveLit? = defaultAction(n, arg)

    override fun visit(n: PrimitiveLit.Null, arg: A): PrimitiveLit? = defaultAction(n, arg)

    override fun visit(n: Stmt.Decl, arg: A): Stmt? = defaultAction(n, arg)

    override fun visit(n: Stmt.If, arg: A): Stmt? = defaultAction(n, arg)

    override fun visit(n: Stmt.Assign, arg: A): Stmt? = defaultAction(n, arg)

    override fun visit(n: Stmt.Cancel, arg: A): Stmt? = defaultAction(n, arg)

    override fun visit(n: Stmt.Expr, arg: A): Stmt? = defaultAction(n, arg)

    override fun visit(n: TyExpr.PrimitiveLit, arg: A): TyExpr? = defaultAction(n, arg)

    override fun visit(n: TyExpr.Name, arg: A): TyExpr? = defaultAction(n, arg)

    override fun visit(n: TyExpr.Pointer, arg: A): TyExpr? = defaultAction(n, arg)

    override fun visit(n: TyExpr.Intersection, arg: A): TyExpr? = defaultAction(n, arg)

    override fun visit(n: TyExpr.Union, arg: A): TyExpr? = defaultAction(n, arg)

    override fun visit(n: FullName, arg: A): FullName? = defaultAction(n, arg)

    override fun visit(n: Name, arg: A): Name? = defaultAction(n, arg)

    override fun visit(n: TyArg.TyExpr, arg: A): TyArg? = defaultAction(n, arg)

    override fun visit(n: TyArg.Wildcard, arg: A): TyArg? = defaultAction(n, arg)

    override fun visit(n: ConstructorArg.State, arg: A): ConstructorArg? = defaultAction(n, arg)

    override fun visit(n: ConstructorArg.Var, arg: A): ConstructorArg? = defaultAction(n, arg)

    override fun visit(n: Generic, arg: A): Generic? = defaultAction(n, arg)
}
