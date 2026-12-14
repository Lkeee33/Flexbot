package com.citibox.devices.domain;

import com.amazon.rabbit.android.presentation.pickup.fsm.FSMConstants;
import com.citibox.devices.domain.models.OpenRequestDomainModel;
import com.citibox.devices.domain.models.OpenResponseDomainModel;
import com.citibox.devices.domain.models.OperationRequestDomainModel;
import com.citibox.devices.domain.models.OperationResponseDomainModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DeviceRepository.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\tH¦@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/citibox/devices/domain/DeviceRepository;", "", FSMConstants.SNOW_APP_HOST, "Lcom/citibox/devices/domain/models/OpenResponseDomainModel;", "request", "Lcom/citibox/devices/domain/models/OpenRequestDomainModel;", "(Lcom/citibox/devices/domain/models/OpenRequestDomainModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "operation", "Lcom/citibox/devices/domain/models/OperationResponseDomainModel;", "Lcom/citibox/devices/domain/models/OperationRequestDomainModel;", "(Lcom/citibox/devices/domain/models/OperationRequestDomainModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface DeviceRepository {
    Object open(OpenRequestDomainModel openRequestDomainModel, Continuation<? super OpenResponseDomainModel> continuation);

    Object operation(OperationRequestDomainModel operationRequestDomainModel, Continuation<? super OperationResponseDomainModel> continuation);
}
