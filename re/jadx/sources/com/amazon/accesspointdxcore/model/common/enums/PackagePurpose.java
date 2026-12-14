package com.amazon.accesspointdxcore.model.common.enums;

/* JADX INFO: loaded from: classes22.dex */
public enum PackagePurpose {
    PACKAGE_DELIVERY,
    PACKAGE_PICKUP,
    PACKAGE_REDIRECT;

    @Override // java.lang.Enum
    public String toString() {
        return "PackagePurpose." + name();
    }
}
