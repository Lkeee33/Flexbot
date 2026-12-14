package com.amazon.rabbit.android.updater.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: FailedToFetchItemInfoException.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\u00060\u0001j\u0002`\u0002:\u0001\rB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0013\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0003\u0010\u0007B\u001d\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0003\u0010\u000bB\u0013\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0003\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/updater/model/FailedToFetchItemInfoException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "s", "", "(Ljava/lang/String;)V", "message", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "(Ljava/lang/Throwable;)V", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FailedToFetchItemInfoException extends Exception {
    private static final long serialVersionUID = 51;
    public static final int $stable = 8;

    public FailedToFetchItemInfoException() {
    }

    public FailedToFetchItemInfoException(String str) {
        super(str);
    }

    public FailedToFetchItemInfoException(String str, Throwable th) {
        super(str, th);
    }

    public FailedToFetchItemInfoException(Throwable th) {
        super(th);
    }
}
