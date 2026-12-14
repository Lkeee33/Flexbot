package com.amazon.lastmile.polaroid;

import com.amazon.lastmile.itinerary.models.PhotoAttributeType;
import com.amazon.lastmile.polaroid.models.PolaroidConfiguration;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: PolaroidConfigurationProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/polaroid/PolaroidConfigurationProvider;", "", "providePolaroidConfigurationProvider", "Lcom/amazon/lastmile/polaroid/models/PolaroidConfiguration;", "polaroid-shared-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PolaroidConfigurationProvider {

    /* JADX INFO: compiled from: PolaroidConfigurationProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static PolaroidConfiguration providePolaroidConfigurationProvider(PolaroidConfigurationProvider polaroidConfigurationProvider) {
            return PolaroidConfigurationProvider.super.providePolaroidConfigurationProvider();
        }
    }

    default PolaroidConfiguration providePolaroidConfigurationProvider() {
        return new PolaroidConfiguration(CollectionsKt___CollectionsKt.toSet(PhotoAttributeType.getEntries()), true, true, 0L, 0, 24, null);
    }
}
