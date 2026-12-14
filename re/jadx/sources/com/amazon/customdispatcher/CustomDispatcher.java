package com.amazon.customdispatcher;

import com.amazon.stubmapping.IStub;
import com.amazon.stubmapping.IStubMapper;
import java.util.HashSet;
import java.util.Set;
import okhttp3.mockwebserver.Dispatcher;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.RecordedRequest;

/* JADX INFO: loaded from: classes23.dex */
public class CustomDispatcher extends Dispatcher implements IStubMapper {
    private Set<IStub> stubSet = new HashSet();

    @Override // okhttp3.mockwebserver.Dispatcher
    public MockResponse dispatch(RecordedRequest recordedRequest) throws InterruptedException {
        return mapResponse(recordedRequest);
    }

    @Override // com.amazon.stubmapping.IStubMapper
    public MockResponse mapResponse(RecordedRequest recordedRequest) {
        int i2 = 0;
        IStub iStub = null;
        for (IStub iStub2 : this.stubSet) {
            if (iStub2.match(recordedRequest) && iStub2.isActive()) {
                i2++;
                iStub = iStub2;
            }
        }
        if (i2 == 1) {
            return iStub.supplyResponse(recordedRequest);
        }
        MockResponse mockResponse = new MockResponse();
        mockResponse.setResponseCode(404);
        return mockResponse;
    }

    @Override // com.amazon.stubmapping.IStubMapper
    public synchronized void putStub(IStub iStub) {
        this.stubSet.add(iStub);
    }

    @Override // com.amazon.stubmapping.IStubMapper
    public synchronized void removeStub(IStub iStub) {
        this.stubSet.remove(iStub);
    }

    @Override // com.amazon.stubmapping.IStubMapper
    public synchronized boolean reset() {
        this.stubSet.clear();
        return this.stubSet.isEmpty();
    }
}
