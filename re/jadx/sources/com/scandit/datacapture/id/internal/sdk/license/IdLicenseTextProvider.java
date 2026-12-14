package com.scandit.datacapture.id.internal.sdk.license;

import com.scandit.datacapture.core.internal.sdk.license.ModuleLicenseTextProvider;
import com.scandit.datacapture.id.internal.module.capture.NativeIdOpenSourceSoftwareLicenseInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdLicenseTextProvider.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/internal/sdk/license/IdLicenseTextProvider;", "Lcom/scandit/datacapture/core/internal/sdk/license/ModuleLicenseTextProvider;", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IdLicenseTextProvider implements ModuleLicenseTextProvider {
    @Override // com.scandit.datacapture.core.internal.sdk.license.ModuleLicenseTextProvider
    public final String getId() {
        return "Id-Module";
    }

    @Override // com.scandit.datacapture.core.internal.sdk.license.ModuleLicenseTextProvider
    public final String getLicenseText() {
        String licenseText = NativeIdOpenSourceSoftwareLicenseInfo.getLicenseText();
        Intrinsics.checkNotNullExpressionValue(licenseText, "getLicenseText(...)");
        return licenseText;
    }
}
