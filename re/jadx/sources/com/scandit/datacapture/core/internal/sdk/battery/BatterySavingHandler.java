package com.scandit.datacapture.core.internal.sdk.battery;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public interface BatterySavingHandler {
    public static final Companion Companion = Companion.f6959a;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/battery/BatterySavingHandler$Companion;", "", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f6959a = new Companion();

        private Companion() {
        }

        public static BatterySavingHandler impl$default(Companion companion, BatterySavingManager batterySavingManager, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                BatterySavingManager.Companion.getClass();
                batterySavingManager = BatterySavingManager.Companion.sharedInstance;
                if (batterySavingManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sharedInstance");
                    batterySavingManager = null;
                }
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(batterySavingManager, "batterySavingManager");
            return new b(batterySavingManager);
        }
    }
}
