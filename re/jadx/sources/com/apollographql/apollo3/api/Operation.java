package com.apollographql.apollo3.api;

import com.apollographql.apollo3.api.Operation.Data;

/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes26.dex */
public interface Operation<D extends Data> extends Executable<D> {

    /* JADX INFO: compiled from: Operation.kt */
    public interface Data {
    }

    Adapter<D> adapter();

    String document();

    String id();

    String name();
}
