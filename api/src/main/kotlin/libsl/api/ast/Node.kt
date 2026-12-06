package libsl.api.ast

import libsl.api.visitor.GenericVisitor
import libsl.api.visitor.TransformingVisitor
import libsl.api.visitor.Visitable
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty
import kotlin.reflect.KProperty1


//sealed interface NodeRef<T: RootNode<T>>: Node {
//    val loc: Loc
//    val value: T
//    fun<F: T> transform(f: (F) -> T?)
//}

sealed class Node<This: Node<This>>: Visitable {
    internal var transformCallback: ((This) -> Unit)? = null
        set(value) {
            if (value == null) {
                throw RuntimeException() //TODO exception type
            }
            field = value
        }

    abstract fun children(): Sequence<Node<*>>
}


sealed class RootNode<This: RootNode<This>>: Node<This>() {
    internal var owner: NodeRef<This>? = null
        get() = field
        set(value) {
            if (value == null) {
                throw RuntimeException() //TODO exception type
            }
            field = value
            this.transformCallback = {
                value.performTransform(it)
            }
        }
}


fun<T: Node<T>, F: T> F.transform(f: (F) -> T?) {
    f(this)?.let { newValue ->
        transformCallback?.let { it(newValue) } ?: throw RuntimeException() //TODO exception type
    }
}


internal fun<P: Node<P>, T: P, F: Node<F>> T.attachNode(prop: F?, replace: T.(F) -> T) {
    prop?.transformCallback = { item ->
        transform { it.replace(item) }
    }
}

internal fun<PT: Node<PT>, T: PT, F: Node<F>> T.attachNodeList(prop: KProperty1<T, List<F>?>, replace: T.(List<F>) -> T) {
    prop.get(this)?.let { items ->
        for (i in 0..<items.size) {
            items[i].transformCallback = { newItem ->
                transform {
                    val newItems = prop.get(it)?.toMutableList() ?: mutableListOf()
                    newItems[i] = newItem
                    it.replace(newItems)
                }
            }
        }
    }

}



typealias AnnotationNode = NodeRef<Annotation>
typealias DeclNode = NodeRef<Decl>
typealias ExprNode = NodeRef<Expr>
typealias FileNode = NodeRef<File>
typealias PredNode = NodeRef<Pred>
typealias StmtNode = NodeRef<Stmt>
typealias TyExprNode = NodeRef<TyExpr>


internal data class FfiData<T>(val value: T, val loc: Loc)

class NodeRef<T: RootNode<T>> internal constructor (
    getter: (id: ULong) -> FfiData<T>,
    setter: (NodeRef<T>) -> Unit,
    internal val ffiId: ULong,
    value: T? = null
): Node<T>() {
    init {
        value?.owner = this
    }

    internal var data: FfiData<T> by FfiDelegate({
        val data = getter(it)
        data.value.owner = this
        return@FfiDelegate data
    }, setter, value?.let{ FfiData(it, Loc.Synthetic) })
    val loc: Loc
        get() = data.loc
    var value: T
        get() = data.value
        internal set(value) {
            data = FfiData(value, Loc.Synthetic)
        }

    fun performTransform(newValue: T) {
        if (newValue != value) {
            value = newValue
        }
    }

    override fun children(): Sequence<Node<*>> = value.children()
    override fun <R, A> accept(v: GenericVisitor<R, A>, arg: A): R = value.accept(v, arg)
    override fun <A> accept(v: TransformingVisitor<A>, arg: A) = value.accept(v, arg)
}

//internal val NodeRef<*>.ffiId: ULong
//    get() = (this as NodeRefImpl<*>).ffiId




internal class FfiDelegate<T: RootNode<T>>(
    val getter: (ULong) -> FfiData<T>,
    val setter: (NodeRef<T>) -> Unit,
    var value: FfiData<T>? = null
): ReadWriteProperty<NodeRef<T>, FfiData<T>> {
    override fun getValue(thisRef: NodeRef<T>, property: KProperty<*>): FfiData<T> = value ?: getter(thisRef.ffiId)

    override fun setValue(thisRef: NodeRef<T>, property: KProperty<*>, value: FfiData<T>) {
        this.value = value
        setter(thisRef)
    }
}






