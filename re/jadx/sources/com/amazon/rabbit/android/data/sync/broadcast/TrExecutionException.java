package com.amazon.rabbit.android.data.sync.broadcast;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrExecutionException.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00060\u0001j\u0002`\u0002B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u008e\b¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u008e\b¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/broadcast/TrExecutionException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "failedTrIds", "", "errorCode", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/List;I)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getCause", "()Ljava/lang/Throwable;", "setCause", "(Ljava/lang/Throwable;)V", "getFailedTrIds", "()Ljava/util/List;", "getErrorCode", "()I", "RabbitPickupModels-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrExecutionException extends Exception {
    private Throwable cause;
    private final int errorCode;
    private final List<String> failedTrIds;
    private String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrExecutionException(String str, Throwable th, List<String> failedTrIds, int i2) {
        super(str, th);
        Intrinsics.checkNotNullParameter(failedTrIds, "failedTrIds");
        this.message = str;
        this.cause = th;
        this.failedTrIds = failedTrIds;
        this.errorCode = i2;
    }

    public /* synthetic */ TrExecutionException(String str, Throwable th, List list, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : th, (i3 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, i2);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final List<String> getFailedTrIds() {
        return this.failedTrIds;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public void setCause(Throwable th) {
        this.cause = th;
    }

    public void setMessage(String str) {
        this.message = str;
    }
}
