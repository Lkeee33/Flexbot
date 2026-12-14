package e;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.eva.core.interfaces.eventTypes.NetradyneAlert;
import com.amazon.geospatial.itinerary.persistence.GeofenceShapeType;
import com.amazon.lastmile.routepause.models.RoutePauseSubEventType;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.compose.resources.ImageResourcesKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class I$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ I$$ExternalSyntheticLambda3(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return I.a();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isMethodGetFinishPrimaryWithPlaceholderValid$lambda$17());
            case 3:
                return NetradyneAlert._childSerializers$_anonymous_();
            case 4:
                return GeofenceShapeType._init_$_anonymous_();
            case 5:
                return RoutePauseSubEventType._init_$_anonymous_();
            case 6:
                return String1_commonMainKt.take_photo_skip_photo_delegate$lambda$0();
            default:
                return ImageResourcesKt.emptyImageBitmap_delegate$lambda$0();
        }
    }
}
