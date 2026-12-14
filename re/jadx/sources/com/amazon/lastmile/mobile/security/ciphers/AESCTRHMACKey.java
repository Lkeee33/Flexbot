package com.amazon.lastmile.mobile.security.ciphers;

import com.amazon.lastmile.mobile.security.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AESCTRHMACCipher.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/amazon/lastmile/mobile/security/ciphers/AESCTRHMACKey;", "Lcom/amazon/lastmile/mobile/security/SecretKey;", "keyMaterial", "", "segmentSize", "", "aad", "tagSize", "<init>", "([BI[BI)V", "getKeyMaterial", "()[B", "getSegmentSize", "()I", "getAad", "getTagSize", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AESCTRHMACKey implements SecretKey {
    private final byte[] aad;
    private final byte[] keyMaterial;
    private final int segmentSize;
    private final int tagSize;

    public AESCTRHMACKey(byte[] keyMaterial, int i2, byte[] aad, int i3) {
        Intrinsics.checkNotNullParameter(keyMaterial, "keyMaterial");
        Intrinsics.checkNotNullParameter(aad, "aad");
        this.keyMaterial = keyMaterial;
        this.segmentSize = i2;
        this.aad = aad;
        this.tagSize = i3;
    }

    public /* synthetic */ AESCTRHMACKey(byte[] bArr, int i2, byte[] bArr2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, (i4 & 2) != 0 ? 1024 : i2, (i4 & 4) != 0 ? new byte[0] : bArr2, (i4 & 8) != 0 ? 16 : i3);
    }

    public final byte[] getAad() {
        return this.aad;
    }

    public final byte[] getKeyMaterial() {
        return this.keyMaterial;
    }

    public final int getSegmentSize() {
        return this.segmentSize;
    }

    public final int getTagSize() {
        return this.tagSize;
    }
}
