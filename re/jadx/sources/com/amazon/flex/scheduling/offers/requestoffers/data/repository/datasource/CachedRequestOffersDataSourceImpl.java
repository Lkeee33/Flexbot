package com.amazon.flex.scheduling.offers.requestoffers.data.repository.datasource;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.offers.requestoffers.data.OfferGroupModel;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CachedRequestOffersDataSourceImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u000bJ$\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u0011\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0012R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/data/repository/datasource/CachedRequestOffersDataSourceImpl;", "Lcom/amazon/flex/scheduling/offers/requestoffers/data/repository/datasource/CachedRequestOffersDataSource;", "<init>", "()V", "dataStore", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "Lcom/amazon/flex/scheduling/offers/requestoffers/data/OfferGroupModel;", "get", "key", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "set", "", "value", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remove", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CachedRequestOffersDataSourceImpl implements CachedRequestOffersDataSource {
    public static final int $stable = 8;
    private final ConcurrentHashMap<String, List<OfferGroupModel>> dataStore = new ConcurrentHashMap<>();

    @Override // com.amazon.flex.scheduling.data.repository.LocalDataSource
    public Object clear(Continuation<? super Unit> continuation) {
        this.dataStore.clear();
        return Unit.INSTANCE;
    }

    @Override // com.amazon.flex.scheduling.data.repository.LocalDataSource
    public /* bridge */ /* synthetic */ Object get(String str, Continuation<? super List<? extends OfferGroupModel>> continuation) {
        return get2(str, (Continuation<? super List<OfferGroupModel>>) continuation);
    }

    /* JADX INFO: renamed from: get, reason: avoid collision after fix types in other method */
    public Object get2(String str, Continuation<? super List<OfferGroupModel>> continuation) {
        return this.dataStore.get(str);
    }

    @Override // com.amazon.flex.scheduling.data.repository.LocalDataSource
    public /* bridge */ /* synthetic */ Object remove(String str, Continuation continuation) {
        return remove2(str, (Continuation<? super Unit>) continuation);
    }

    /* JADX INFO: renamed from: remove, reason: avoid collision after fix types in other method */
    public Object remove2(String str, Continuation<? super Unit> continuation) {
        this.dataStore.remove(str);
        return Unit.INSTANCE;
    }

    @Override // com.amazon.flex.scheduling.data.repository.LocalDataSource
    public /* bridge */ /* synthetic */ Object set(String str, List<? extends OfferGroupModel> list, Continuation continuation) {
        return set2(str, (List<OfferGroupModel>) list, (Continuation<? super Unit>) continuation);
    }

    /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
    public Object set2(String str, List<OfferGroupModel> list, Continuation<? super Unit> continuation) {
        this.dataStore.clear();
        this.dataStore.put(str, list);
        return Unit.INSTANCE;
    }
}
