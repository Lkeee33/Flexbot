package androidx.compose.material;

import android.widget.EditText;
import androidx.compose.runtime.Composer;
import com.amazon.rabbit.platform.demo.activity.PairingCodeActivity;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FloatingActionButtonKt$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ FloatingActionButtonKt$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i2) {
            case 0:
                return FloatingActionButtonKt.FloatingActionButton_bogVsAg$lambda$2$0$0((Function2) obj3, (Composer) obj, ((Integer) obj2).intValue());
            default:
                return PairingCodeActivity.setupEditTextViews$lambda$0((PairingCodeActivity) obj3, ((Integer) obj).intValue(), (EditText) obj2);
        }
    }
}
