package com.amazon.rabbit.remoteconfig.dao;

import com.amazon.rabbit.android.data.correlationmetadata.CorrelationMetadataDaoImpl;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsLocalAccessor;
import com.withpersona.sdk2.inquiry.document.DocumentFile;
import com.withpersona.sdk2.inquiry.document.step.DocumentStepStateManager;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ConfigQueries$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ConfigQueries$$ExternalSyntheticLambda6(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ConfigQueries.deleteAllFragments$lambda$0((Function1) obj);
            case 1:
                return CorrelationMetadataDaoImpl.updateCorrelationStatusBatch$lambda$1$0$0((String) obj);
            case 2:
                return ReactNativeFeatureFlagsLocalAccessor.getAccessedFeatureFlags$lambda$1((String) obj);
            default:
                return DocumentStepStateManager.handleState$lambda$23((DocumentFile.Remote) obj);
        }
    }
}
