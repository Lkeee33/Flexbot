package androidx.activity.result;

import com.withpersona.sdk2.inquiry.launchers.DocumentLaunchersModuleKt;
import com.withpersona.sdk2.inquiry.steps.ui.components.utils.CountryCodeMetadata;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivityResultRegistry$$ExternalSyntheticOutline0 implements ActivityResultCallback {
    public static StringBuilder m(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static Pair m(int i2, String str, String str2, String str3, String str4) {
        return TuplesKt.to(str4, new CountryCodeMetadata(str, str2, str3, i2));
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        DocumentLaunchersModuleKt.createOpenDocumentsLauncher$lambda$1((List) obj);
    }
}
