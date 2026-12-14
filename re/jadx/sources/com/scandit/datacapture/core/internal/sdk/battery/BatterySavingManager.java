package com.scandit.datacapture.core.internal.sdk.battery;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes19.dex */
public interface BatterySavingManager {
    public static final Companion Companion = Companion.f6960a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/battery/BatterySavingManager$Companion;", "", "Lcom/scandit/datacapture/core/internal/sdk/battery/BatterySavingManager;", "sharedInstance", "Lcom/scandit/datacapture/core/internal/sdk/battery/BatterySavingManager;", "getSharedInstance", "()Lcom/scandit/datacapture/core/internal/sdk/battery/BatterySavingManager;", "setSharedInstance", "(Lcom/scandit/datacapture/core/internal/sdk/battery/BatterySavingManager;)V", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f6960a = new Companion();
        public static BatterySavingManager sharedInstance;

        private Companion() {
        }
    }
}
