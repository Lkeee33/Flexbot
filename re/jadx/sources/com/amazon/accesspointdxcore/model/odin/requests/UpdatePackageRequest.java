package com.amazon.accesspointdxcore.model.odin.requests;

import com.amazon.accesspointdxcore.model.common.PackageStatus;

/* JADX INFO: loaded from: classes22.dex */
public class UpdatePackageRequest implements OdinRequest {
    PackageStatus packageStatus;
    String scannableId;

    public UpdatePackageRequest(String str, PackageStatus packageStatus) {
        if (str == null) {
            throw new NullPointerException("scannableId is marked non-null but is null");
        }
        if (packageStatus == null) {
            throw new NullPointerException("packageStatus is marked non-null but is null");
        }
        this.scannableId = str;
        this.packageStatus = packageStatus;
    }

    public PackageStatus getPackageStatus() {
        return this.packageStatus;
    }

    public String getScannableId() {
        return this.scannableId;
    }
}
