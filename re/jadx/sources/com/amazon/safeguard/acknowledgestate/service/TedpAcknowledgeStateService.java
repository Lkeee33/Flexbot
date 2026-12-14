package com.amazon.safeguard.acknowledgestate.service;

import com.amazon.lastmile.mobile.services.Service;
import com.amazon.rabbit.android.messagebroker.GetUserDataMessageEmitterKt;
import com.amazon.safeguard.acknowledgestate.model.AcknowledgeModel;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: TedpAcknowledgeStateService.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/acknowledgestate/service/TedpAcknowledgeStateService;", "Lcom/amazon/lastmile/mobile/services/Service;", GetUserDataMessageEmitterKt.SUBSCRIBE, "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/safeguard/acknowledgestate/model/AcknowledgeModel;", "requestFlow", "acknowledge-state-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TedpAcknowledgeStateService extends Service {
    Flow<AcknowledgeModel> subscribe(Flow<AcknowledgeModel> requestFlow);
}
