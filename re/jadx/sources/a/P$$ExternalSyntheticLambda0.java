package a;

import androidx.compose.runtime.ControlledComposition;
import androidx.compose.runtime.Recomposer;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.withpersona.sdk2.inquiry.steps.ui.components.JpMyNumberNfcScanComponent;
import com.withpersona.sdk2.inquiry.ui.UiWorkflow;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ P$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return P.a((String) obj2, (SqlPreparedStatement) obj);
            case 1:
                return Recomposer.readObserverOf$lambda$0((ControlledComposition) obj2, obj);
            default:
                return Boolean.valueOf(UiWorkflow.runJpMyNumberNfcWork$lambda$61$lambda$57$lambda$56((JpMyNumberNfcScanComponent) obj2, (JpMyNumberNfcScanComponent) obj));
        }
    }
}
