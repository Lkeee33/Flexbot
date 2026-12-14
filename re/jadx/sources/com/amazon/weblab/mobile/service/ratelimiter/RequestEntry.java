package com.amazon.weblab.mobile.service.ratelimiter;

import com.amazon.weblab.mobile.model.CustomerInfo;
import com.amazon.weblab.mobile.model.SessionInfo;
import com.amazon.weblab.mobile.service.ServiceCallStatus;
import java.util.Collection;

/* JADX INFO: loaded from: classes18.dex */
class RequestEntry {
    private final CustomerInfo mCustomerInfo;
    private final long mElapsedRealtime;
    private final ServiceCallStatus mServiceCallStatus;
    private final SessionInfo mSessionInfo;
    private final Collection<String> mWeblabs;

    public RequestEntry(SessionInfo sessionInfo, CustomerInfo customerInfo, Collection<String> collection, ServiceCallStatus serviceCallStatus, long j2) {
        this.mSessionInfo = sessionInfo;
        this.mCustomerInfo = customerInfo;
        this.mWeblabs = collection;
        this.mServiceCallStatus = serviceCallStatus;
        this.mElapsedRealtime = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            RequestEntry requestEntry = (RequestEntry) obj;
            if (this.mElapsedRealtime == requestEntry.mElapsedRealtime && this.mSessionInfo.equals(requestEntry.mSessionInfo) && this.mCustomerInfo.equals(requestEntry.mCustomerInfo) && this.mWeblabs.equals(requestEntry.mWeblabs) && this.mServiceCallStatus == requestEntry.mServiceCallStatus) {
                return true;
            }
        }
        return false;
    }

    public CustomerInfo getCustomerInfo() {
        return this.mCustomerInfo;
    }

    public long getElapsedRealtime() {
        return this.mElapsedRealtime;
    }

    public ServiceCallStatus getServiceCallStatus() {
        return this.mServiceCallStatus;
    }

    public SessionInfo getSessionInfo() {
        return this.mSessionInfo;
    }

    public Collection<String> getWeblabs() {
        return this.mWeblabs;
    }

    public int hashCode() {
        int iHashCode = (this.mServiceCallStatus.hashCode() + ((this.mWeblabs.hashCode() + ((this.mCustomerInfo.hashCode() + (this.mSessionInfo.hashCode() * 31)) * 31)) * 31)) * 31;
        long j2 = this.mElapsedRealtime;
        return iHashCode + ((int) (j2 ^ (j2 >>> 32)));
    }
}
