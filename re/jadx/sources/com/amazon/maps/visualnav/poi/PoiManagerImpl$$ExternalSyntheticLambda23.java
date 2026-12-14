package com.amazon.maps.visualnav.poi;

import com.amazon.rabbit.android.onroad.core.substops.SubstopCompletionStatusHelper;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PoiManagerImpl$$ExternalSyntheticLambda23 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ List f$0;

    public /* synthetic */ PoiManagerImpl$$ExternalSyntheticLambda23(List list, int i2) {
        this.$r8$classId = i2;
        this.f$0 = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        List list = this.f$0;
        switch (i2) {
            case 0:
                return PoiManagerImpl.handleFuelStationPoiSuccess$lambda$0(list);
            default:
                return Boolean.valueOf(SubstopCompletionStatusHelper.calculateSubstopCompletionStatus$lambda$11(list));
        }
    }
}
