import libsl.api.LibSl
import libsl.api.ast.Decl
import libsl.api.ast.Name
import libsl.api.ast.StateKind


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

//    for (node in file.value.decls) {
//        node.transform { when(it) {
//            is Decl.Function if(it.name.name == "test") -> it.copy(name = Name("untest"))
//            else -> it
//        } }
//    }

    file.transform {
        val decls = it.decls.toMutableList()
        decls.addLast(libsl.createDecl(Decl.State(StateKind.FINAL, Name("test_state"))))
        it.copy(decls = decls)
    }

    for (node in file.value.decls) {
        when(val decl = node.value) {
            is Decl.State -> println(decl.name)
            is Decl.Function -> println(decl.name)
            else -> {
                println("other")
            }
        }
    }
}