package a;

import app.cash.sqldelight.adapter.primitive.IntColumnAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntColumnAdapter f177a;

    public E(IntColumnAdapter expirationTimeAdapter) {
        Intrinsics.checkNotNullParameter(expirationTimeAdapter, "expirationTimeAdapter");
        this.f177a = expirationTimeAdapter;
    }
}
