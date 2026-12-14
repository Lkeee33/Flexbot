package androidx.compose.foundation;

import androidx.compose.runtime.CompositionLocalAccessorScope;
import com.amazon.geostudiogam.GeoStudioGamClient;
import com.amazon.geostudiogam.model.GetDeliveryStationDataRequest;
import com.amazon.mobile.attestation.AttestationHttpInterceptorKt;
import com.amazon.mobile.attestation.HttpRequest;
import com.amazon.rabbit.android.onroad.core.utdagent.TrHashingKt;
import com.amazon.rabbit.android.pioneer.api.BundleVersion;
import com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenFactory;
import com.withpersona.sdk2.inquiry.steps.ui.components.InputInternationalDbComponentKt;
import com.withpersona.sdk2.inquiry.steps.ui.components.Option;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OverscrollKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OverscrollKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return AndroidOverscroll_androidKt.defaultOverscrollFactory((CompositionLocalAccessorScope) obj);
            case 1:
                return GeoStudioGamClient.getDeliveryStationData$lambda$0((GetDeliveryStationDataRequest.Builder) obj);
            case 2:
                return Boolean.valueOf(AttestationHttpInterceptorKt.AttestationHttpInterceptor$lambda$2((HttpRequest) obj));
            case 3:
                return TrHashingKt.computeTrHashFromIds$lambda$1(((Byte) obj).byteValue());
            case 4:
                return BundleVersion.compareTo$lambda$2((BundleVersion) obj);
            case 5:
                return CameraScreenFactory.newCameraScreen$lambda$2((Throwable) obj);
            case 6:
                return InputInternationalDbComponentKt.updateView$lambda$14$lambda$8((Option) obj);
            default:
                return SequencesKt___SequencesKt.filterIndexed$lambda$1$SequencesKt___SequencesKt((IndexedValue) obj);
        }
    }
}
