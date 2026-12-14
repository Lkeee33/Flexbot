package org.kotlincrypto.bitops.bits;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Counter.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lorg/kotlincrypto/bitops/bits/Counter;", "", "<init>", "()V", "Bit32", "Bit64", "Lorg/kotlincrypto/bitops/bits/Counter$Bit32;", "Lorg/kotlincrypto/bitops/bits/Counter$Bit64;", "org.kotlincrypto.bitops_bits_jvm"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Counter {
    public final Object code;

    /* JADX INFO: compiled from: Counter.kt */
    public static final class Bit32 extends Counter {
        public static final Companion Companion = new Companion(0);
        public static final int MAX_INCREMENT = 1048576;
        public int hi;
        public final int incrementBy;
        public int lo;

        /* JADX INFO: compiled from: Counter.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lorg/kotlincrypto/bitops/bits/Counter$Bit32$Companion;", "", "<init>", "()V", "MAX_INCREMENT", "", "org.kotlincrypto.bitops_bits_jvm"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(int i2) {
                this();
            }
        }

        public Bit32() {
            super(0);
            this.incrementBy = 64;
            this.lo = 0;
            this.hi = 0;
        }

        public Bit32(Bit32 bit32) {
            super(0);
            this.incrementBy = bit32.incrementBy;
            this.lo = bit32.lo;
            this.hi = bit32.hi;
        }
    }

    /* JADX INFO: compiled from: Counter.kt */
    public static final class Bit64 extends Counter {
        public static final Companion Companion = new Companion(0);
        public static final long MAX_INCREMENT = 1099511627776L;

        /* JADX INFO: compiled from: Counter.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lorg/kotlincrypto/bitops/bits/Counter$Bit64$Companion;", "", "<init>", "()V", "MAX_INCREMENT", "", "org.kotlincrypto.bitops_bits_jvm"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(int i2) {
                this();
            }
        }
    }

    private Counter() {
        this.code = new Object();
    }

    public /* synthetic */ Counter(int i2) {
        this();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Counter) && ((Counter) obj).hashCode() == hashCode();
    }

    public final int hashCode() {
        return this.code.hashCode() + ErrorCode.SYNC_EES;
    }

    public final String toString() {
        String strM;
        if (this instanceof Bit32) {
            StringBuilder sb = new StringBuilder("Bit32[lo=");
            Bit32 bit32 = (Bit32) this;
            sb.append(bit32.lo);
            sb.append(", hi=");
            sb.append(bit32.hi);
            sb.append(", incrementBy=");
            strM = SieveCache$$ExternalSyntheticOutline0.m(sb, bit32.incrementBy, AbstractJsonLexerKt.END_LIST);
        } else {
            if (!(this instanceof Bit64)) {
                throw new NoWhenBranchMatchedException();
            }
            strM = "Bit64[lo=0, hi=0, incrementBy=0]";
        }
        return "Counter." + strM + '@' + hashCode();
    }
}
