package libsl.api.ast

import libsl.api.visitor.GenericVisitor
import libsl.api.visitor.TransformingVisitor
import kotlin.sequences.orEmpty
import kotlin.sequences.plus

sealed class Decl: RootNode<Decl>() {
    /**
     * An import declaration.
     */
    data class Import(
        /**
         * An interpreted import path.
         */
        val path: String
    ): Decl() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * An include declaration.
     */
    data class Include(
        /**
         * An uninterpreted include path.
         */
        val path: String
    ): Decl() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }

    /**
     * A semantic type declared in a `types` section.
     */
    data class SemanticTy(
        /**
         * A list of annotations for this declaration.
         */
        val annotations: List<AnnotationNode>,

        /**
         * The name of the semantic type.
         */
        val tyName: QualifiedTyName,

        /**
         * The underlying type representation.
         */
        val realTy: TyExprNode,

        /**
         * The specific kind of semantic type.
         */
        val kind: SemanticTyKind
    ): Decl() {
        init {
            attachNode(tyName, { this.copy(tyName = it) })
            attachNode(kind, { this.copy(kind = it) })
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = annotations.asSequence() + sequenceOf(tyName, realTy, kind)
    }

    /**
     * A type alias declaration.
     */
    data class TyAlias(
        /**
         * A list of annotations for this declaration.
         */
        val annotations: List<AnnotationNode>,

        /**
         * The alias's name.
         */
        val tyName: QualifiedTyName,

        /**
         * The type represented by this alias.
         */
        val tyExpr: TyExprNode
    ): Decl() {
        init {
            attachNode(tyName) { this.copy(tyName = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = annotations.asSequence() + sequenceOf(tyName, tyExpr)
    }

    /**
     * A structure type declaration.
     */
    data class Struct(
        /**
         * A list of annotations for this declaration.
         */
        val annotations: List<AnnotationNode>,
        /**
         * The declared type's name.
         */
        val tyName: QualifiedTyName,

        /**
         * The type expression specified after the `is` keyword in the type declaration.
         */
        val isTy: TyExprNode?,

        /**
         * The type expressions specified after the `for` keyword in the type declaration.
         */
        val forTys: List<TyExprNode>,

        /**
         * Type parameter constraints, specified in a `where`-clause.
         */
        val tyConstraints: List<TyConstraint>,

        /**
         * Entities (variables, functions, and procedures) defined as members of this type.
         */
        val decls: List<DeclNode>
    ): Decl() {
        init {
            attachNode(tyName) { this.copy(tyName = it) }
            attachNodeList(Struct::tyConstraints) { this.copy(tyConstraints = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = annotations.asSequence() +
                sequenceOf(tyName) +
                isTy?.let(::sequenceOf).orEmpty() +
                forTys.asSequence() +
                tyConstraints.asSequence() +
                decls.asSequence()
    }

    /**
     * An enum type declaration.
     */
    data class Enum(
        /**
         * A list of annotations for this declaration.
         */
        val annotations: List<AnnotationNode>,

        /**
         * The declared type's name.
         */
        val tyName: QualifiedTyName,

        /**
         * Possible values of the type.
         */
        val variants: List<EnumVariant>
    ): Decl() {
        init {
            attachNode(tyName) { this.copy(tyName = it) }
            attachNodeList(Enum::variants) { this.copy(variants = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = annotations.asSequence() + sequenceOf(tyName) + variants.asSequence()
    }

    /**
     * An annotation declaration.
     */
    data class Annotation(
        /**
         * The name of the annotation.
         */
        val name: Name,

        /**
         * A list of parameters declared for this annotation.
         */
        val params: List<AnnotationParam>
    ): Decl() {
        init {
            attachNode(name) { this.copy(name = it) }
            attachNodeList(Annotation::params) { this.copy(params = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(name) + params.asSequence()
    }

    /**
     * An action declaration.
     */
    data class Action(
        /**
         * A list of annotations for this declaration.
         */
        val annotations: List<AnnotationNode>,
        /**
         * The name of the action.
         */
        val name: Name,
        /**
         * A list of type parameter (generic) declarations.
         */
        val generics: List<Generic>,
        /**
         * A list of parameters declared for this action.
         */
        val params: List<ActionParam>,
        /**
         * The action's return type.
         */
        val retTyExpr: TyExprNode?,

        /**
         * Type parameter constraints, specified in a `where`-clause.
         */
        val tyConstraints: List<TyConstraint>
    ): Decl() {
        init {
            attachNode(name) { this.copy(name = it) }
            attachNodeList(Action::generics) { this.copy(generics = it) }
            attachNodeList(Action::params) { this.copy(params = it) }
            attachNodeList(Action::tyConstraints) { this.copy(tyConstraints = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = annotations.asSequence() +
                sequenceOf(name) +
                generics.asSequence() +
                params.asSequence() +
                retTyExpr?.let(::sequenceOf).orEmpty() +
                tyConstraints.asSequence()
    }

    /**
     * An automaton declaration.
     */
    data class Automaton(
        /**
         * A list of annotations for this declaration.
         */
        val annotations: List<AnnotationNode>,

        /**
         * Whether this is an automaton concept declaration.
         */
        val isConcept: Boolean,

        /**
         * The name of the automaton, possibly qualified with type parameter (generic) declarations.
         */
        val name: QualifiedTyName,

        /**
         * Automaton constructor variable declarations.
         */
        val constructorVariables: List<DeclNode>,

        /**
         * The type modeled by this automaton.
         */
        val tyExpr: TyExprNode,

        /**
         * A list of concepts implemented by this automaton.
         */
        val implementedConcepts: List<Name>,

        /**
         * Type parameter constraints, specified in a `where`-clause.
         */
        val tyConstraints: List<TyConstraint>,

        /**
         * Entities defined as members of this automaton.
         */
        val decls: List<DeclNode>
    ): Decl() {
        init {
            attachNode(name) { this.copy(name = it) }
            attachNodeList(Automaton::implementedConcepts) { this.copy(implementedConcepts = it) }
            attachNodeList(Automaton::tyConstraints) { this.copy(tyConstraints = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = annotations.asSequence() +
                sequenceOf(name) +
                constructorVariables.asSequence() +
                sequenceOf(tyExpr) +
                implementedConcepts.asSequence() +
                tyConstraints.asSequence() +
                decls.asSequence()
    }

    /**
     * A function declaration.
     */
    data class Function(
        /**
         * A list of annotations for this declaration.
         */
        val annotations: List<AnnotationNode>,

        /**
         * Whether the function has a `static` modifier.
         */
        val isStatic: Boolean,

        /**
         * If present, signifies an extension function for an automaton with the specified name.
         */
        val extensionFor: FullName?,

        /**
         * Whether the function is a method (uses `*.` in its name).
         */
        val isMethod: Boolean,

        /**
         * The function's name.
         */
        val name: Name,

        /**
         * A list of type parameter (generic) declarations.
         */
        val generics: List<Generic>,

        /**
         * A list of the function's parameters.
         */
        val params: List<FunctionParam>,

        /**
         * The function's return type.
         */
        val retTyExpr: TyExprNode?,

        /**
         * Type parameter constraints, specified in a `where`-clause.
         */
        val tyConstraints: List<TyConstraint>,

        /**
         * The function's body.
         */
        val body: FunctionBody?
    ): Decl() {
        init {
            attachNode(extensionFor) { this.copy(extensionFor = it) }
            attachNode(name) { this.copy(name = it) }
            attachNodeList(Function::generics) { this.copy(generics = it) }
            attachNodeList(Function::params) { this.copy(params = it) }
            attachNodeList(Function::tyConstraints) { this.copy(tyConstraints = it) }
            attachNode(body) { this.copy(body = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = annotations.asSequence() +
                extensionFor?.let(::sequenceOf).orEmpty() +
                sequenceOf(name) +
                generics.asSequence() +
                params.asSequence() +
                retTyExpr?.let(::sequenceOf).orEmpty() +
                tyConstraints.asSequence() +
                body?.let(::sequenceOf).orEmpty()
    }

    /**
     * A variable declaration.
     */
    data class Variable(
        /**
         * A list of annotations for this declaration.
         */
        val annotations: List<AnnotationNode>,

        /**
         * The kind of variable: `var` or `val`.
         */
        val kind: VariableKind,

        /**
         * The name of the variable.
         */
        val name: Name,

        /**
         * The type of the variable.
         */
        val tyExpr: TyExprNode?,

        /**
         * An optional variable initializer expression.
         */
        val `init`: ExprNode?
    ): Decl() {
        init {
            attachNode(name) { this.copy(name = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = annotations.asSequence() +
                sequenceOf(name) +
                tyExpr?.let(::sequenceOf).orEmpty() +
                init?.let(::sequenceOf).orEmpty()
    }

    /**
     * An automaton state declaration.
     */
    data class State(
        /**
         * The kind of state declaration.
         */
        val kind: StateKind,

        /**
         * The name of the state.
         */
        val name: Name
    ): Decl() {
        init {
            attachNode(name) { this.copy(name = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(name)
    }

    /**
     * An automaton state transfer function declaration.
     */
    data class Shift(
        /**
         * A list of previous states covered by this declaration.
         */
        val from: List<Name>,

        /**
         * A target state for this declaration.
         */
        val to: Name,

        /**
         * A list of functions that trigger this transition.
         */
        val `by`: List<QualifiedFunctionName>
    ): Decl() {
        init {
            attachNodeList(Shift::from) { this.copy(from = it) }
            attachNode(to) { this.copy(to = it) }
            attachNodeList(Shift::by) { this.copy(by = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = from.asSequence() + sequenceOf(to) + by.asSequence()
    }

    /**
     * An automaton constructor declaration.
     */
    data class Constructor(
        /**
         * A list of annotations for this declaration.
         */
        val annotations: List<AnnotationNode>,

        /**
         * Whether the constructor is a method (uses `*.` in its name).
         */
        val isMethod: Boolean,

        /**
         * The constructor's name.
         */
        val name: Name?,

        /**
         * A list of the constructor's parameters.
         */
        val params: List<FunctionParam>,

        /**
         * The constructor's return type.
         */
        val retTyExpr: TyExprNode?,

        /**
         * The constructor's body.
         */
        val body: FunctionBody?,

        /**
         * The location of the `constructor` keyword (to refer succinctly to if `name` is `None`).
         */
        val kwLoc: Loc = Loc.Synthetic
    ): Decl() {
        init {
            attachNode(name) { this.copy(name = it) }
            attachNodeList(Constructor::params) { this.copy(params = it) }
            attachNode(body) { this.copy(body = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = annotations.asSequence() +
                name?.let(::sequenceOf).orEmpty() +
                params.asSequence() +
                retTyExpr?.let(::sequenceOf).orEmpty() +
                body?.let(::sequenceOf).orEmpty()
    }

    /**
     * An automaton destructor declaration.
     */
    data class Destructor(
        /**
         * A list of annotations for this declaration.
         */
        val annotations: List<AnnotationNode>,

        /**
         * Whether the destructor is a method (uses `*.` in its name).
         */
        val isMethod: Boolean,

        /**
         * The destructor's name.
         */
        val name: Name?,

        /**
         * A list of the destructor's parameters.
         */
        val params: List<FunctionParam>,

        /**
         * The destructor's return type.
         */
        val retTyExpr: TyExprNode?,

        /**
         * The destructor's body.
         */
        val body: FunctionBody?,

        /**
         * The location of the `destructor` keyword (to refer succinctly to if `name` is `None`).
         */
        val kwLoc: Loc = Loc.Synthetic
    ): Decl() {
        init {
            attachNode(name) { this.copy(name = it) }
            attachNodeList(Destructor::params) { this.copy(params = it) }
            attachNode(body) { this.copy(body = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = annotations.asSequence() +
                name?.let(::sequenceOf).orEmpty() +
                params.asSequence() +
                retTyExpr?.let(::sequenceOf).orEmpty() +
                body?.let(::sequenceOf).orEmpty()
    }

    /**
     * A procedure declaration.
     */
    data class Proc(
        /**
         * A list of annotations for this declaration.
         */
        val annotations: List<AnnotationNode>,

        /**
         * Whether the procedure is marked as `pure`.
         */
        val isPure: Boolean,

        /**
         * Whether the procedure is a method (uses `*.` in its name).
         */
        val isMethod: Boolean,

        /**
         * The procedure's name.
         */
        val name: Name,

        /**
         * A list of type parameter (generic) declarations.
         */
        val generics: List<Generic>,

        /**
         * A list of the procedure's parameters.
         */
        val params: List<FunctionParam>,

        /**
         * The procedure's return type.
         */
        val retTyExpr: TyExprNode?,

        /**
         * Type parameter constraints, specified in a `where`-clause.
         */
        val tyConstraints: List<TyConstraint>,

        /**
         * The procedure's body.
         */
        val body: FunctionBody?
    ): Decl() {
        init {
            attachNode(name) { this.copy(name = it) }
            attachNodeList(Proc::generics) { this.copy(generics = it) }
            attachNodeList(Proc::params) { this.copy(params = it) }
            attachNodeList(Proc::tyConstraints) { this.copy(tyConstraints = it) }
            attachNode(body) { this.copy(body = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = annotations.asSequence() +
                sequenceOf(name) +
                generics.asSequence() +
                params.asSequence() +
                retTyExpr?.let(::sequenceOf).orEmpty() +
                tyConstraints.asSequence() +
                body?.let(::sequenceOf).orEmpty()
    }

    /**
     * A predicate declaration.
     */
    data class Pred(
        /**
         * A list of annotations for this declaration.
         */
        val annotations: List<AnnotationNode>,

        /**
         * The predicate's name.
         */
        val name: Name,

        /**
         * A list of type parameter (generic) declarations.
         */
        val generics: List<Generic>,

        /**
         * A list of the predicate's parameters.
         */
        val params: List<FunctionParam>,

        /**
         * Type parameter constraints, specified in a `where`-clause.
         */
        val tyConstraints: List<TyConstraint>,

        /**
         * The predicate's body.
         */
        val body: PredNode?
    ): Decl() {
        init {
            attachNode(name) { this.copy(name = it) }
            attachNodeList(Pred::generics) { this.copy(generics = it) }
            attachNodeList(Pred::params) { this.copy(params = it) }
            attachNodeList(Pred::tyConstraints) { this.copy(tyConstraints = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = annotations.asSequence() +
                sequenceOf(name) +
                generics.asSequence() +
                params.asSequence() +
                tyConstraints.asSequence() +
                body?.let(::sequenceOf).orEmpty()
    }
}

/**
 * The mutability of a variable.
 */

enum class VariableKind {

    /**
     * A mutable variable declaration (`var`).
     */
    VAR,
    /**
     * An immutable variable declaration (`val`).
     */
    VAL
}

/**
 * An enumeration of possible state declaration kinds.
 */
enum class StateKind {

    /**
     * An initial state declaration.
     */
    INITIAL,
    /**
     * A regular state declaration (neither initial nor final).
     */
    REGULAR,
    /**
     * A final state declaration.
     */
    FINAL
}

/**
 * A function name or its specific overload.
 */
data class QualifiedFunctionName (
    /**
     * The name of the function.
     */
    val name: Name,

    /**
     * Optional parameter type qualification to disambiguate overloads.
     */
    val params: List<TyExprNode>?
): Node<QualifiedFunctionName>() {
    init {
        attachNode(name) { this.copy(name = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = sequenceOf(name) + params?.let { it.asSequence().map { it } }.orEmpty()
}


/**
 * The body of a function.
 */
data class FunctionBody (
    /**
     * The function's contract specifications.
     */
    val contracts: List<Contract>,
    /**
     * A list of statements comprising the body of the function.
     */
    val stmts: List<StmtNode>
): Node<FunctionBody>() {
    init {
        attachNodeList(FunctionBody::contracts) { this.copy(contracts = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = contracts.asSequence() + stmts.asSequence().map { it }
}

/**
 * A function contract specification.
 */
sealed class Contract: Node<Contract>() {
    /**
     * A precondition specification.
     */
    data class Requires(
        /**
         * The contract predicate.
         */
        val pred: PredNode
    ): Contract() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(pred)
    }

    /**
     * A postcondition specification.
     */
    data class Ensures(
        /**
         * The contract predicate.
         */
        val pred: PredNode
    ): Contract() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = sequenceOf(pred)
    }

    /**
     * A write set specification.
     */
    data class Assigns(
        /**
         * The contract's name.
         */
        val name: Name?,

        /**
         * The contract expression.
         */
        val expr: ExprNode
    ): Contract() {
        init {
            attachNode(name) { this.copy(name = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = name?.let(::sequenceOf).orEmpty() + sequenceOf(expr)
    }
}

/**
 * A function parameter declaration.
 */
data class FunctionParam (
    /**
     * A list of annotations for this parameter declaration.
     */
    val annotations: List<AnnotationNode>,

    /**
     * The name of the parameter.
     */
    val name: Name,

    /**
     * The type of the parameter.
     */
    val tyExpr: TyExprNode
): Node<FunctionParam>() {
    init {
        attachNode(name) { this.copy(name = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = annotations.asSequence().map { it } + sequenceOf(name, tyExpr)
}

/**
 * An action parameter.
 */
data class ActionParam (
    /**
     * A list of annotations for this parameter declaration.
     */
    val annotations: List<AnnotationNode>,

    /**
     * The name of the parameter.
     */
    val name: Name,

    /**
     * The type of the parameter.
     */
    val tyExpr: TyExprNode
): Node<ActionParam>() {
    init {
        attachNode(name) { this.copy(name = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = annotations.asSequence().map { it } + sequenceOf(name, tyExpr)
}

/**
 * An annotation parameter.
 */
data class AnnotationParam (
    /**
     * The name of the parameter.
     */
    val name: Name,

    /**
     * The type of the parameter.
     */
    val tyExpr: TyExprNode,

    /**
     * The default value for the parameter.
     */
    val default: ExprNode?
): Node<AnnotationParam>() {
    init {
        attachNode(name) { this.copy(name = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = sequenceOf(name, tyExpr) + default?.let{ sequenceOf(it) }.orEmpty()
}

/**
 * An enum type variant.
 */
data class EnumVariant (
    /**
     * The name of the variant.
     */
    val name: Name,
    /**
     * The value of the variant.
     */
    val `value`: IntLit,

    /**
     * The [`Loc`] associated with the value expression.
     */
    val valueLoc: Loc = Loc.Synthetic
): Node<EnumVariant>() {
    init {
        attachNode(name) { this.copy(name = it) }
        attachNode(value) { this.copy(value = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = sequenceOf(name, value)
}

/**
 * A constraint on a type parameter.
 */
data class TyConstraint (
    /**
     * The name of the type parameter bounded by this constraint.
     */
    val `param`: Name,

    /**
     * The bound for the type parameter.
     */
    val bound: TyExprNode
): Node<TyConstraint>() {
    init {
        attachNode(param) { this.copy(param = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = sequenceOf(param, bound)
}

/**
 * An enumeration of possible semantic type kinds.
 */
sealed class SemanticTyKind: Node<SemanticTyKind>() {

    /**
     * A simple semantic type.
     */
    class Simple: SemanticTyKind() {
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = emptySequence()
    }


    /**
     * A semantic type with enumerated named values.
     */
    data class Enumerated(
        val values: List<SemanticTyEnumValue>
    ): SemanticTyKind() {
        init {
            attachNodeList(Enumerated::values) { this.copy(values = it) }
        }
        override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
        override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
        override fun children(): Sequence<Node<*>> = values.asSequence()
    }
}

/**
 * A named value of an enumerated semantic type.
 */
data class SemanticTyEnumValue (
    /**
     * The name of the semantic type's value.
     */
    val name: Name,

    /**
     * The underlying value represented by this entry.
     */
    val expr: ExprNode
): Node<SemanticTyEnumValue>() {
    init {
        attachNode(name) { this.copy(name = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = sequenceOf(name, expr)
}

/**
 * A type name qualified with type parameter declarations.
 */
data class QualifiedTyName (
    /**
     * The name of the type.
     */
    val tyName: FullName,
    /**
     * A list of type parameter (generic) declarations.
     */
    val generics: List<Generic>
): Node<QualifiedTyName>() {
    init {
        attachNode(tyName) { this.copy(tyName = it) }
        attachNodeList(QualifiedTyName::generics) { this.copy(generics = it) }
    }
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = v.visit(this, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = this.transform { v.visit(it, arg) }
    override fun children(): Sequence<Node<*>> = sequenceOf(tyName) + generics.asSequence()
}