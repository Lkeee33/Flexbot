package com.amazon.bivis.middleware.ble;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;
import org.bouncycastle.cms.CMSAttributeTableGenerator;

/* JADX INFO: compiled from: AbstractTransmissionManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/amazon/bivis/middleware/ble/ContentHeader;", "", CMSAttributeTableGenerator.CONTENT_TYPE, "", "contentLength", "", "<init>", "(BI)V", "buf", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)V", "getContentType", "()B", "getContentLength", "()I", "write", "", "isCompressed", "", "isEncrypted", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class ContentHeader {
    private final int contentLength;
    private final byte contentType;

    /* JADX WARN: Illegal instructions before constructor call */
    public ContentHeader() {
        byte b2 = 0;
        this(b2, b2, 3, null);
    }

    public ContentHeader(byte b2, int i2) {
        this.contentType = b2;
        this.contentLength = i2;
    }

    public /* synthetic */ ContentHeader(byte b2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? (byte) 0 : b2, (i3 & 2) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentHeader(ByteBuffer buf) {
        this(buf.get(), buf.getInt());
        Intrinsics.checkNotNullParameter(buf, "buf");
    }

    public static /* synthetic */ ContentHeader copy$default(ContentHeader contentHeader, byte b2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            b2 = contentHeader.contentType;
        }
        if ((i3 & 2) != 0) {
            i2 = contentHeader.contentLength;
        }
        return contentHeader.copy(b2, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getContentLength() {
        return this.contentLength;
    }

    public final ContentHeader copy(byte contentType, int contentLength) {
        return new ContentHeader(contentType, contentLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentHeader)) {
            return false;
        }
        ContentHeader contentHeader = (ContentHeader) other;
        return this.contentType == contentHeader.contentType && this.contentLength == contentHeader.contentLength;
    }

    public final int getContentLength() {
        return this.contentLength;
    }

    public final byte getContentType() {
        return this.contentType;
    }

    public int hashCode() {
        return Integer.hashCode(this.contentLength) + (Byte.hashCode(this.contentType) * 31);
    }

    public final boolean isCompressed() {
        return (this.contentType & 1) != 0;
    }

    public final boolean isEncrypted() {
        return (this.contentType & 2) != 0;
    }

    public String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("ContentHeader(contentType=", this.contentType, ", contentLength=", this.contentLength, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public final void write(ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        buf.put(this.contentType);
        buf.putInt(this.contentLength);
    }
}
