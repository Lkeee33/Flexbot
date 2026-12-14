package com.amazon.lastmile.vehicletelemetryservice;

import com.amazon.lastmile.mobile.services.Service;
import com.amazon.lastmile.vehicletelemetryservice.models.ParkingBrakeEngaged;
import com.amazon.lastmile.vehicletelemetryservice.models.TelemetryEventRequest;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: TedpParkingBrakeEngagedService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/vehicletelemetryservice/TedpParkingBrakeEngagedService;", "Lcom/amazon/lastmile/mobile/services/Service;", "subscribeParkingBrakeEngaged", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/lastmile/vehicletelemetryservice/models/ParkingBrakeEngaged;", "request", "Lcom/amazon/lastmile/vehicletelemetryservice/models/TelemetryEventRequest;", "vehicle-telemetry-service-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TedpParkingBrakeEngagedService extends Service {
    Flow<ParkingBrakeEngaged> subscribeParkingBrakeEngaged(TelemetryEventRequest request) throws CancellationException;
}
