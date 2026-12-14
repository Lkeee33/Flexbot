package com.amazon.rabbit.returns;

import kotlin.Metadata;

/* JADX INFO: compiled from: ReturnsEnhancementsGatingManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/ReturnsEnhancementsGatingManager;", "", "isReturnsTransportRequestDatabaseUpdatesEnabled", "", "isBusinessTypeRoutingEnabled", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReturnsEnhancementsGatingManager {
    boolean isBusinessTypeRoutingEnabled();

    boolean isReturnsTransportRequestDatabaseUpdatesEnabled();
}
