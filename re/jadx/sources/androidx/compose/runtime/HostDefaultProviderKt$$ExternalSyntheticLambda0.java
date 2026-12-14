package androidx.compose.runtime;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import aws.sdk.kotlin.runtime.config.imds.TokenMiddleware;
import com.amazon.flex.scheduling.instantoffers.ui.HistogramView;
import com.amazon.geospatial.module.GeospatialModule;
import com.amazon.lastmile.app.platform.scope.loggedin.InjectLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.maps.engagement.security.AndroidKeyStoreKeyProvider;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class HostDefaultProviderKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ HostDefaultProviderKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return HostDefaultProviderKt.LocalHostDefaultProvider$lambda$0();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassSplitAttributesValid$lambda$21());
            case 2:
                return TokenMiddleware.getToken$lambda$0();
            case 3:
                return HistogramView.barPaint_delegate$lambda$0();
            case 4:
                return GeospatialModule.metricEmitter_delegate$lambda$0();
            case 5:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_itineraryDelegateHashManagerImpl_$lambda$0$0$0();
            case 6:
                return AndroidKeyStoreKeyProvider.getKey$lambda$0();
            default:
                return String1_commonMainKt.rescan_offline_delegate$lambda$0();
        }
    }
}
