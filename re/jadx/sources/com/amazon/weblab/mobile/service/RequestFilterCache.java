package com.amazon.weblab.mobile.service;

import com.amazon.weblab.mobile.model.CustomerInfo;
import com.amazon.weblab.mobile.model.SessionInfo;
import com.amazon.weblab.mobile.model.TreatmentAssignment;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes18.dex */
public class RequestFilterCache {
    private static final int CACHE_MAX_SIZE = 500;
    private static final int EXPIRATION_TIME_MILLISECONDS = 60000;
    public static final int EXPIRATION_TIME_SECONDS = 60;
    private Map<String, Long> requestsMap;
    private int triggerExpirationDate;
    private String weblabClientIdentifier;

    public RequestFilterCache(String str) {
        this(str, 60000);
    }

    public RequestFilterCache(String str, int i2) {
        this.requestsMap = null;
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("weblabClientIdentifier can't be null nor empty");
        }
        this.weblabClientIdentifier = str;
        this.triggerExpirationDate = i2;
        this.requestsMap = Collections.synchronizedMap(new LRUCache(500));
    }

    private String createKey(SessionInfo sessionInfo, CustomerInfo customerInfo, TreatmentAssignment treatmentAssignment) {
        StringBuilder sb = new StringBuilder();
        String directedId = "";
        sb.append(sessionInfo == null ? "" : sessionInfo.getSessionId());
        if (customerInfo != null && customerInfo.getDirectedId() != null) {
            directedId = customerInfo.getDirectedId();
        }
        sb.append(directedId);
        sb.append(treatmentAssignment.getWeblabName());
        sb.append(treatmentAssignment.getTreatment());
        return sb.toString();
    }

    public void addTriggerRequest(SessionInfo sessionInfo, CustomerInfo customerInfo, TreatmentAssignment treatmentAssignment) {
        addTriggerRequest(sessionInfo, customerInfo, treatmentAssignment, this.triggerExpirationDate);
    }

    public void addTriggerRequest(SessionInfo sessionInfo, CustomerInfo customerInfo, TreatmentAssignment treatmentAssignment, long j2) {
        this.requestsMap.put(createKey(sessionInfo, customerInfo, treatmentAssignment), Long.valueOf((j2 * 1000) + System.currentTimeMillis()));
    }

    public boolean isCacheHit(SessionInfo sessionInfo, CustomerInfo customerInfo, TreatmentAssignment treatmentAssignment) {
        Long l2 = this.requestsMap.get(createKey(sessionInfo, customerInfo, treatmentAssignment));
        return l2 != null && System.currentTimeMillis() < l2.longValue();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.requestsMap) {
            try {
                Set<String> setKeySet = this.requestsMap.keySet();
                if (setKeySet.isEmpty()) {
                    return "Empty map";
                }
                Iterator<String> it = setKeySet.iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(" ");
                }
                return sb.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
