package androidx.compose.material3;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import com.amazon.flex.scheduling.analytics.metrics.UIMetric;
import com.amazon.flex.scheduling.offers.offerdetails.presentation.detailsview.DetailsView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function0 f$0;

    public /* synthetic */ AppBarKt$$ExternalSyntheticLambda4(int i2, Function0 function0) {
        this.$r8$classId = i2;
        this.f$0 = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Function0 function0 = this.f$0;
        switch (i2) {
            case 0:
                return AppBarKt.TopAppBarLayout_lyUyIHI$lambda$51$lambda$48$lambda$47(function0, (GraphicsLayerScope) obj);
            default:
                return DetailsView.getServiceTypeMoreInfoDialog$lambda$0$0(function0, (UIMetric) obj);
        }
    }
}
