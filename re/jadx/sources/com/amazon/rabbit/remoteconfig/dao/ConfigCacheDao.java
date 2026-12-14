package com.amazon.rabbit.remoteconfig.dao;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConfigCacheDao.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0005¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/dao/ConfigCacheDao;", "", "getAll", "", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putAll", "", "map", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "appconfig-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConfigCacheDao {
    Object clear(Continuation<? super Unit> continuation);

    Object getAll(Continuation<? super Map<String, String>> continuation);

    Object putAll(Map<String, String> map, Continuation<? super Unit> continuation);
}
