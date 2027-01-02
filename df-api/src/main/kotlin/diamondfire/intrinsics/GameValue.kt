package diamondfire.values

import diamondfire.intrinsics.annotations.NoExport

@NoExport
internal external fun <T> gval(type: String, target: String): T

@NoExport
internal external fun <T> bvar(name: String, bucket: String): T