package com.amazon.flex.scheduling.options.servicearea.business;

import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.flex.scheduling.shared.models.Either;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import io.reactivex.rxjava3.core.Observable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: ServiceAreaSelectionMediator.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0005H&R$\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R$\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/business/ServiceAreaSelectionMediator;", "", "openServiceAreas", "Lio/reactivex/rxjava3/core/Observable;", "", "", "getOpenServiceAreas", "()Lio/reactivex/rxjava3/core/Observable;", "setPrimaryServiceAreaResult", "Lcom/amazon/flex/scheduling/shared/models/Either;", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "", "getSetPrimaryServiceAreaResult", "setPrimaryServiceArea", ShipperContainerMessagePayload.SERVICE_AREA_ID, "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ServiceAreaSelectionMediator {
    Observable<Map<String, String>> getOpenServiceAreas();

    Observable<Either<DataFailure, Unit>> getSetPrimaryServiceAreaResult();

    void setPrimaryServiceArea(String serviceAreaId);
}
