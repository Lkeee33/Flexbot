package com.amazon.rabbit.issuecenter.model;

import androidx.navigation3.scene.SceneSetupNavEntryDecoratorKt;
import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.geospatial.module.GeospatialModule;
import com.amazon.maps.engagement.security.AndroidKeyStoreKeyProvider;
import com.amazon.rabbit.dvic.kmp.impl.resources.ActualResourceCollectorsKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbit.remoteconfig.model.EvaluationContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class Question$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Question$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Question._childSerializers$_anonymous_$0();
            case 1:
                return SceneSetupNavEntryDecoratorKt.LocalEntriesToExcludeFromCurrentScene$lambda$0();
            case 2:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassDividerAttributesValid$lambda$45());
            case 3:
                return GeospatialModule.cleanManager_delegate$lambda$0();
            case 4:
                return AndroidKeyStoreKeyProvider.initialize$lambda$0();
            case 5:
                return ActualResourceCollectorsKt.allStringResources_delegate$lambda$0();
            case 6:
                return String1_commonMainKt.vsa_grounding_description_delegate$lambda$0();
            default:
                return EvaluationContext._childSerializers$_anonymous_();
        }
    }
}
