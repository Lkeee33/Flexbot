package androidx.compose.ui.text;

import androidx.compose.runtime.saveable.SaverScope;
import com.withpersona.sdk2.inquiry.steps.ui.components.helpbottomsheet.HelpPagerAdapter;
import com.withpersona.sdk2.inquiry.steps.ui.components.helpbottomsheet.HelpPagerItem;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SaversKt$$ExternalSyntheticLambda23 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SaversKt$$ExternalSyntheticLambda23(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return SaversKt.TextRangeSaver$lambda$0((SaverScope) obj, (TextRange) obj2);
            default:
                return Boolean.valueOf(HelpPagerAdapter.adapterHelper$lambda$0((HelpPagerItem) obj, (HelpPagerItem) obj2));
        }
    }
}
