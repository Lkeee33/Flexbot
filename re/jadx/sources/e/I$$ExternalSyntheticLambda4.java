package e;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.eva.core.interfaces.eventTypes.NetradyneAlertData;
import com.amazon.geospatial.itinerary.persistence.GeofenceSurrogate;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.visualnav.internal.ui.NavigationNotificationV2;
import kotlin.jvm.functions.Function0;
import org.jetbrains.compose.resources.ImageResourcesKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class I$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ I$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return I.b();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassActivityStackAttributesCalculatorParamsValid$lambda$62());
            case 2:
                return NetradyneAlertData._childSerializers$_anonymous_();
            case 3:
                return GeofenceSurrogate._childSerializers$_anonymous_();
            case 4:
                return String1_commonMainKt.take_photo_uncheck_issue_dialog_delegate$lambda$0();
            case 5:
                return NavigationNotificationV2.NavigationNotificationBroadcastReceiver.onReceive$lambda$0();
            default:
                return ImageResourcesKt.emptyImageVector_delegate$lambda$0();
        }
    }
}
