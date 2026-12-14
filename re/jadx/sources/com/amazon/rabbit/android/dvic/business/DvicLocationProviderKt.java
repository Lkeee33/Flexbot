package com.amazon.rabbit.android.dvic.business;

import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DvicLocationProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, d2 = {"isTransporterInIndia", "", "Lcom/amazon/rabbit/android/dvic/business/DvicLocationProvider;", "(Lcom/amazon/rabbit/android/dvic/business/DvicLocationProvider;)Z", "RabbitDriverToVehicle-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DvicLocationProviderKt {
    public static final boolean isTransporterInIndia(DvicLocationProvider dvicLocationProvider) {
        Intrinsics.checkNotNullParameter(dvicLocationProvider, "<this>");
        return Intrinsics.areEqual(dvicLocationProvider.getTransporterCountry(), IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE);
    }
}
