package androidx.compose.material3;

import android.view.View;
import androidx.compose.ui.layout.Placeable;
import com.amazon.flex.rabbit.sentinel.biometricVerification.presentation.BiometricVerificationActivity;
import com.amazon.flex.rabbit.sentinel.biometricVerification.presentation.mvi.BiometricVerificationViewState;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class OverflowMeasurePolicy$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ OverflowMeasurePolicy$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return OverflowMeasurePolicy.measure_3p2s80s$lambda$14((ArrayList) this.f$0, (List) this.f$1, (Placeable.PlacementScope) obj);
            default:
                return BiometricVerificationActivity.onCreate$lambda$0((BiometricVerificationActivity) this.f$0, (View) this.f$1, (BiometricVerificationViewState) obj);
        }
    }
}
