package io.ktor.utils.io.jvm.javaio;

/* JADX INFO: compiled from: Pollers.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface Parking<T> {
    void park(long j2);

    void unpark(T t2);
}
