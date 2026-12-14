package com.amazon.lastmile.mobile.security.asn1;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: Asn1PrimitiveNode.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0010\u001a\u00020\u0003J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/lastmile/mobile/security/asn1/Asn1PrimitiveNode;", "Lcom/amazon/lastmile/mobile/security/asn1/Asn1Node;", "tag", "", "tagClass", "Lcom/amazon/lastmile/mobile/security/asn1/TagClass;", "data", "", "dataOffset", "dataLength", "<init>", "(ILcom/amazon/lastmile/mobile/security/asn1/TagClass;[BII)V", "getTag", "()I", "getTagClass", "()Lcom/amazon/lastmile/mobile/security/asn1/TagClass;", "asInteger", "asLong", "", "asString", "", "asBytes", "asBoolean", "", "isNull", "asObjectIdentifier", "", "asNode", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Asn1PrimitiveNode implements Asn1Node {
    private final byte[] data;
    private final int dataLength;
    private final int dataOffset;
    private final int tag;
    private final TagClass tagClass;

    public Asn1PrimitiveNode(int i2, TagClass tagClass, byte[] data, int i3, int i4) {
        Intrinsics.checkNotNullParameter(tagClass, "tagClass");
        Intrinsics.checkNotNullParameter(data, "data");
        this.tag = i2;
        this.tagClass = tagClass;
        this.data = data;
        this.dataOffset = i3;
        this.dataLength = i4;
    }

    public final boolean asBoolean() {
        int i2 = this.dataLength;
        if (i2 == 1) {
            return this.data[this.dataOffset] == -1;
        }
        throw new IllegalStateException(j$a$$ExternalSyntheticOutline1.m(i2, "Cannot parse data as boolean: length = ").toString());
    }

    public final byte[] asBytes() {
        byte[] bArr = this.data;
        int i2 = this.dataOffset;
        return ArraysKt___ArraysJvmKt.copyOfRange(bArr, i2, this.dataLength + i2);
    }

    public final int asInteger() {
        int i2 = this.dataOffset;
        int i3 = this.dataLength;
        int i4 = i2 + i3;
        int i5 = i2 + (i3 < 4 ? 0 : i3 - 4);
        int i6 = this.data[i5];
        while (true) {
            i5++;
            if (i5 >= i4) {
                return i6;
            }
            i6 = (i6 << 8) | (this.data[i5] & 255);
        }
    }

    public final long asLong() {
        int i2 = this.dataOffset;
        int i3 = this.dataLength;
        int i4 = i2 + i3;
        int i5 = i2 + (i3 < 8 ? 0 : i3 - 8);
        long j2 = this.data[i5];
        while (true) {
            i5++;
            if (i5 >= i4) {
                return j2;
            }
            j2 = (j2 << 8) | (((long) this.data[i5]) & 255);
        }
    }

    public final Asn1Node asNode() {
        return new Asn1Decoder(this.data, this.dataOffset, this.dataLength).next();
    }

    public final int[] asObjectIdentifier() {
        int i2;
        ArrayList arrayList = new ArrayList();
        int i3 = this.dataOffset;
        int i4 = this.dataLength + i3;
        int i5 = i3 + 1;
        int i6 = this.data[i3] & 255;
        arrayList.add(Integer.valueOf(i6 / 40));
        arrayList.add(Integer.valueOf(i6 % 40));
        while (i5 < i4) {
            int i7 = 0;
            while (true) {
                i2 = i5 + 1;
                byte b2 = this.data[i5];
                i7 = (i7 << 7) | (b2 & 127);
                if ((b2 & 128) <= 0) {
                    break;
                }
                i5 = i2;
            }
            arrayList.add(Integer.valueOf(i7));
            i5 = i2;
        }
        return CollectionsKt___CollectionsKt.toIntArray(arrayList);
    }

    public final String asString() {
        byte[] bArr = this.data;
        int i2 = this.dataOffset;
        return StringsKt__StringsJVMKt.decodeToString$default(bArr, i2, i2 + this.dataLength, false, 4, null);
    }

    @Override // com.amazon.lastmile.mobile.security.asn1.Asn1Node
    public int getTag() {
        return this.tag;
    }

    @Override // com.amazon.lastmile.mobile.security.asn1.Asn1Node
    public TagClass getTagClass() {
        return this.tagClass;
    }

    public final boolean isNull() {
        return this.dataLength == 0;
    }
}
