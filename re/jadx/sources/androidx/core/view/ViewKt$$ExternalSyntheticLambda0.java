package androidx.core.view;

import android.view.View;
import com.amazon.rabbit.android.accessinformation.rds.MeridianInputExtensionsKt;
import com.facebook.react.ReactInstanceManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class ViewKt$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ViewKt$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Function0) obj).invoke();
                break;
            case 1:
                MeridianInputExtensionsKt.focusAndShowKeyboardInternal$showTheKeyboardNow$lambda$0((View) obj);
                break;
            default:
                ((ReactInstanceManager) obj).lambda$runCreateReactContextOnNewThread$0();
                break;
        }
    }
}
