package com.amazon.lastmile.mobile.network.stream.id;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StreamId.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081@\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u000f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/stream/id/StreamId;", "", "id", "", "constructor-impl", "(I)I", "getId", "()I", "equals", "", "other", "hashCode", "toString", "", "Companion", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
public final class StreamId {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int id;

    /* JADX INFO: compiled from: StreamId.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/mobile/network/stream/id/StreamId$Companion;", "", "<init>", "()V", "of", "Lcom/amazon/lastmile/mobile/network/stream/id/StreamId;", "id", "", "of-ax-CO7g", "(I)I", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: of-ax-CO7g, reason: not valid java name */
        public final int m13553ofaxCO7g(int id) {
            return StreamId.m13547constructorimpl(id);
        }
    }

    private /* synthetic */ StreamId(int i2) {
        this.id = i2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ StreamId m13546boximpl(int i2) {
        return new StreamId(i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m13547constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m13548equalsimpl(int i2, Object obj) {
        return (obj instanceof StreamId) && i2 == ((StreamId) obj).m13552unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m13549equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m13550hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m13551toStringimpl(int i2) {
        return Transition$$ExternalSyntheticLambda2.m(i2, "StreamId(id=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public boolean equals(Object other) {
        return m13548equalsimpl(this.id, other);
    }

    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        return m13550hashCodeimpl(this.id);
    }

    public String toString() {
        return m13551toStringimpl(this.id);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m13552unboximpl() {
        return this.id;
    }
}
