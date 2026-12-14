package androidx.appcompat.app;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import com.amazon.simplex.Simplex;
import com.amazon.simplex.SimplexSchedulers;
import com.withpersona.sdk2.inquiry.launchers.ResolvableApiLauncherModuleKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AppCompatDelegateImpl$$ExternalSyntheticOutline0 implements ActivityResultCallback {
    public static Simplex m(SimplexSchedulers simplexSchedulers, Simplex.Builder builder) {
        return builder.binderScheduler(simplexSchedulers.main()).build();
    }

    public static String m(StringBuilder sb, boolean z2, String str) {
        sb.append(z2);
        sb.append(str);
        return sb.toString();
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        ResolvableApiLauncherModuleKt.createResolvableApiLauncher$lambda$0((ActivityResult) obj);
    }
}
