package com.withpersona.sdk2.camera;

import com.amazon.lastmile.itinerary.models.FulfillmentBasedItinerary;
import com.amazon.lastmile.itinerary.models.PreferredOptionsData;
import com.amazon.lastmile.mobile.security.KeyType;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.visualnav.internal.ui.NavigationViewV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class TextExtractor$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ TextExtractor$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return TextExtractor.textDetector_delegate$lambda$0();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return Unit.INSTANCE;
            case 3:
                return FulfillmentBasedItinerary._childSerializers$_anonymous_$2();
            case 4:
                return PreferredOptionsData._childSerializers$_anonymous_();
            case 5:
                return KeyType._init_$_anonymous_();
            case 6:
                return Drawable0_commonMainKt.ic_dvic_ungrounded_boxtruck_delegate$lambda$0();
            default:
                return NavigationViewV2.clear$lambda$0();
        }
    }
}
