package com.amazon.rabbit.android.stopdetail;

import com.amazon.rabbit.lasthundredyards.models.JobConstraint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentStopDetailViewState.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toPillBadgeType", "Lcom/amazon/rabbit/android/stopdetail/PillBadgeType;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "LastHundredYardsStopDetailAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PresentStopDetailViewStateKt {
    public static final PillBadgeType toPillBadgeType(JobConstraint jobConstraint) {
        Intrinsics.checkNotNullParameter(jobConstraint, "<this>");
        if (Intrinsics.areEqual(jobConstraint, JobConstraint.GetSignature.INSTANCE)) {
            return PillBadgeType.GetSignature;
        }
        if (Intrinsics.areEqual(jobConstraint, JobConstraint.RequireAttendant.INSTANCE)) {
            return PillBadgeType.RequireAttendant;
        }
        if (Intrinsics.areEqual(jobConstraint, JobConstraint.VerifyOtp.INSTANCE)) {
            return PillBadgeType.VerifyOTP;
        }
        if (jobConstraint instanceof JobConstraint.VerifyAge) {
            return PillBadgeType.VerifyAge;
        }
        if (Intrinsics.areEqual(jobConstraint, JobConstraint.CollectCash.INSTANCE)) {
            return PillBadgeType.CollectCash;
        }
        return null;
    }
}
