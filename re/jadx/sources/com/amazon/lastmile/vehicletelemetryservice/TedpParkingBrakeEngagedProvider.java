package com.amazon.lastmile.vehicletelemetryservice;

import com.amazon.lastmile.vehicletelemetryservice.models.ParkingBrakeEngaged;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: TedpParkingBrakeEngagedProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/vehicletelemetryservice/TedpParkingBrakeEngagedProvider;", "", "parkingBrakeEngaged", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/lastmile/vehicletelemetryservice/models/ParkingBrakeEngaged;", "getParkingBrakeEngaged", "()Lkotlinx/coroutines/flow/StateFlow;", "isParkingBrakeEngagedSupported", "", "vehicle-telemetry-service-impl-consumer.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TedpParkingBrakeEngagedProvider {
    StateFlow<ParkingBrakeEngaged> getParkingBrakeEngaged();

    StateFlow<Boolean> isParkingBrakeEngagedSupported();
}
