package androidx.compose.foundation.lazy;

import androidx.compose.material3.carousel.CarouselState;
import androidx.compose.runtime.saveable.SaverScope;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyListState$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LazyListState$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SaverScope saverScope = (SaverScope) obj;
        switch (this.$r8$classId) {
            case 0:
                return LazyListState.Saver$lambda$0(saverScope, (LazyListState) obj2);
            default:
                return CarouselState.Saver$lambda$1(saverScope, (CarouselState) obj2);
        }
    }
}
