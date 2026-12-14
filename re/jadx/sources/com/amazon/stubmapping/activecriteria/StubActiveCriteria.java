package com.amazon.stubmapping.activecriteria;

import com.amazon.stubmapping.IStub;

/* JADX INFO: loaded from: classes18.dex */
public abstract class StubActiveCriteria implements IStubActiveCriteria {
    private final IStub dependentStub;

    public StubActiveCriteria(IStub iStub) {
        this.dependentStub = iStub;
    }

    @Override // com.amazon.stubmapping.activecriteria.IStubActiveCriteria
    public IStub getDependentStub() {
        return this.dependentStub;
    }
}
