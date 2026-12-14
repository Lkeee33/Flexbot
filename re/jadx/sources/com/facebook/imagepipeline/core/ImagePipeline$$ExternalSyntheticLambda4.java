package com.facebook.imagepipeline.core;

import android.net.Uri;
import androidx.compose.foundation.layout.AlignmentLineProviderBlock;
import androidx.compose.foundation.layout.ResolvedFlexItemInfo;
import androidx.compose.ui.layout.Measured;
import com.amazon.rabbit.android.presentation.alert.notification.BlockingNotificationFragment;
import com.amazon.rabbit.android.presentation.help.HelpActivity;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ImagePipeline$$ExternalSyntheticLambda4 implements AlignmentLineProviderBlock, BlockingNotificationFragment.Callbacks, Predicate {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ImagePipeline$$ExternalSyntheticLambda4(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.facebook.common.internal.Predicate
    public boolean apply(Object obj) {
        return ImagePipeline.predicateForUri$lambda$16((Uri) this.f$0, (CacheKey) obj);
    }

    @Override // androidx.compose.foundation.layout.AlignmentLineProviderBlock
    public int calculateAlignmentLinePosition(Measured measured) {
        return ResolvedFlexItemInfo.alignSelf$lambda$0((Function1) this.f$0, measured);
    }

    @Override // com.amazon.rabbit.android.presentation.alert.notification.BlockingNotificationFragment.Callbacks
    public void onActionResult(int i2) {
        HelpActivity.mReloadPageCallbacks$lambda$0((HelpActivity) this.f$0, i2);
    }
}
