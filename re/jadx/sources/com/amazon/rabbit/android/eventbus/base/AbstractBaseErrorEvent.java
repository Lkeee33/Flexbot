package com.amazon.rabbit.android.eventbus.base;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: AbstractBaseErrorEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/eventbus/base/AbstractBaseErrorEvent;", "", "<init>", "()V", "errorDescription", "", "getErrorDescription", "()Ljava/lang/String;", "setErrorDescription", "(Ljava/lang/String;)V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AbstractBaseErrorEvent {
    public static final int $stable = 8;
    private String errorDescription;

    public final String getErrorDescription() {
        return this.errorDescription;
    }

    public final void setErrorDescription(String str) {
        this.errorDescription = str;
    }
}
