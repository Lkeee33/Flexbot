package com.amazon.lastmile.itinerary.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuestionModels.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/ImageTypes;", "", "<init>", "()V", ImageTypes.CUSTOMER_ITEM_IMAGES, "", ImageTypes.CATALOG_IMAGES, "shouldEncrypt", "", "type", "shouldEncrypt$itinerary_models_public_release", "shouldConvert", "shouldConvert$itinerary_models_public_release", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ImageTypes {
    public static final String CATALOG_IMAGES = "CATALOG_IMAGES";
    public static final String CUSTOMER_ITEM_IMAGES = "CUSTOMER_ITEM_IMAGES";
    public static final ImageTypes INSTANCE = new ImageTypes();

    private ImageTypes() {
    }

    public final boolean shouldConvert$itinerary_models_public_release(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return Intrinsics.areEqual(type, CATALOG_IMAGES);
    }

    public final boolean shouldEncrypt$itinerary_models_public_release(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return Intrinsics.areEqual(type, CUSTOMER_ITEM_IMAGES);
    }
}
