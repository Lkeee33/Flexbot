package com.amazon.stubmapping.activecriteria;

import com.amazon.stubmapping.IStub;

/* JADX INFO: loaded from: classes18.dex */
public class ActiveUntil extends StubActiveCriteria {
    public ActiveUntil(IStub iStub) {
        super(iStub);
    }

    @Override // com.amazon.stubmapping.activecriteria.IStubActiveCriteria
    public boolean isActive() {
        return getDependentStub().getServedCount() <= 0;
    }
}
