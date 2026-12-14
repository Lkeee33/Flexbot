package com.getkeepsafe.relinker;

/* JADX INFO: loaded from: classes5.dex */
public final class SystemLibraryLoader {
    public final String mapLibraryName(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }
}
