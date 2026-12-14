package com.amazon.lastmile.mobile.network;

import com.amazonaws.services.s3.model.InstructionFileId;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressSerializers.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0014J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\rH\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/amazon/lastmile/mobile/network/IP4AddressSerializer;", "Lcom/amazon/lastmile/mobile/network/RegexAddressSerializer;", "<init>", "()V", "type", "", "getType", "()I", "name", "", "getName", "()Ljava/lang/String;", "toByte", "", "string", "toString", "byte", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IP4AddressSerializer extends RegexAddressSerializer {
    public static final IP4AddressSerializer INSTANCE = new IP4AddressSerializer();
    private static final int type = 1;
    private static final String name = "ip4";

    private IP4AddressSerializer() {
        super(4, "^([0-9]{1,3})\\.([0-9]{1,3})\\.([0-9]{1,3})\\.([0-9]{1,3})$", InstructionFileId.DOT);
    }

    @Override // com.amazon.lastmile.mobile.network.AddressSerializer
    public String getName() {
        return name;
    }

    @Override // com.amazon.lastmile.mobile.network.AddressSerializer
    public int getType() {
        return type;
    }

    @Override // com.amazon.lastmile.mobile.network.RegexAddressSerializer
    public byte toByte(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return (byte) Integer.parseInt(string);
    }

    @Override // com.amazon.lastmile.mobile.network.RegexAddressSerializer
    public String toString(byte b2) {
        return UByte.m21598toStringimpl(UByte.m21554constructorimpl(b2));
    }
}
