package androidx.fragment.app.strictmode;

import android.view.View;
import androidx.constraintlayout.motion.widget.ViewTransition;
import java.io.Serializable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class FragmentStrictMode$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Serializable f$1;

    public /* synthetic */ FragmentStrictMode$$ExternalSyntheticLambda1(Object obj, Serializable serializable, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FragmentStrictMode.handlePolicyViolation$lambda$1((String) this.f$0, (Violation) this.f$1);
                break;
            default:
                ((ViewTransition) this.f$0).lambda$applyTransition$0((View[]) this.f$1);
                break;
        }
    }
}
