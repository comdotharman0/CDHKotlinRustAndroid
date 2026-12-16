package com.cdh.kotlinrust

object NativeBridge {
    fun coreVersion(): Int {
        System.loadLibrary("rust_jni")
        return nativeCoreVersion()
    }

    private external fun nativeCoreVersion(): Int
}
