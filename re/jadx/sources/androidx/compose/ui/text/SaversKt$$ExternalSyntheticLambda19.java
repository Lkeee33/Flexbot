package androidx.compose.ui.text;

import androidx.compose.foundation.gestures.BringIntoViewSpec_androidKt;
import androidx.compose.runtime.CompositionLocalAccessorScope;
import com.amazon.flex.scheduling.offers.presentation.footerbuttonsview.DoubleButtonsFooterRouter;
import com.amazon.flex.scheduling.offers.presentation.footerbuttonsview.ODFooterButtonsViewState;
import com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan.SinglePackageScanTreeAdapterDelegate;
import com.facebook.react.packagerconnection.PackagerConnectionSettings;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SaversKt$$ExternalSyntheticLambda19 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SaversKt$$ExternalSyntheticLambda19(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return SaversKt.FontWeightSaver$lambda$1(obj);
            case 1:
                return BringIntoViewSpec_androidKt.LocalBringIntoViewSpec$lambda$0((CompositionLocalAccessorScope) obj);
            case 2:
                return DoubleButtonsFooterRouter.onAttach$lambda$0((ODFooterButtonsViewState) obj);
            case 3:
                return SinglePackageScanTreeAdapterDelegate._init_$lambda$0(((Boolean) obj).booleanValue());
            default:
                return PackagerConnectionSettings._packagerOptionsUpdater$lambda$1((Map) obj);
        }
    }
}
