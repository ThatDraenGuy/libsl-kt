package libsl.api.ast

import libsl.api.visitor.GenericVisitor
import libsl.api.visitor.Visitable
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty


sealed interface ASTNode<T: RootNode>: Node {
    val loc: Loc
    val value: T
    fun transform(f: (T) -> T)
}



sealed interface Node: Visitable {
    fun children(): Sequence<Node>
}

sealed interface RootNode: Node

typealias AnnotationNode = ASTNode<Annotation>
typealias DeclNode = ASTNode<Decl>
typealias ExprNode = ASTNode<Expr>
typealias FileNode = ASTNode<File>
typealias PredNode = ASTNode<Pred>
typealias StmtNode = ASTNode<Stmt>
typealias TyExprNode = ASTNode<TyExpr>


internal data class FfiData<T>(val value: T, val loc: Loc)

internal class ASTNodeImpl<T: RootNode>(
    getter: (id: ULong) -> FfiData<T>,
    setter: (ASTNode<T>) -> Unit,
    val ffiId: ULong
): ASTNode<T> {
    var data: FfiData<T> by FfiDelegate(getter, setter)
    override val loc: Loc
        get() = data.loc
    override var value: T
        get() = data.value
        set(value) {
            data = FfiData(value, Loc.Synthetic)
        }

    override fun transform(f: (T) -> T) {
        val newValue = f(value)
        if (newValue != value) {
            value = newValue
        }
    }

    override fun children(): Sequence<Node> = value.children()
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = value.accept(v, arg)
}

internal val ASTNode<*>.ffiId: ULong
    get() = (this as ASTNodeImpl<*>).ffiId




internal class FfiDelegate<T: RootNode>(val getter: (ULong) -> FfiData<T>, val setter: (ASTNode<T>) -> Unit): ReadWriteProperty<ASTNode<T>, FfiData<T>> {
    var value: FfiData<T>? = null
    override fun getValue(thisRef: ASTNode<T>, property: KProperty<*>): FfiData<T> = value ?: getter(thisRef.ffiId)

    override fun setValue(thisRef: ASTNode<T>, property: KProperty<*>, value: FfiData<T>) {
        this.value = value
        setter(thisRef)
    }
}






