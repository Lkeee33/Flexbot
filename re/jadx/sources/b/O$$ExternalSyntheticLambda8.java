package b;

import com.amazon.lastmile.itinerary.models.TrIdToFulfillmentIdsMap;
import com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesActivity;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.models.ChecklistItem;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class O$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ O$$ExternalSyntheticLambda8(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return O.g();
            case 1:
                return TrIdToFulfillmentIdsMap._childSerializers$_anonymous_();
            case 2:
                return ConnectedDevicesActivity.onCreate$lambda$0();
            case 3:
                return String0_commonMainKt.AVI_scanned_sub_text_delegate$lambda$0();
            default:
                return ChecklistItem._childSerializers$_anonymous_();
        }
    }
}
