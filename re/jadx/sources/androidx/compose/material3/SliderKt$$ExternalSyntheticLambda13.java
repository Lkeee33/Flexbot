package androidx.compose.material3;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda13 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SliderKt$$ExternalSyntheticLambda13(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return SliderKt.RangeSliderImpl$lambda$44$lambda$36$lambda$35((String) obj2, (SemanticsPropertyReceiver) obj);
            default:
                return EnterAlwaysSearchBarScrollBehavior.searchBarScrollBehavior$lambda$0((EnterAlwaysSearchBarScrollBehavior) obj2, ((Float) obj).floatValue());
        }
    }
}
