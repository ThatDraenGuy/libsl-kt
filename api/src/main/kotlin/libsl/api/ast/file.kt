package libsl.api.ast


/**
 * A single LibSL file.
 */
data class File(
    /**
     * The LibSL header declaration.
     */
    val header: Header?,
    /**
     * The top-level declarations in the file.
     */
    val decls: List<DeclNode>
): ASTNodeValue


/**
 * A LibSL header declaration.
 */
data class Header (
    /**
     * The specified LibSL version.
     *
     * LibSL export requires this to be a valid LibSL string.
     */
    val libslVersion: String,

    /**
     * The name of the library described by this specification.
     *
     * LibSL export requires this to be a valid LibSL identifier.
     */
    val libraryName: String,

    /**
     * The version of the library described by this specification.
     *
     * LibSL export requires this to be a valid LibSL string.
     */
    val version: String?,

    /**
     * The language the library described by this specification is implemented in.
     *
     * LibSL export requires this to be a valid LibSL string.
     */
    val language: String?,

    /**
     * The URL to the library.
     *
     * LibSL export requires this to be a valid LibSL string. Otherwise, no requirements on URL
     * validity are imposed.
     */
    val url: String?,

    /**
     * The header's location in the source text.
     */
    val loc: Loc = Loc.Synthetic
)