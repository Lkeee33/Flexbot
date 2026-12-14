package com.amazon.rabbit.android.presentation.itinerary;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.itinerary.data.ItineraryPreviewManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryPreviewManagerImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/ItineraryPreviewManagerImpl;", "Lcom/amazon/rabbit/android/itinerary/data/ItineraryPreviewManager;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getItineraryPreview", "", "workflow", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItineraryPreviewManagerImpl implements ItineraryPreviewManager {
    public static final int $stable = 8;
    private final Context context;

    @Inject
    public ItineraryPreviewManagerImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.amazon.rabbit.android.itinerary.data.ItineraryPreviewManager
    public void getItineraryPreview(String workflow) {
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        ItineraryPreviewActivity.INSTANCE.start(this.context, workflow);
    }
}
