package com.amazon.flex.scheduling.offers.offerexperience;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SchedulingShellAssembler.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class SchedulingShellAssembler$todayOfferDetailsResults$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public SchedulingShellAssembler$todayOfferDetailsResults$3(Object obj) {
        super(0, obj, OffersCatchUp.class, "markStale", "markStale()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((OffersCatchUp) this.receiver).markStale();
    }
}
