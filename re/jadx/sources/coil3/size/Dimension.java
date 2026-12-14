package coil3.size;

import androidx.compose.animation.core.ArcMode$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: Dimension.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Dimension {

    /* JADX INFO: compiled from: Dimension.kt */
    @JvmInline
    public static final class Pixels implements Dimension {
        public final int px;

        public /* synthetic */ Pixels(int i2) {
            this.px = i2;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Pixels m10593boximpl(int i2) {
            return new Pixels(i2);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m10594constructorimpl(int i2) {
            if (i2 > 0) {
                return i2;
            }
            throw new IllegalArgumentException("px must be > 0.");
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m10595equalsimpl(int i2, Object obj) {
            return (obj instanceof Pixels) && i2 == ((Pixels) obj).px;
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m10596equalsimpl0(int i2, int i3) {
            return i2 == i3;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m10597hashCodeimpl(int i2) {
            return Integer.hashCode(i2);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m10598toStringimpl(int i2) {
            return ArcMode$$ExternalSyntheticOutline0.m(')', i2, "Pixels(px=");
        }

        public final boolean equals(Object obj) {
            return m10595equalsimpl(this.px, obj);
        }

        public final int hashCode() {
            return m10597hashCodeimpl(this.px);
        }

        public final String toString() {
            return m10598toStringimpl(this.px);
        }
    }

    /* JADX INFO: compiled from: Dimension.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/size/Dimension$Undefined;", "Lcoil3/size/Dimension;", "<init>", "()V", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Undefined implements Dimension {
        public static final Undefined INSTANCE = new Undefined();

        private Undefined() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Undefined);
        }

        public final int hashCode() {
            return -2093724603;
        }

        public final String toString() {
            return "Undefined";
        }
    }
}
