package com.amazon.location.nativeinterfaces;

import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import kotlin.Metadata;

/* JADX INFO: compiled from: InferredLocationProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/amazon/location/nativeinterfaces/InferredLocationProvider;", "", "addListener", "", "listener", "Lcom/amazon/location/nativeinterfaces/InferredLocationListener;", LocationCadenceMessageParser.KEY_STREAM, "Lcom/amazon/location/nativeinterfaces/InferredLocationStreamType;", "removeListener", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InferredLocationProvider {
    boolean addListener(InferredLocationListener listener, InferredLocationStreamType stream);

    boolean removeListener(InferredLocationListener listener, InferredLocationStreamType stream);
}
