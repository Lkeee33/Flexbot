package com.amazonaws.services.mobileanalytics;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.regions.Region;
import com.amazonaws.services.mobileanalytics.model.PutEventsRequest;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface AmazonMobileAnalytics {
    ResponseMetadata getCachedResponseMetadata(AmazonWebServiceRequest amazonWebServiceRequest);

    void putEvents(PutEventsRequest putEventsRequest) throws AmazonClientException;

    void setEndpoint(String str) throws IllegalArgumentException;

    void setRegion(Region region) throws IllegalArgumentException;

    void shutdown();
}
