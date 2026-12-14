package com.amazon.rabbit.android.communication.iris.locationprovider;

import android.content.Context;
import com.amazon.rabbit.android.location.LocationAttributes;
import com.amazon.rabbit.android.util.LocaleStore;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterLocationProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/locationprovider/LocationInfo;", "", "locationAttributes", "Lcom/amazon/rabbit/android/location/LocationAttributes;", "context", "Landroid/content/Context;", "<init>", "(Lcom/amazon/rabbit/android/location/LocationAttributes;Landroid/content/Context;)V", "countryCode", "", "locale", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationInfo {
    private final String countryCode;
    private final String locale;

    @Inject
    public LocationInfo(LocationAttributes locationAttributes, Context context) {
        Intrinsics.checkNotNullParameter(locationAttributes, "locationAttributes");
        Intrinsics.checkNotNullParameter(context, "context");
        this.countryCode = locationAttributes.getTransporterCountry();
        this.locale = LocaleStore.INSTANCE.getLocaleFromPref(context);
    }

    /* JADX INFO: renamed from: countryCode, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: locale, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }
}
