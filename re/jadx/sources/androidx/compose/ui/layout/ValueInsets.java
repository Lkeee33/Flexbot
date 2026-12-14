package androidx.compose.ui.layout;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: ValueInsets.android.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u00020\tHÖ\u0081\u0004¢\u0006\u0004\b\u001c\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\t8Æ\u0002¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\t8Æ\u0002¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0012\u0010\u000e\u001a\u00020\t8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0012\u0010\u0010\u001a\u00020\t8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b\u0088\u0001\u0002¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/layout/ValueInsets;", "", "packedValue", "", "constructor-impl", "(J)J", "getPackedValue", "()J", ViewProps.LEFT, "", "getLeft-impl", "(J)I", ViewProps.TOP, "getTop-impl", ViewProps.RIGHT, "getRight-impl", ViewProps.BOTTOM, "getBottom-impl", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "hashCode-impl", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class ValueInsets {
    private final long packedValue;

    private /* synthetic */ ValueInsets(long j2) {
        this.packedValue = j2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ValueInsets m8214boximpl(long j2) {
        return new ValueInsets(j2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m8215constructorimpl(long j2) {
        return j2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m8216equalsimpl(long j2, Object obj) {
        return (obj instanceof ValueInsets) && j2 == ((ValueInsets) obj).m8224unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m8217equalsimpl0(long j2, long j3) {
        return j2 == j3;
    }

    /* JADX INFO: renamed from: getBottom-impl, reason: not valid java name */
    public static final int m8218getBottomimpl(long j2) {
        return (int) (j2 & WebSocketProtocol.PAYLOAD_SHORT_MAX);
    }

    /* JADX INFO: renamed from: getLeft-impl, reason: not valid java name */
    public static final int m8219getLeftimpl(long j2) {
        return (int) ((j2 >>> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
    }

    /* JADX INFO: renamed from: getRight-impl, reason: not valid java name */
    public static final int m8220getRightimpl(long j2) {
        return (int) ((j2 >>> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
    }

    /* JADX INFO: renamed from: getTop-impl, reason: not valid java name */
    public static final int m8221getTopimpl(long j2) {
        return (int) ((j2 >>> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m8222hashCodeimpl(long j2) {
        return Long.hashCode(j2);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m8223toStringimpl(long j2) {
        StringBuilder sb = new StringBuilder("ValueInsets(");
        sb.append((int) ((j2 >>> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        sb.append(", ");
        sb.append((int) ((j2 >>> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        sb.append(", ");
        sb.append((int) ((j2 >>> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        sb.append(", ");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, (int) (j2 & WebSocketProtocol.PAYLOAD_SHORT_MAX), ')');
    }

    public boolean equals(Object obj) {
        return m8216equalsimpl(this.packedValue, obj);
    }

    public final long getPackedValue() {
        return this.packedValue;
    }

    public int hashCode() {
        return m8222hashCodeimpl(this.packedValue);
    }

    public String toString() {
        return m8223toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m8224unboximpl() {
        return this.packedValue;
    }
}
