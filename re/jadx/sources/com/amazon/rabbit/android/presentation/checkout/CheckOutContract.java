package com.amazon.rabbit.android.presentation.checkout;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.keys.EventMetrics;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckOutContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkout/CheckOutContract;", "", "timerDurationInSeconds", "", "sessionId", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", EventMetrics.TIMER, "Ljava/util/Timer;", "<init>", "(JLjava/lang/String;Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;Ljava/util/Timer;)V", "getTimerDurationInSeconds", "()J", "getSessionId", "()Ljava/lang/String;", "getMobileAnalyticsHelper", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "getTimer", "()Ljava/util/Timer;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckOutContract {
    public static final int $stable = 8;
    private final MobileAnalyticsHelper mobileAnalyticsHelper;
    private final String sessionId;
    private final Timer timer;
    private final long timerDurationInSeconds;

    public CheckOutContract(long j2, String sessionId, MobileAnalyticsHelper mobileAnalyticsHelper, Timer timer) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.timerDurationInSeconds = j2;
        this.sessionId = sessionId;
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
        this.timer = timer;
    }

    public /* synthetic */ CheckOutContract(long j2, String str, MobileAnalyticsHelper mobileAnalyticsHelper, Timer timer, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, str, mobileAnalyticsHelper, (i2 & 8) != 0 ? null : timer);
    }

    public static /* synthetic */ CheckOutContract copy$default(CheckOutContract checkOutContract, long j2, String str, MobileAnalyticsHelper mobileAnalyticsHelper, Timer timer, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = checkOutContract.timerDurationInSeconds;
        }
        long j3 = j2;
        if ((i2 & 2) != 0) {
            str = checkOutContract.sessionId;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            mobileAnalyticsHelper = checkOutContract.mobileAnalyticsHelper;
        }
        MobileAnalyticsHelper mobileAnalyticsHelper2 = mobileAnalyticsHelper;
        if ((i2 & 8) != 0) {
            timer = checkOutContract.timer;
        }
        return checkOutContract.copy(j3, str2, mobileAnalyticsHelper2, timer);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimerDurationInSeconds() {
        return this.timerDurationInSeconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MobileAnalyticsHelper getMobileAnalyticsHelper() {
        return this.mobileAnalyticsHelper;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Timer getTimer() {
        return this.timer;
    }

    public final CheckOutContract copy(long timerDurationInSeconds, String sessionId, MobileAnalyticsHelper mobileAnalyticsHelper, Timer timer) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        return new CheckOutContract(timerDurationInSeconds, sessionId, mobileAnalyticsHelper, timer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckOutContract)) {
            return false;
        }
        CheckOutContract checkOutContract = (CheckOutContract) other;
        return this.timerDurationInSeconds == checkOutContract.timerDurationInSeconds && Intrinsics.areEqual(this.sessionId, checkOutContract.sessionId) && Intrinsics.areEqual(this.mobileAnalyticsHelper, checkOutContract.mobileAnalyticsHelper) && Intrinsics.areEqual(this.timer, checkOutContract.timer);
    }

    public final MobileAnalyticsHelper getMobileAnalyticsHelper() {
        return this.mobileAnalyticsHelper;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Timer getTimer() {
        return this.timer;
    }

    public final long getTimerDurationInSeconds() {
        return this.timerDurationInSeconds;
    }

    public int hashCode() {
        int iHashCode = (this.mobileAnalyticsHelper.hashCode() + c$$ExternalSyntheticOutline0.m(Long.hashCode(this.timerDurationInSeconds) * 31, 31, this.sessionId)) * 31;
        Timer timer = this.timer;
        return iHashCode + (timer == null ? 0 : timer.hashCode());
    }

    public String toString() {
        long j2 = this.timerDurationInSeconds;
        String str = this.sessionId;
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        Timer timer = this.timer;
        StringBuilder sbM = MuxerUtil$$ExternalSyntheticOutline0.m(j2, "CheckOutContract(timerDurationInSeconds=", ", sessionId=", str);
        sbM.append(", mobileAnalyticsHelper=");
        sbM.append(mobileAnalyticsHelper);
        sbM.append(", timer=");
        sbM.append(timer);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
