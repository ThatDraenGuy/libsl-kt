import libsl.api.LibSl
import libsl.api.ast.AnnotationArg
import libsl.api.ast.BinOp
import libsl.api.ast.Decl
import libsl.api.ast.Expr
import libsl.api.ast.Name
import libsl.api.visitor.TransformingVisitorAdapter


fun main() {
    val libsl = LibSl()
    val file = libsl.parseFile("test", """
libsl "2.0.0";

library contract_pred;

fun test() {
    // expression predicate.
    ensures x == 10;

    // named contract.
    requires spam: 2 * 2 == 4;

    // if predicate.
    ensures if (x > 10) {
        y > 10;
    }

    // block predicate.
    ensures {
        // nested block predicate.
        {
            x > 10;
            y < 10;
        }

        // named predicate.
        foo: x > 10;

        // if predicate.
        if (x > 10) {
            // empty body.
        }

        // if predicate with else-branches.
        if (x > 0) {
            y > 0;
        } else if (y > 0) {
            z > 0;
        } else {
            x < 0;
        }

        // variable declaration.
        val x: int = 42;
    }
}
    """.trimIndent()
    )

    file.accept(object: TransformingVisitorAdapter<Unit>() {
        override fun visit(n: Decl.Function, arg: Unit): Decl? {
            super.visit(n, arg)
            if (n.name.name == "test") {
                return n.copy(name = Name("untest"))
            }
            return null
        }

        override fun visit(n: Expr.Binary, arg: Unit): Expr? {
            super.visit(n, arg)
            return when(n.op) {
                BinOp.LT -> n.copy(op = BinOp.GT)
                BinOp.GT -> n.copy(op = BinOp.LT)
                else -> null
            }
        }
    }, Unit)

    for (node in file.value.decls) {
        when(val value = node.value) {
            is Decl.Function -> println(value.name.name)
            else -> {}
        }
    }
}