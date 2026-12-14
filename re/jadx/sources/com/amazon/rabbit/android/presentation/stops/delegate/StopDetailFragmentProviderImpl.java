package com.amazon.rabbit.android.presentation.stops.delegate;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import com.amazon.rabbit.android.presentation.stops.ItineraryStopDetailFragment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopDetailFragmentProviderImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/stops/delegate/StopDetailFragmentProviderImpl;", "Lcom/amazon/rabbit/android/presentation/stops/delegate/StopDetailFragmentProvider;", "<init>", "()V", "newInstance", "Landroidx/fragment/app/Fragment;", "stopId", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StopDetailFragmentProviderImpl implements StopDetailFragmentProvider {
    public static final int $stable = 0;

    @Inject
    public StopDetailFragmentProviderImpl() {
    }

    @Override // com.amazon.rabbit.android.presentation.stops.delegate.StopDetailFragmentProvider
    public Fragment newInstance(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        ItineraryStopDetailFragment itineraryStopDetailFragmentNewInstance = ItineraryStopDetailFragment.newInstance(stopId);
        Intrinsics.checkNotNullExpressionValue(itineraryStopDetailFragmentNewInstance, "newInstance(...)");
        return itineraryStopDetailFragmentNewInstance;
    }
}
