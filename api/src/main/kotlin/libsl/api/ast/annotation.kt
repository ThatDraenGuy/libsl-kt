package libsl.api.ast

/**
 * An annotation use.
 */
data class Annotation(
    /**
     * The name of the annotation.
     */
    val name: Name,

    /**
     * A list of arguments to this annotation.
     */
    val args: List<AnnotationArg>
): ASTNodeValue

/**
 * An annotation argument supplied at the point of an annotation's use.
 */
data class AnnotationArg (
    /**
     * The name of the parameter.
     */
    val name: Name?,

    /**
     * The argument expression.
     */
    val expr: ExprNode

)