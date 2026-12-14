package androidx.compose.runtime.livedata;

import androidx.compose.runtime.MutableState;
import androidx.lifecycle.Observer;
import com.amazon.rabbit.android.presentation.scan.PackageScanFragment;
import kotlin.Unit;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class LiveDataAdapterKt$$ExternalSyntheticLambda0 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LiveDataAdapterKt$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                ((MutableState) obj2).setValue(obj);
                break;
            default:
                PackageScanFragment.onCreateView$lambda$1((PackageScanFragment) obj2, (Unit) obj);
                break;
        }
    }
}
