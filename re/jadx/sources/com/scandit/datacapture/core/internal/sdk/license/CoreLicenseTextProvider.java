package com.scandit.datacapture.core.internal.sdk.license;

import com.scandit.datacapture.core.internal.sdk.capture.NativeOpenSourceSoftwareLicenseInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/license/CoreLicenseTextProvider;", "Lcom/scandit/datacapture/core/internal/sdk/license/ModuleLicenseTextProvider;", "<init>", "()V", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class CoreLicenseTextProvider implements ModuleLicenseTextProvider {
    @Override // com.scandit.datacapture.core.internal.sdk.license.ModuleLicenseTextProvider
    public final String getId() {
        return "Core-Module";
    }

    @Override // com.scandit.datacapture.core.internal.sdk.license.ModuleLicenseTextProvider
    public final String getLicenseText() {
        String licenseText = NativeOpenSourceSoftwareLicenseInfo.getLicenseText();
        Intrinsics.checkNotNullExpressionValue(licenseText, "getLicenseText(...)");
        return licenseText;
    }
}
