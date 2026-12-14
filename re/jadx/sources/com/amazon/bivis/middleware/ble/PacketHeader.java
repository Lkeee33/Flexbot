package com.amazon.bivis.middleware.ble;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: AbstractTransmissionManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/amazon/bivis/middleware/ble/PacketHeader;", "", "tn", "", TypedValues.CycleType.S_WAVE_OFFSET, "", "<init>", "(BI)V", "buf", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)V", "getTn", "()B", "getOffset", "()I", "write", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PacketHeader {
    private final int offset;
    private final byte tn;

    /* JADX WARN: Illegal instructions before constructor call */
    public PacketHeader() {
        byte b2 = 0;
        this(b2, b2, 3, null);
    }

    public PacketHeader(byte b2, int i2) {
        this.tn = b2;
        this.offset = i2;
    }

    public /* synthetic */ PacketHeader(byte b2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? (byte) 0 : b2, (i3 & 2) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PacketHeader(ByteBuffer buf) {
        this(buf.get(), buf.getInt());
        Intrinsics.checkNotNullParameter(buf, "buf");
    }

    public static /* synthetic */ PacketHeader copy$default(PacketHeader packetHeader, byte b2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            b2 = packetHeader.tn;
        }
        if ((i3 & 2) != 0) {
            i2 = packetHeader.offset;
        }
        return packetHeader.copy(b2, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte getTn() {
        return this.tn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    public final PacketHeader copy(byte tn, int offset) {
        return new PacketHeader(tn, offset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PacketHeader)) {
            return false;
        }
        PacketHeader packetHeader = (PacketHeader) other;
        return this.tn == packetHeader.tn && this.offset == packetHeader.offset;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final byte getTn() {
        return this.tn;
    }

    public int hashCode() {
        return Integer.hashCode(this.offset) + (Byte.hashCode(this.tn) * 31);
    }

    public String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("PacketHeader(tn=", this.tn, ", offset=", this.offset, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public final void write(ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        buf.put(this.tn);
        buf.putInt(this.offset);
    }
}
