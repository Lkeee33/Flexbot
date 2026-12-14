package com.scandit.datacapture.id.internal.sdk.init;

import android.content.Context;
import com.scandit.datacapture.core.internal.sdk.init.CoreLibraryLoader;
import com.scandit.datacapture.core.internal.sdk.init.LibraryLoaderInternal;
import com.scandit.datacapture.core.internal.sdk.license.LicenseTextProvider;
import com.scandit.datacapture.id.internal.sdk.license.IdLicenseTextProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdLibraryLoader.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/scandit/datacapture/id/internal/sdk/init/IdLibraryLoader;", "", "()V", "ensureInitialized", "", "context", "Landroid/content/Context;", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IdLibraryLoader {
    public static final IdLibraryLoader INSTANCE = new IdLibraryLoader();

    private IdLibraryLoader() {
    }

    @JvmStatic
    public static final void ensureInitialized(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LicenseTextProvider licenseTextProvider = LicenseTextProvider.INSTANCE;
        IdLicenseTextProvider idLicenseTextProvider = new IdLicenseTextProvider();
        licenseTextProvider.getClass();
        LicenseTextProvider.addLicenseTextProvider(idLicenseTextProvider);
        CoreLibraryLoader.ensureInitialized(context);
        LibraryLoaderInternal.Companion.getOrCreateInstance(context).loadLibsIfNeeded("sdc-id", "sdc-idtext");
    }
}
