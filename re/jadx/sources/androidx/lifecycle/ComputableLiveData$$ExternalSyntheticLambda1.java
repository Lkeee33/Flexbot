package androidx.lifecycle;

import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import com.amazon.rabbit.android.presentation.account.CspAccountActivity;
import com.amazon.rabbit.android.react.NativeRouteAssignmentModuleModule;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ComputableLiveData$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ComputableLiveData$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ComputableLiveData.invalidationRunnable$lambda$0((ComputableLiveData) obj);
                break;
            case 1:
                AndroidComposeViewAccessibilityDelegateCompat.semanticsChangeChecker$lambda$0((AndroidComposeViewAccessibilityDelegateCompat) obj);
                break;
            case 2:
                ((CspAccountActivity) obj).lambda$onOfferPreferencesSettingPressed$0();
                break;
            default:
                NativeRouteAssignmentModuleModule.initialize$lambda$3((NativeRouteAssignmentModuleModule) obj);
                break;
        }
    }
}
