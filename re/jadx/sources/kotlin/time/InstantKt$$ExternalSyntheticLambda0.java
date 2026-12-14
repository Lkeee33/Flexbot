package kotlin.time;

import androidx.compose.material.AnchoredDraggableState;
import com.amazon.geospatial.itinerary.persistence.LineStringSerializer;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.mobile.attestation.AttestationStageEventKt;
import com.amazon.rabbit.remoteconfig.dao.ConfigQueries;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class InstantKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ InstantKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(InstantKt.parseIso$lambda$0(((Character) obj).charValue()));
            case 1:
                return Boolean.valueOf(AnchoredDraggableState._init_$lambda$0(obj));
            case 2:
                return LineStringSerializer.serialize$lambda$0((LatLng) obj);
            case 3:
                return AttestationStageEventKt.causeChain$lambda$0((Throwable) obj);
            default:
                return ConfigQueries.upsertManifestVersion$lambda$1((Function1) obj);
        }
    }
}
