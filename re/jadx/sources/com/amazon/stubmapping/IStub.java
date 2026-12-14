package com.amazon.stubmapping;

import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.RecordedRequest;

/* JADX INFO: loaded from: classes18.dex */
public interface IStub {
    int getServedCount();

    String getUUID();

    boolean isActive();

    boolean match(RecordedRequest recordedRequest);

    MockResponse supplyResponse(RecordedRequest recordedRequest);
}
