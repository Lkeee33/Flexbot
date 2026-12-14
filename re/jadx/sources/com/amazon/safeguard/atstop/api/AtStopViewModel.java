package com.amazon.safeguard.atstop.api;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.safeguard.enforcement.Enforcement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtStopViewModel.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/safeguard/atstop/api/AtStopViewModel;", "", "uuid", "", Extras.INSTANT_OFFER_START_TIME, "", "endTime", "enforcements", "", "Lcom/amazon/safeguard/enforcement/Enforcement;", "<init>", "(Ljava/lang/String;JJLjava/util/List;)V", "getUuid", "()Ljava/lang/String;", "getStartTime", "()J", "getEndTime", "getEnforcements", "()Ljava/util/List;", "at-stop-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AtStopViewModel {
    public static final int $stable = 8;
    private final long endTime;
    private final List<Enforcement> enforcements;
    private final long startTime;
    private final String uuid;

    public AtStopViewModel(String str, long j2, long j3, List<Enforcement> enforcements) {
        Intrinsics.checkNotNullParameter(enforcements, "enforcements");
        this.uuid = str;
        this.startTime = j2;
        this.endTime = j3;
        this.enforcements = enforcements;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final List<Enforcement> getEnforcements() {
        return this.enforcements;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getUuid() {
        return this.uuid;
    }
}
