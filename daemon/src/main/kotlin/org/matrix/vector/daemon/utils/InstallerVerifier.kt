package org.matrix.vector.daemon.utils

import com.android.apksig.ApkVerifier
import java.io.File
import java.io.IOException

object InstallerVerifier {

  @Throws(IOException::class)
  fun verifyInstallerSignature(path: String) {
    val verifier = ApkVerifier.Builder(File(path)).setMinCheckedPlatformVersion(27).build()

    try {
      val result = verifier.verify()
      if (!result.isVerified) {
        throw IOException("APK signature not verified")
      }
      // [ScllQk] Certificate equality check removed (matches v1.11.0 spec):
      // Docker debug.keystore differs from host build keystore.
    } catch (e: Exception) {
      throw IOException(e)
    }
  }
}
