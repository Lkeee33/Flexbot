package androidx.room;

import com.scandit.datacapture.barcode.spark.ui.SparkScanView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class QueryInterceptorStatement$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ QueryInterceptorStatement$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                QueryInterceptorStatement.simpleQueryForLong$lambda$3((QueryInterceptorStatement) obj);
                break;
            default:
                SparkScanView.a((SparkScanView) obj);
                break;
        }
    }
}
