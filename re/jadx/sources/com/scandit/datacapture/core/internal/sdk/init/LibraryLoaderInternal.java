package com.scandit.datacapture.core.internal.sdk.init;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.scandit.datacapture.core.internal.module.init.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public interface LibraryLoaderInternal {
    public static final Companion Companion = Companion.f7060a;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/init/LibraryLoaderInternal$Companion;", "", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f7060a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static /* synthetic */ e f7061b;

        private Companion() {
        }

        public final synchronized e getOrCreateInstance(Context context) {
            e eVar;
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                eVar = f7061b;
                if (eVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L));
                    Intrinsics.checkNotNull(applicationInfo);
                    Bundle bundle = applicationInfo.metaData;
                    eVar = new e(applicationContext, bundle != null ? bundle.getBoolean("com.scandit.core.LoadingAllowedToFail", false) : false);
                    f7061b = eVar;
                }
            } catch (Throwable th) {
                throw th;
            }
            return eVar;
        }
    }
}
