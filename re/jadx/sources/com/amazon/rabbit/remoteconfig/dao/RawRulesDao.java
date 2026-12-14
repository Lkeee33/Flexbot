package com.amazon.rabbit.remoteconfig.dao;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: RawRulesDao.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/dao/RawRulesDao;", "", "put", "", "fragmentId", "", "rules", "Lkotlinx/serialization/json/JsonElement;", "version", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVersion", "appconfig-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RawRulesDao {

    /* JADX INFO: compiled from: RawRulesDao.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object put$default(RawRulesDao rawRulesDao, String str, JsonElement jsonElement, String str2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: put");
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        return rawRulesDao.put(str, jsonElement, str2, continuation);
    }

    Object get(String str, Continuation<? super JsonElement> continuation);

    Object getVersion(String str, Continuation<? super String> continuation);

    Object put(String str, JsonElement jsonElement, String str2, Continuation<? super Unit> continuation);
}
