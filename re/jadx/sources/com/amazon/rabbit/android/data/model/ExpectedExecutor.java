package com.amazon.rabbit.android.data.model;

import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpectedExecutorEnrichment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/data/model/ExpectedExecutor;", "", EnrichmentsDaoConstants.COL_EXPECTED_EXECUTOR_TYPE, "Lcom/amazon/rabbit/android/data/model/ExecutorType;", EnrichmentsDaoConstants.COL_EXPECTED_EXECUTOR_ID, "", "<init>", "(Lcom/amazon/rabbit/android/data/model/ExecutorType;Ljava/lang/String;)V", "getExecutorType", "()Lcom/amazon/rabbit/android/data/model/ExecutorType;", "getExecutorId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExpectedExecutor {
    private final String executorId;
    private final ExecutorType executorType;

    /* JADX WARN: Multi-variable type inference failed */
    public ExpectedExecutor() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ExpectedExecutor(ExecutorType executorType, String str) {
        this.executorType = executorType;
        this.executorId = str;
    }

    public /* synthetic */ ExpectedExecutor(ExecutorType executorType, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : executorType, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ ExpectedExecutor copy$default(ExpectedExecutor expectedExecutor, ExecutorType executorType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            executorType = expectedExecutor.executorType;
        }
        if ((i2 & 2) != 0) {
            str = expectedExecutor.executorId;
        }
        return expectedExecutor.copy(executorType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExecutorType getExecutorType() {
        return this.executorType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExecutorId() {
        return this.executorId;
    }

    public final ExpectedExecutor copy(ExecutorType executorType, String executorId) {
        return new ExpectedExecutor(executorType, executorId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpectedExecutor)) {
            return false;
        }
        ExpectedExecutor expectedExecutor = (ExpectedExecutor) other;
        return this.executorType == expectedExecutor.executorType && Intrinsics.areEqual(this.executorId, expectedExecutor.executorId);
    }

    public final String getExecutorId() {
        return this.executorId;
    }

    public final ExecutorType getExecutorType() {
        return this.executorType;
    }

    public int hashCode() {
        ExecutorType executorType = this.executorType;
        int iHashCode = (executorType == null ? 0 : executorType.hashCode()) * 31;
        String str = this.executorId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ExpectedExecutor(executorType=" + this.executorType + ", executorId=" + this.executorId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
