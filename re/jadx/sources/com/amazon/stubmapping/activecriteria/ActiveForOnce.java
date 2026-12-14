package com.amazon.stubmapping.activecriteria;

import com.amazon.stubmapping.IStub;

/* JADX INFO: loaded from: classes18.dex */
public class ActiveForOnce extends StubActiveCriteria {
    public ActiveForOnce(IStub iStub) {
        super(iStub);
    }

    @Override // com.amazon.stubmapping.activecriteria.IStubActiveCriteria
    public boolean isActive() {
        return getDependentStub().getServedCount() <= 0;
    }
}
