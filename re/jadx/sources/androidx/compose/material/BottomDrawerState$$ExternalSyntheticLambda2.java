package androidx.compose.material;

import com.amazon.flex.scheduling.navigation.SchedulingTab;
import com.amazon.flex.scheduling.navigation.presentation.SchedulingShellView;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary.ProductDetails;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummaryphase2.ExchangeConsolidatedSummaryPhase2Formatter;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BottomDrawerState$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BottomDrawerState$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(BottomDrawerState._init_$lambda$0((BottomDrawerValue) obj));
            case 1:
                return SchedulingShellView.onSurfaceDetached$lambda$0((SchedulingTab) obj);
            case 2:
                return ExchangeConsolidatedSummaryPhase2Formatter.attributeConfig$lambda$0((ProductDetails) obj);
            default:
                return Boolean.valueOf(((InternalErrorInfo.NetworkErrorInfo) obj).isRecoverable);
        }
    }
}
