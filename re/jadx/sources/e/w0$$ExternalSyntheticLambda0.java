package e;

import com.amazon.geo.mapsv2.util.MapUtils;
import com.amazon.lastmile.itinerary.models.FulfillmentDependency;
import com.amazon.lastmile.itinerary.models.QuestionBody;
import com.amazon.rabbit.android.data.ptrs.model.ItemStatusCode;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class w0$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ w0$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C3352w0.e();
            case 1:
                return MapUtils.addLayerToMap$lambda$0();
            case 2:
                return FulfillmentDependency._childSerializers$_anonymous_();
            case 3:
                return QuestionBody._childSerializers$_anonymous_();
            case 4:
                return ItemStatusCode._init_$_anonymous_();
            case 5:
                return Drawable0_commonMainKt.ic_dvic_ungrounded_van_delegate$lambda$0();
            default:
                return Long.valueOf(System.currentTimeMillis());
        }
    }
}
