package com.amazon.stubmapping;

import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.RecordedRequest;

/* JADX INFO: loaded from: classes18.dex */
public interface IStubMapper {
    MockResponse mapResponse(RecordedRequest recordedRequest);

    void putStub(IStub iStub);

    void removeStub(IStub iStub);

    boolean reset();
}
