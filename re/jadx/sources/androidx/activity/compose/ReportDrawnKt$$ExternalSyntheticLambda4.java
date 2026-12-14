package androidx.activity.compose;

import androidx.compose.runtime.Composer;
import com.amazon.meridian.compose.input.PreviewsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ReportDrawnKt$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int f$0;

    public /* synthetic */ ReportDrawnKt$$ExternalSyntheticLambda4(int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i3 = this.f$0;
        switch (i2) {
            case 0:
                return ReportDrawnKt.ReportDrawn$lambda$1(i3, composer, iIntValue);
            case 1:
                return PreviewsKt.InputLargeErrorDisabledWithText$lambda$25(i3, composer, iIntValue);
            default:
                return com.amazon.meridian.compose.text.PreviewsKt.PrimaryText$lambda$3(i3, composer, iIntValue);
        }
    }
}
