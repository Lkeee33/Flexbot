package com.amplifyframework.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes18.dex */
public final class NoOpConsumer<T> implements Consumer<T> {
    private NoOpConsumer() {
    }

    @NonNull
    public static <T> NoOpConsumer<T> create() {
        return new NoOpConsumer<>();
    }

    @Override // com.amplifyframework.core.Consumer
    public void accept(@NonNull T t2) {
    }

    public boolean equals(@Nullable Object obj) {
        return obj instanceof NoOpConsumer;
    }

    public int hashCode() {
        return NoOpConsumer.class.hashCode();
    }

    @NonNull
    public String toString() {
        return "NoOpConsumer {}";
    }
}
