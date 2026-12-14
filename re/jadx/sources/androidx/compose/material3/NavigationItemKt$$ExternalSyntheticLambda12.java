package androidx.compose.material3;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class NavigationItemKt$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MutableState f$0;

    public /* synthetic */ NavigationItemKt$$ExternalSyntheticLambda12(MutableState mutableState, int i2) {
        this.$r8$classId = i2;
        this.f$0 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        MutableState mutableState = this.f$0;
        switch (i2) {
            case 0:
                return NavigationItemKt.AnimatedNavigationItem_DQd_Gtc$lambda$15$lambda$14((MutableIntState) mutableState, (IntSize) obj);
            default:
                return TooltipKt$TooltipBox$wrappedContent$1.invoke$lambda$1$lambda$0(mutableState, (LayoutCoordinates) obj);
        }
    }
}
