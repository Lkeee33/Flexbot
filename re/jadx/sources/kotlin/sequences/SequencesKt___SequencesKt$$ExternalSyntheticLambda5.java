package kotlin.sequences;

import com.amazon.rabbit.android.compliance.medcard.capture.CaptureMedCardView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class SequencesKt___SequencesKt$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int f$0;

    public /* synthetic */ SequencesKt___SequencesKt$$ExternalSyntheticLambda5(int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return SequencesKt___SequencesKt.elementAt$lambda$0$SequencesKt___SequencesKt(this.f$0, ((Integer) obj).intValue());
            default:
                return CaptureMedCardView.minimumResolutionAboveHeight$lambda$0(this.f$0, (Iterable) obj);
        }
    }
}
