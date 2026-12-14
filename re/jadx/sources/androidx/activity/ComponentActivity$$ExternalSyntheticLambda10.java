package androidx.activity;

import android.app.job.JobParameters;
import android.content.ContextWrapper;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComponentActivity$$ExternalSyntheticLambda10 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ContextWrapper f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ComponentActivity$$ExternalSyntheticLambda10(ContextWrapper contextWrapper, Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = contextWrapper;
        this.f$1 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$1;
        ContextWrapper contextWrapper = this.f$0;
        switch (i2) {
            case 0:
                ((ComponentActivity) contextWrapper).addObserverForBackInvoker((OnBackPressedDispatcher) obj);
                break;
            default:
                int i3 = JobInfoSchedulerService.$r8$clinit;
                ((JobInfoSchedulerService) contextWrapper).jobFinished((JobParameters) obj, false);
                break;
        }
    }
}
