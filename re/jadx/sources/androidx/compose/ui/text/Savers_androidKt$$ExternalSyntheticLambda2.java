package androidx.compose.ui.text;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.saveable.SaverScope;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class Savers_androidKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Savers_androidKt$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SaverScope saverScope = (SaverScope) obj;
        switch (this.$r8$classId) {
            case 0:
                return Savers_androidKt.emojiSupportMatchSaver$lambda$0(saverScope, (EmojiSupportMatch) obj2);
            default:
                return LazyListState.Companion.saver$lambda$0(saverScope, (LazyListState) obj2);
        }
    }
}
