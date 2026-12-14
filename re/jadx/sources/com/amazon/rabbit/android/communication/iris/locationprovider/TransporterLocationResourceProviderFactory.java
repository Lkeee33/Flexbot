package com.amazon.rabbit.android.communication.iris.locationprovider;

import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.platform.context.ResourceProvider;
import com.amazon.rabbit.platform.context.ResourceProviderFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterLocationProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/locationprovider/TransporterLocationResourceProviderFactory;", "Lcom/amazon/rabbit/platform/context/ResourceProviderFactory;", "<init>", "()V", "locationInfo", "Lcom/amazon/rabbit/android/communication/iris/locationprovider/LocationInfo;", "getLocationInfo$RabbitFeedback_Android_release", "()Lcom/amazon/rabbit/android/communication/iris/locationprovider/LocationInfo;", "setLocationInfo$RabbitFeedback_Android_release", "(Lcom/amazon/rabbit/android/communication/iris/locationprovider/LocationInfo;)V", "create", "Lcom/amazon/rabbit/platform/context/ResourceProvider;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TransporterLocationResourceProviderFactory implements ResourceProviderFactory {

    @Inject
    public LocationInfo locationInfo;

    @Override // com.amazon.rabbit.platform.context.ResourceProviderFactory
    public ResourceProvider create() {
        DaggerAndroid.inject(this);
        return new TransporterLocationProvider(getLocationInfo$RabbitFeedback_Android_release());
    }

    public final LocationInfo getLocationInfo$RabbitFeedback_Android_release() {
        LocationInfo locationInfo = this.locationInfo;
        if (locationInfo != null) {
            return locationInfo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationInfo");
        return null;
    }

    public final void setLocationInfo$RabbitFeedback_Android_release(LocationInfo locationInfo) {
        Intrinsics.checkNotNullParameter(locationInfo, "<set-?>");
        this.locationInfo = locationInfo;
    }
}
