package com.amazon.maps.visualnav.poi;

import com.amazon.mobile.attestation.AttestationServiceKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PoiMapRenderer$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ PoiMapRenderer$$ExternalSyntheticLambda6(String str, int i2) {
        this.$r8$classId = i2;
        this.f$0 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        String str = this.f$0;
        switch (i2) {
            case 0:
                return PoiMapRenderer.togglePoiMarkerSelection$lambda$0(str);
            default:
                return AttestationServiceKt.AttestationService$lambda$3(str);
        }
    }
}
