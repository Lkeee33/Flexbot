package com.amazon.flex.scheduling.data.instantoffers.repository.datasource;

import com.amazon.flex.scheduling.data.instantoffers.model.MapOverlay;
import com.amazon.flex.scheduling.data.repository.LocalDataSource;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: GetMapsOverlayLocalDataSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/repository/datasource/GetMapsOverlayLocalDataSource;", "Lcom/amazon/flex/scheduling/data/repository/LocalDataSource;", "", "Lcom/amazon/flex/scheduling/data/instantoffers/model/MapOverlay;", "getIgnoreTTL", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GetMapsOverlayLocalDataSource extends LocalDataSource<Long, MapOverlay> {
    Object getIgnoreTTL(Continuation<? super MapOverlay> continuation);
}
