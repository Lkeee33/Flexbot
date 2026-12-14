package com.amazon.lastmile.mobile.cache;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetSize.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/lastmile/mobile/cache/GetSize;", "", "SUM", "", "<init>", "(Ljava/lang/Long;)V", "getSUM", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "copy", "(Ljava/lang/Long;)Lcom/amazon/lastmile/mobile/cache/GetSize;", "equals", "", "other", "hashCode", "", "toString", "", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetSize {
    private final Long SUM;

    public GetSize(Long l2) {
        this.SUM = l2;
    }

    public static /* synthetic */ GetSize copy$default(GetSize getSize, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l2 = getSize.SUM;
        }
        return getSize.copy(l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getSUM() {
        return this.SUM;
    }

    public final GetSize copy(Long SUM) {
        return new GetSize(SUM);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetSize) && Intrinsics.areEqual(this.SUM, ((GetSize) other).SUM);
    }

    public final Long getSUM() {
        return this.SUM;
    }

    public int hashCode() {
        Long l2 = this.SUM;
        if (l2 == null) {
            return 0;
        }
        return l2.hashCode();
    }

    public String toString() {
        return "GetSize(SUM=" + this.SUM + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
