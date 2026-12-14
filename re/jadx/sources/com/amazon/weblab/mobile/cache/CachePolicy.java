package com.amazon.weblab.mobile.cache;

import com.amazon.weblab.mobile.model.TreatmentAssignment;

/* JADX INFO: loaded from: classes18.dex */
abstract class CachePolicy implements ICachePolicy {
    private ICacheRefresher mCachePolicyListener;

    @Override // com.amazon.weblab.mobile.cache.ICachePolicy
    public void applyPolicy(TreatmentAssignment treatmentAssignment) {
        ICacheRefresher listener = getListener();
        if (listener == null || !hasExpired(treatmentAssignment)) {
            return;
        }
        listener.refresh();
    }

    public ICacheRefresher getListener() {
        return this.mCachePolicyListener;
    }

    public abstract boolean hasExpired(TreatmentAssignment treatmentAssignment);

    @Override // com.amazon.weblab.mobile.cache.ICachePolicy
    public void setListener(ICacheRefresher iCacheRefresher) {
        this.mCachePolicyListener = iCacheRefresher;
    }
}
