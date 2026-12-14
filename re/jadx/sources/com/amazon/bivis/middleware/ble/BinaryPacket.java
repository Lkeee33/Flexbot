package com.amazon.bivis.middleware.ble;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractTransmissionManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/bivis/middleware/ble/BinaryPacket;", "", "data", "Ljava/nio/ByteBuffer;", "isSecure", "", "<init>", "(Ljava/nio/ByteBuffer;Z)V", "getData", "()Ljava/nio/ByteBuffer;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BinaryPacket {
    private final ByteBuffer data;
    private final boolean isSecure;

    public BinaryPacket(ByteBuffer data, boolean z2) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.isSecure = z2;
    }

    public /* synthetic */ BinaryPacket(ByteBuffer byteBuffer, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteBuffer, (i2 & 2) != 0 ? true : z2);
    }

    public static /* synthetic */ BinaryPacket copy$default(BinaryPacket binaryPacket, ByteBuffer byteBuffer, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            byteBuffer = binaryPacket.data;
        }
        if ((i2 & 2) != 0) {
            z2 = binaryPacket.isSecure;
        }
        return binaryPacket.copy(byteBuffer, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ByteBuffer getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSecure() {
        return this.isSecure;
    }

    public final BinaryPacket copy(ByteBuffer data, boolean isSecure) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new BinaryPacket(data, isSecure);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BinaryPacket)) {
            return false;
        }
        BinaryPacket binaryPacket = (BinaryPacket) other;
        return Intrinsics.areEqual(this.data, binaryPacket.data) && this.isSecure == binaryPacket.isSecure;
    }

    public final ByteBuffer getData() {
        return this.data;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isSecure) + (this.data.hashCode() * 31);
    }

    public final boolean isSecure() {
        return this.isSecure;
    }

    public String toString() {
        return "BinaryPacket(data=" + this.data + ", isSecure=" + this.isSecure + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
