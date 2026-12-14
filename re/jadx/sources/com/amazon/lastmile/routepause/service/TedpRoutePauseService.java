package com.amazon.lastmile.routepause.service;

import com.amazon.lastmile.mobile.services.Service;
import com.amazon.lastmile.routepause.models.TedpRoutePauseEnforcement;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: TedpRoutePauseService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/routepause/service/TedpRoutePauseService;", "Lcom/amazon/lastmile/mobile/services/Service;", "subscribeToEnforcementUpdates", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/lastmile/routepause/models/TedpRoutePauseEnforcement;", "enforcement", "route-pause-business-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TedpRoutePauseService extends Service {
    Flow<TedpRoutePauseEnforcement> subscribeToEnforcementUpdates(Flow<TedpRoutePauseEnforcement> enforcement);
}
