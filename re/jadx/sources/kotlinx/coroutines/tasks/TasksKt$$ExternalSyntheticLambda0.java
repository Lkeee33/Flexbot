package kotlinx.coroutines.tasks;

import android.os.Bundle;
import android.util.Size;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.resolutionselector.ResolutionFilter;
import androidx.fragment.app.FragmentResultListener;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.withpersona.sdk2.inquiry.nfc.impl.NfcReaderActivity;
import java.util.List;
import kotlinx.coroutines.CompletableDeferred;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class TasksKt$$ExternalSyntheticLambda0 implements ResolutionFilter, FragmentResultListener, OnCompleteListener {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TasksKt$$ExternalSyntheticLambda0(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.camera.core.resolutionselector.ResolutionFilter
    public List filter(List list, int i2) {
        return ImageAnalysis.lambda$onMergeConfig$0((Size) this.f$0, list, i2);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        TasksKt.asDeferredImpl$lambda$1((CompletableDeferred) this.f$0, task);
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public void onFragmentResult(String str, Bundle bundle) {
        NfcReaderActivity.onCreate$lambda$1((NfcReaderActivity) this.f$0, str, bundle);
    }
}
