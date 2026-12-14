package com.amazon.lastmile.routepause.itineraryActions;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.routepause.RoutePauseItineraryActionUploader;
import com.amazon.lastmile.routepause.models.RoutePauseItineraryActionUploadRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoutePauseItineraryActionUploaderImpl.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/lastmile/routepause/itineraryActions/RoutePauseItineraryActionUploaderImpl;", "Lcom/amazon/lastmile/routepause/RoutePauseItineraryActionUploader;", "<init>", "()V", "recordItineraryAction", "", "request", "Lcom/amazon/lastmile/routepause/models/RoutePauseItineraryActionUploadRequest;", "route-pause-business-impl-provider.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RoutePauseItineraryActionUploaderImpl implements RoutePauseItineraryActionUploader {
    public static final int $stable = 0;

    @Override // com.amazon.lastmile.routepause.RoutePauseItineraryActionUploader
    public void recordItineraryAction(RoutePauseItineraryActionUploadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        throw new Error("function `recordItineraryAction` should not be called from impl-provider.");
    }
}
