package androidx.room;

import androidx.core.widget.ContentLoadingProgressBar;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class QueryInterceptorStatement$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ QueryInterceptorStatement$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                QueryInterceptorStatement.executeUpdateDelete$lambda$1((QueryInterceptorStatement) obj);
                break;
            default:
                ((ContentLoadingProgressBar) obj).lambda$new$0();
                break;
        }
    }
}
