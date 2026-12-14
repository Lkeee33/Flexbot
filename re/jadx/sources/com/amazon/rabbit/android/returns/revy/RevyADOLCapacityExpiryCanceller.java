package com.amazon.rabbit.android.returns.revy;

import kotlin.Metadata;

/* JADX INFO: compiled from: RevyADOLCapacityExpiryCanceller.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/returns/revy/RevyADOLCapacityExpiryCanceller;", "", "cancel", "", "reason", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RevyADOLCapacityExpiryCanceller {

    /* JADX INFO: compiled from: RevyADOLCapacityExpiryCanceller.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void cancel$default(RevyADOLCapacityExpiryCanceller revyADOLCapacityExpiryCanceller, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
        if ((i2 & 1) != 0) {
            str = "";
        }
        revyADOLCapacityExpiryCanceller.cancel(str);
    }

    void cancel(String reason);
}
