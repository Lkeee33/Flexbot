package com.amazon.rabbit.android.lse;

import kotlin.Metadata;

/* JADX INFO: compiled from: LSERefreshContext.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\t\u001a\u00020\nH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/lse/LSERefreshContext;", "", "lastApiCallTime", "", "getLastApiCallTime", "()J", "isLSEModeActive", "", "()Z", "triggerPeriodicRefresh", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LSERefreshContext {
    long getLastApiCallTime();

    boolean isLSEModeActive();

    void triggerPeriodicRefresh();
}
