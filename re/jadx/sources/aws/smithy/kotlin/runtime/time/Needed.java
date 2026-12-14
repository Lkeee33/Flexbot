package aws.smithy.kotlin.runtime.time;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ParserCombinators.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Laws/smithy/kotlin/runtime/time/Needed;", "", "<init>", "()V", "Unknown", "Size", "Laws/smithy/kotlin/runtime/time/Needed$Size;", "Laws/smithy/kotlin/runtime/time/Needed$Unknown;", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Needed {

    /* JADX INFO: compiled from: ParserCombinators.kt */
    public static final class Size extends Needed {
        public final int size;

        public Size(int i2) {
            super(0);
            this.size = i2;
        }

        public static Size copy$default(Size size, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = size.size;
            }
            size.getClass();
            return new Size(i2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Size) && this.size == ((Size) obj).size;
        }

        public final int hashCode() {
            return Integer.hashCode(this.size);
        }

        public final String toString() {
            return SieveCache$$ExternalSyntheticOutline0.m(new StringBuilder("incomplete input needed ("), this.size, ')');
        }
    }

    /* JADX INFO: compiled from: ParserCombinators.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/time/Needed$Unknown;", "Laws/smithy/kotlin/runtime/time/Needed;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Unknown extends Needed {
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
            super(0);
        }

        public final String toString() {
            return "incomplete input";
        }
    }

    private Needed() {
    }

    public /* synthetic */ Needed(int i2) {
        this();
    }
}
