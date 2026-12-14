package com.amazon.lastmile.mobile.network;

import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressSerializers.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0011\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ShortAddressSerializer;", "Lcom/amazon/lastmile/mobile/network/AddressSerializer;", "type", "", "name", "", "<init>", "(ILjava/lang/String;)V", "getType", "()I", "getName", "()Ljava/lang/String;", "isValid", "", "bytes", "", "toString", "toBytes", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ShortAddressSerializer implements AddressSerializer {
    private final String name;
    private final int type;

    public ShortAddressSerializer(int i2, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.type = i2;
        this.name = name;
    }

    @Override // com.amazon.lastmile.mobile.network.AddressSerializer
    public String getName() {
        return this.name;
    }

    @Override // com.amazon.lastmile.mobile.network.AddressSerializer
    public int getType() {
        return this.type;
    }

    @Override // com.amazon.lastmile.mobile.network.AddressSerializer
    public boolean isValid(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return 2 == bytes.length;
    }

    @Override // com.amazon.lastmile.mobile.network.AddressSerializer
    public byte[] toBytes(Iterator<String> address) {
        Intrinsics.checkNotNullParameter(address, "address");
        if (!address.hasNext()) {
            throw new IllegalArgumentException("Missing address part");
        }
        int i2 = Integer.parseInt(address.next());
        if (i2 < 0 || i2 >= 65536) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return new byte[]{(byte) (i2 >> 8), (byte) i2};
    }

    @Override // com.amazon.lastmile.mobile.network.AddressSerializer
    public String toString(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return String.valueOf(((bytes[0] & 255) << 8) | (bytes[1] & 255));
    }
}
