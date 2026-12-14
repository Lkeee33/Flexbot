package com.amazon.accesspointdxcore.modules.odin.modulemanager.exceptions;

/* JADX INFO: loaded from: classes22.dex */
public class ModuleDiscoveryException extends Exception {
    private final ModuleDiscoveryErrorCode errorCode;

    public ModuleDiscoveryException(String str, Throwable th, ModuleDiscoveryErrorCode moduleDiscoveryErrorCode) {
        super(str, th);
        this.errorCode = moduleDiscoveryErrorCode;
    }

    public ModuleDiscoveryErrorCode getErrorCode() {
        return this.errorCode;
    }
}
