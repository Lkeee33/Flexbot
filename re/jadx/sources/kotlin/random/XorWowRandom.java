package kotlin.random;

import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: XorWowRandom.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class XorWowRandom extends Random implements Serializable {
    private static final Companion Companion = new Companion(0);
    private static final long serialVersionUID = 0;
    public int addend;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8912v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f8913w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8914x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f8915y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f8916z;

    /* JADX INFO: compiled from: XorWowRandom.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u000f\u0010\u0004\u001a\u00020\u0005X\u0082Ô\b¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lkotlin/random/XorWowRandom$Companion;", "", "<init>", "()V", "serialVersionUID", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public XorWowRandom(int i2, int i3) {
        int i4 = ~i2;
        this.f8914x = i2;
        this.f8915y = i3;
        this.f8916z = 0;
        this.f8913w = 0;
        this.f8912v = i4;
        this.addend = (i2 << 10) ^ (i3 >>> 4);
        if ((i2 | i3 | i4) == 0) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.");
        }
        for (int i5 = 0; i5 < 64; i5++) {
            nextInt();
        }
    }

    @Override // kotlin.random.Random
    public final int nextBits(int i2) {
        return RandomKt.takeUpperBits(nextInt(), i2);
    }

    @Override // kotlin.random.Random
    public final int nextInt() {
        int i2 = this.f8914x;
        int i3 = i2 ^ (i2 >>> 2);
        this.f8914x = this.f8915y;
        this.f8915y = this.f8916z;
        this.f8916z = this.f8913w;
        int i4 = this.f8912v;
        this.f8913w = i4;
        int i5 = ((i3 ^ (i3 << 1)) ^ i4) ^ (i4 << 4);
        this.f8912v = i5;
        int i6 = this.addend + 362437;
        this.addend = i6;
        return i5 + i6;
    }
}
