package com.google.common.collect;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ForwardingObject {
    public abstract Object delegate();

    public String toString() {
        return delegate().toString();
    }
}
