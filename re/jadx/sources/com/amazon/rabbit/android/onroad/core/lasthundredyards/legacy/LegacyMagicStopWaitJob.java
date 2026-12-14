package com.amazon.rabbit.android.onroad.core.lasthundredyards.legacy;

import com.amazon.rabbit.lasthundredyards.models.JobConstraint;
import com.amazon.rabbit.lasthundredyards.models.JobState;
import com.amazon.rabbit.lasthundredyards.models.WaitJob;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.CryptoServicesPermission;

/* JADX INFO: compiled from: LegacyMagicStopJobs.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/lasthundredyards/legacy/LegacyMagicStopWaitJob;", "Lcom/amazon/rabbit/lasthundredyards/models/WaitJob;", CryptoServicesPermission.CONSTRAINTS, "", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "(Ljava/util/Set;)V", "getConstraints", "()Ljava/util/Set;", "state", "Lcom/amazon/rabbit/lasthundredyards/models/JobState;", "getState", "()Lcom/amazon/rabbit/lasthundredyards/models/JobState;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LegacyMagicStopWaitJob implements WaitJob {
    private final Set<JobConstraint> constraints;
    private final JobState state;

    /* JADX WARN: Multi-variable type inference failed */
    public LegacyMagicStopWaitJob() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LegacyMagicStopWaitJob(Set<? extends JobConstraint> constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        this.constraints = constraints;
        this.state = JobState.PENDING;
    }

    public /* synthetic */ LegacyMagicStopWaitJob(Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? SetsKt__SetsKt.emptySet() : set);
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.Job
    public Set<JobConstraint> getConstraints() {
        return this.constraints;
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.Job
    public JobState getState() {
        return this.state;
    }
}
