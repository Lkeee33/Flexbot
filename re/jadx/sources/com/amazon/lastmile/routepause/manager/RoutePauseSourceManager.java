package com.amazon.lastmile.routepause.manager;

import com.amazon.lastmile.routepause.models.RoutePauseEnrichmentData;
import com.amazon.rabbit.android.data.deg.EnrichmentsDatabase;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RoutePauseSourceManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H¦@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/routepause/manager/RoutePauseSourceManager;", "", "processEnrichments", "", EnrichmentsDatabase.DATABASE_NAME, "", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentData;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RoutePauseSourceManager {
    Object processEnrichments(List<RoutePauseEnrichmentData> list, Continuation<? super Unit> continuation);
}
