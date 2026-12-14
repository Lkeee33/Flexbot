package androidx.compose.ui.text;

import androidx.compose.material.BackdropScaffoldState;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.text.style.TextAlign;
import com.amazon.maps.engagement.viewmodel.ContextualFeedbackViewModel;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SaversKt$$ExternalSyntheticLambda27 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SaversKt$$ExternalSyntheticLambda27(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return SaversKt.TextAlignSaver$lambda$0((SaverScope) obj, (TextAlign) obj2);
            case 1:
                return BackdropScaffoldState.Companion.Saver$lambda$0((SaverScope) obj, (BackdropScaffoldState) obj2);
            default:
                return ContextualFeedbackViewModel.clearMediaResponses$lambda$0((String) obj, (List) obj2);
        }
    }
}
