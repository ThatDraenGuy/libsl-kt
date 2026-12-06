package libsl.api.bridge

import libsl.api.Registry
import libsl.api.ast.FfiData
import libsl.api.ast.File
import libsl.api.ast.FileNode
import libsl.api.ast.Header
import libsl.api.ast.ffiId
import libsl.native.File as FfiFile
import libsl.native.Header as FfiHeader

internal fun FileNode.toFfi(): FfiFile = FfiFile(
    this.loc.toFfi(),
    this.value.header?.toFfi(),
    this.value.decls.map { it.ffiId }
)

internal fun Header.toFfi(): FfiHeader = FfiHeader(
    this.loc.toFfi(),
    this.libslVersion,
    this.libraryName,
    this.version,
    this.language,
    this.url
)


internal fun FfiFile.toDomain(registry: Registry): FfiData<File> = FfiData(
    File(
        this.header?.toDomain(registry),
        this.decls.map { registry.getDecl(it) }
    ),
    this.loc.toDomain(registry)
)

internal fun FfiHeader.toDomain(registry: Registry): Header = Header(
    this.libslVersion,
    this.libraryName,
    this.version,
    this.language,
    this.url,
    this.loc.toDomain(registry),
)