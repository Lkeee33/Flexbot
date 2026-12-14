package com.amazon.navigation.sdk.internal;

import com.amazon.geo.client.navigation.GPSLocation;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import com.amazon.rabbit.android.presentation.debug.AddTreatmentOverrideFragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class UnguidedNavigationProvider$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ UnguidedNavigationProvider$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return UnguidedNavigationProvider.updateLocation$lambda$0((UnguidedNavigationProvider) this.f$0, (GPSLocation) this.f$1, (GPSLocation) obj);
            default:
                return AddTreatmentOverrideFragment.onCreateView$lambda$0$0$0((AddTreatmentOverrideFragment) this.f$0, (WeblabId) this.f$1, (String) obj);
        }
    }
}
