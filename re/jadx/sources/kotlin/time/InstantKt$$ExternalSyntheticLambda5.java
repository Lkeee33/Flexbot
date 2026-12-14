package kotlin.time;

import com.amazon.meridian.compose.select.MeridianSelectOption;
import com.amazon.meridian.compose.select.PreviewsKt;
import com.amazon.mobile.attestation.Log;
import com.amazon.rabbit.android.presentation.biometrics.liveness.LivenessCheckInstruction;
import com.amazon.rabbit.android.presentation.biometrics.liveness.LivenessCheckManagerKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.compose.resources.ResourceEnvironmentKt;
import org.jetbrains.compose.resources.ResourceItem;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class InstantKt$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ InstantKt$$ExternalSyntheticLambda5(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(InstantKt.parseIso$lambda$10(((Character) obj).charValue()));
            case 1:
                return PreviewsKt.ClosedSelect$lambda$14$lambda$9$lambda$8((MeridianSelectOption) obj);
            case 2:
                return Log.i$lambda$0((String) obj);
            case 3:
                return LivenessCheckManagerKt.metric$lambda$0((LivenessCheckInstruction) obj);
            default:
                return ResourceEnvironmentKt.getResourceItemByEnvironment$lambda$3$0((ResourceItem) obj);
        }
    }
}
