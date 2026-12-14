package androidx.compose.ui.platform;

import android.view.ViewGroup;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class AndroidComposeView$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewGroup f$0;

    public /* synthetic */ AndroidComposeView$$ExternalSyntheticLambda1(ViewGroup viewGroup, int i2) {
        this.$r8$classId = i2;
        this.f$0 = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        ViewGroup viewGroup = this.f$0;
        switch (i2) {
            case 0:
                AndroidComposeView.sendHoverExitEvent$lambda$0((AndroidComposeView) viewGroup);
                break;
            default:
                ((SearchView) viewGroup).requestFocusAndShowKeyboardIfNeeded();
                break;
        }
    }
}
