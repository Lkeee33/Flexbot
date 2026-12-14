package kotlin.random;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformRandom.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class KotlinRandom extends java.util.Random {
    private static final Companion Companion = new Companion(0);
    private static final long serialVersionUID = 0;
    public final Random impl;
    public boolean seedInitialized;

    /* JADX INFO: compiled from: PlatformRandom.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u000f\u0010\u0004\u001a\u00020\u0005X\u0082Ô\b¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lkotlin/random/KotlinRandom$Companion;", "", "<init>", "()V", "serialVersionUID", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public KotlinRandom(Random impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.impl = impl;
    }

    @Override // java.util.Random
    public final int next(int i2) {
        return this.impl.nextBits(i2);
    }

    @Override // java.util.Random
    public final boolean nextBoolean() {
        return this.impl.nextBoolean();
    }

    @Override // java.util.Random
    public final void nextBytes(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.impl.nextBytes(bytes);
    }

    @Override // java.util.Random
    public final double nextDouble() {
        return this.impl.nextDouble();
    }

    @Override // java.util.Random
    public final float nextFloat() {
        return this.impl.nextFloat();
    }

    @Override // java.util.Random
    public final int nextInt() {
        return this.impl.nextInt();
    }

    @Override // java.util.Random
    public final int nextInt(int i2) {
        return this.impl.nextInt(i2);
    }

    @Override // java.util.Random
    public final long nextLong() {
        return this.impl.nextLong();
    }

    @Override // java.util.Random
    public final void setSeed(long j2) {
        if (this.seedInitialized) {
            throw new UnsupportedOperationException("Setting seed is not supported.");
        }
        this.seedInitialized = true;
    }
}
