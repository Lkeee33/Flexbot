package g;

import com.amazon.lastmile.itinerary.models.SubstopPosition;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class P$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ P$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return P.a();
            case 1:
                return SubstopPosition._childSerializers$_anonymous_();
            case 2:
                return String0_commonMainKt.AVI_no_scan_main_text_delegate$lambda$0();
            default:
                return Unit.INSTANCE;
        }
    }
}
