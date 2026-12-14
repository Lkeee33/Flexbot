package com.amazon.lastmile.routepause;

import kotlin.Metadata;
import kotlinx.datetime.Instant;

/* JADX INFO: compiled from: RoutePauseTimeProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/routepause/RoutePauseTimeProvider;", "", "now", "Lkotlinx/datetime/Instant;", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RoutePauseTimeProvider {
    Instant now();
}
