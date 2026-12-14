package com.amazon.rabbit.android.shared.recordspan;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordSpanStartTaskHandlerBuilder.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/shared/recordspan/RecordSpanStartContract;", "", "spanName", "", "<init>", "(Ljava/lang/String;)V", "getSpanName$RabbitAndroidCommon_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecordSpanStartContract {
    public static final int $stable = 0;
    private final String spanName;

    public RecordSpanStartContract(String spanName) {
        Intrinsics.checkNotNullParameter(spanName, "spanName");
        this.spanName = spanName;
    }

    public static /* synthetic */ RecordSpanStartContract copy$default(RecordSpanStartContract recordSpanStartContract, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recordSpanStartContract.spanName;
        }
        return recordSpanStartContract.copy(str);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
    public final String getSpanName() {
        return this.spanName;
    }

    public final RecordSpanStartContract copy(String spanName) {
        Intrinsics.checkNotNullParameter(spanName, "spanName");
        return new RecordSpanStartContract(spanName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RecordSpanStartContract) && Intrinsics.areEqual(this.spanName, ((RecordSpanStartContract) other).spanName);
    }

    public final String getSpanName$RabbitAndroidCommon_release() {
        return this.spanName;
    }

    public int hashCode() {
        return this.spanName.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("RecordSpanStartContract(spanName=", this.spanName, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
