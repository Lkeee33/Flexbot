package androidx.compose.foundation;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.sqlite.db.SupportSQLiteProgram;
import app.cash.sqldelight.driver.android.AndroidQuery;
import aws.smithy.kotlin.runtime.http.engine.CoroutineUtilsKt;
import com.amazon.flex.scheduling.offers.offerdetails.OfferDetailsInteractor;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.rabbit.onroad.workflow.StopExecutionConsolidateAndSaveUpdatesWorkflowV4;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CanvasKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CanvasKt$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return CanvasKt.Canvas$lambda$1$0((String) obj2, (SemanticsPropertyReceiver) obj);
            case 1:
                return AndroidQuery.bindBytes$lambda$1((byte[]) obj2, 5, (SupportSQLiteProgram) obj);
            case 2:
                return CoroutineUtilsKt.attachToOuterJob$lambda$1((Job) obj2, (Throwable) obj);
            case 3:
                return OfferDetailsInteractor.handleFetchOfferDetailsResult$lambda$0((OfferDetailsInteractor) obj2, (DataFailure) obj);
            default:
                return StopExecutionConsolidateAndSaveUpdatesWorkflowV4.SetPendingFulfillmentsFilterInput.after$lambda$0(obj2, obj);
        }
    }
}
