package com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails;

import com.amazon.flex.scheduling.network.service.callbacks.OnCancelTimeBlockCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AssignmentDetailsFragment.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class AssignmentDetailsFragment$createRouter$1$2$1$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public AssignmentDetailsFragment$createRouter$1$2$1$1(Object obj) {
        super(1, obj, OnCancelTimeBlockCallback.class, "onCancel", "onCancel(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l2) {
        invoke(l2.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j2) {
        ((OnCancelTimeBlockCallback) this.receiver).onCancel(j2);
    }
}
