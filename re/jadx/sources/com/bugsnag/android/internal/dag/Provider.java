package com.bugsnag.android.internal.dag;

/* JADX INFO: compiled from: Provider.kt */
/* JADX INFO: loaded from: classes27.dex */
public interface Provider<E> {
    E get();

    E getOrNull();

    boolean isComplete();
}
