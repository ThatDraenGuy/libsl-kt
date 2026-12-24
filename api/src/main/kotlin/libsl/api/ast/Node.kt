package libsl.api.ast

import libsl.api.Registry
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



sealed class Node: Visitable {
    internal var owner: RootNode? = null
    internal var parent: Node? = null

    internal fun attachParent(parent: Node) {
        if (this.parent != null) {
            throw RuntimeException() //TODO exception type
        }

        this.parent = parent
        parent.owner?.let(this::attachOwner)
    }
    internal open fun attachOwner(owner: RootNode) {
        this.owner = owner
    }

    internal fun detachParent() {
        if (this.parent == null) {
            throw RuntimeException() //TODO exception type
        }
        this.parent = null
        detachOwner()
    }
    internal open fun detachOwner() {
        this.owner = null
        children().forEach { it.detachOwner() }
    }

    abstract fun children(): Sequence<Node>
}

sealed class RootNode: Node() {
    init {
        owner = this
    }

    internal var registry: Registry? = null

    override fun attachOwner(owner: RootNode) {
        this.registry = owner.registry
    }
    override fun detachOwner() = Unit

    internal fun syncChanges() {
        registry?.let(::syncChanges)
    }
    internal abstract fun syncChanges(registry: Registry)
}

internal fun<T: Node> member(value: T): NodeFieldDelegate<T> = ChildNodeDelegate(value)
internal fun<T> member(value: T): NodeFieldDelegate<T> = NodeFieldDelegate(value)


internal open class NodeFieldDelegate<T>(protected var value: T): ReadWriteProperty<Node, T> {
    override fun getValue(thisRef: Node, property: KProperty<*>): T {
        return this.value
    }

    override fun setValue(thisRef: Node, property: KProperty<*>, value: T) {
        this.value = value
        thisRef.owner?.syncChanges()
    }

}

internal class ChildNodeDelegate<T: Node>(value: T): NodeFieldDelegate<T>(value) {
    override fun setValue(thisRef: Node, property: KProperty<*>, value: T) {
        this.value.detachParent()
        value.attachParent(thisRef)
        super.setValue(thisRef, property, value)
    }

}


class Test(name: Name) {

}

//sealed class Node<This: Node<This>>: Visitable {
//    internal var transformCallback: ((This) -> Unit)? = null
//        set(value) {
//            if (value == null) {
//                throw RuntimeException() //TODO exception type
//            }
//            field = value
//        }
//
//    abstract fun children(): Sequence<Node<*>>
//}
//
//
//sealed class RootNode<This: RootNode<This>>: Node<This>() {
//    internal var owner: NodeRef<This>? = null
//        get() = field
//        set(value) {
//            if (value == null) {
//                throw RuntimeException() //TODO exception type
//            }
//            field = value
//            this.transformCallback = {
//                value.performTransform(it)
//            }
//        }
//}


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






