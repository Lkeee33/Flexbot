package org.jetbrains.compose.resources;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride;
import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.rabbit.android.business.routeassignment.GroceryRouteAutoAssignRequirement;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class ImageResourcesKt$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ImageResourcesKt$$ExternalSyntheticLambda5(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ImageResourcesKt.getEmptyImageVector();
            case 1:
                return Float.valueOf(DefaultSingleRowTopAppBarOverride.SingleRowTopAppBar$lambda$15$lambda$14$lambda$13());
            case 2:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isMethodSetDraggingToFullscreenAllowedValid$lambda$50());
            case 3:
                return Unit.INSTANCE;
            case 4:
                return GroceryRouteAutoAssignRequirement.mustFetchAwfRequirement$lambda$0();
            default:
                return String1_commonMainKt.take_photo_use_photo_delegate$lambda$0();
        }
    }
}
