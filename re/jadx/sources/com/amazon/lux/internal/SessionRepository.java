package com.amazon.lux.internal;

import com.amazon.lux.api.model.LuxSessionType;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SessionRepository.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b`\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J$\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\fH&J8\u0010\u000e\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\fH&J>\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\u0012H&J\u001c\u0010\u0013\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\fH&J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\rH&J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u0017\u001a\u00020\u0007H&J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lux/internal/SessionRepository;", "", "lastActiveAt", "", "getLastActiveAt", "()J", "startHydration", "", "getSessionIdAsync", "type", "Lcom/amazon/lux/api/model/LuxSessionType;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function1;", "", "getSessionIdOrDefault", "default", "getRootAndSubSessionIdOrDefaults", "subSessionType", "Lkotlin/Function2;", "getLastActiveAtAsync", "updateSessionId", "id", "removeSessionId", "clearSubSessionIds", "updateLastActiveAt", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "close", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SessionRepository {
    void clearSubSessionIds();

    void close();

    long getLastActiveAt();

    void getLastActiveAtAsync(Function1<? super Long, Unit> callback);

    void getRootAndSubSessionIdOrDefaults(LuxSessionType subSessionType, Function1<? super LuxSessionType, String> function1, Function2<? super String, ? super String, Unit> callback);

    void getSessionIdAsync(LuxSessionType type, Function1<? super String, Unit> callback);

    void getSessionIdOrDefault(LuxSessionType type, Function1<? super LuxSessionType, String> function1, Function1<? super String, Unit> callback);

    void removeSessionId(LuxSessionType type);

    void startHydration();

    void updateLastActiveAt(long timestamp);

    void updateSessionId(LuxSessionType type, String id);
}
