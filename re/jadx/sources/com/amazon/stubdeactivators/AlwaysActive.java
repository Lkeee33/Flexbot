package com.amazon.stubdeactivators;

/* JADX INFO: loaded from: classes18.dex */
public class AlwaysActive implements IDeactivator {
    @Override // com.amazon.stubdeactivators.IDeactivator
    public boolean isDeactivatable() {
        return false;
    }
}
