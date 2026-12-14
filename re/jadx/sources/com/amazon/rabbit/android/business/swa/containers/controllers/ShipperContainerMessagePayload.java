package com.amazon.rabbit.android.business.swa.containers.controllers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.minerva.JourneyIdentitySnapshotProvider;
import com.amazon.rabbit.androidPokedexLibrary.presentation.view.FluidicPlayerWebViewActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: ShipperContainerUtil.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/business/swa/containers/controllers/ShipperContainerMessagePayload;", "", "<init>", "()V", "COUNT", "", "CONTAINER_TYPE", "ADDRESS_ID", "EVENT_TS", "ACTION", FluidicPlayerWebViewActivity.COUNTRY_CODE, "CUSTOMER_TYPE", JourneyIdentitySnapshotProvider.KEY_SERVICE_AREA_ID, "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ShipperContainerMessagePayload {
    public static final int $stable = 0;
    public static final String ACTION = "action";
    public static final String ADDRESS_ID = "addressId";
    public static final String CONTAINER_TYPE = "containerType";
    public static final String COUNT = "count";
    public static final String COUNTRY_CODE = "countryCode";
    public static final String CUSTOMER_TYPE = "customerType";
    public static final String EVENT_TS = "eventTs";
    public static final ShipperContainerMessagePayload INSTANCE = new ShipperContainerMessagePayload();
    public static final String SERVICE_AREA_ID = "serviceAreaId";

    private ShipperContainerMessagePayload() {
    }
}
