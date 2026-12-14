package org.jetbrains.compose.resources;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.eva.core.interfaces.eventTypes.Speeding;
import com.amazon.maps.engagement.cache.AssetCacheImpl;
import com.amazon.rabbit.android.business.routeassignment.GroceryRouteAutoAssignRequirement;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class ImageResourcesKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ImageResourcesKt$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ImageResourcesKt.getEmptySvgPainter();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isMethodGetAnimationParamsValid$lambda$47());
            case 2:
                return Speeding._childSerializers$_anonymous_();
            case 3:
                return Unit.INSTANCE;
            case 4:
                return AssetCacheImpl.StorageManager.saveTempFile$lambda$0();
            case 5:
                return GroceryRouteAutoAssignRequirement.getExecutionState$lambda$1();
            default:
                return String1_commonMainKt.take_photo_uncheck_issue_dialog_yes_delegate$lambda$0();
        }
    }
}
