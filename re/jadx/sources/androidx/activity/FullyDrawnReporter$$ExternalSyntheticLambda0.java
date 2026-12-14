package androidx.activity;

import androidx.compose.ui.platform.AndroidComposeView;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.AmaConfigurator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FullyDrawnReporter$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ FullyDrawnReporter$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                FullyDrawnReporter.reportRunnable$lambda$0((FullyDrawnReporter) obj);
                break;
            case 1:
                ((AndroidComposeView) obj).invalidateDescendants();
                break;
            default:
                ((AmaConfigurator) obj).lambda$schedulePeriodUploads$1();
                break;
        }
    }
}
