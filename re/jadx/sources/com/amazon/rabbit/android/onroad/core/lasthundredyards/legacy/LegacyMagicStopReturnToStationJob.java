package com.amazon.rabbit.android.onroad.core.lasthundredyards.legacy;

import com.amazon.rabbit.lasthundredyards.models.JobConstraint;
import com.amazon.rabbit.lasthundredyards.models.JobState;
import com.amazon.rabbit.lasthundredyards.models.ReturnToStationJob;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.CryptoServicesPermission;

/* JADX INFO: compiled from: LegacyMagicStopJobs.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/lasthundredyards/legacy/LegacyMagicStopReturnToStationJob;", "Lcom/amazon/rabbit/lasthundredyards/models/ReturnToStationJob;", "hasParcels", "", CryptoServicesPermission.CONSTRAINTS, "", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "(ZLjava/util/Set;)V", "getHasParcels", "()Z", "getConstraints", "()Ljava/util/Set;", "state", "Lcom/amazon/rabbit/lasthundredyards/models/JobState;", "getState", "()Lcom/amazon/rabbit/lasthundredyards/models/JobState;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LegacyMagicStopReturnToStationJob implements ReturnToStationJob {
    private final Set<JobConstraint> constraints;
    private final boolean hasParcels;
    private final JobState state;

    /* JADX WARN: Multi-variable type inference failed */
    public LegacyMagicStopReturnToStationJob(boolean z2, Set<? extends JobConstraint> constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        this.hasParcels = z2;
        this.constraints = constraints;
        this.state = JobState.PENDING;
    }

    public /* synthetic */ LegacyMagicStopReturnToStationJob(boolean z2, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? SetsKt__SetsKt.emptySet() : set);
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.Job
    public Set<JobConstraint> getConstraints() {
        return this.constraints;
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.ReturnToStationJob
    public boolean getHasParcels() {
        return this.hasParcels;
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.Job
    public JobState getState() {
        return this.state;
    }
}
