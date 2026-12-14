package com.amazon.lastmile.mobile.workflow.migration;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkflowException.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/migration/WorkflowException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "", "errorCause", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/String;", "getErrorCause", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WorkflowException extends Exception {
    public static final int $stable = 8;
    private final String error;
    private final String errorCause;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkflowException(String error, String str, Throwable th) {
        super(error, th);
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
        this.errorCause = str;
    }

    public /* synthetic */ WorkflowException(String str, String str2, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : th);
    }

    public final String getError() {
        return this.error;
    }

    public final String getErrorCause() {
        return this.errorCause;
    }
}
