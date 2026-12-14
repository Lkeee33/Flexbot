package com.amazon.responseSupply;

import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.RecordedRequest;

/* JADX INFO: loaded from: classes18.dex */
public interface IResponseSupplier {
    MockResponse supplyResponse(RecordedRequest recordedRequest);
}
