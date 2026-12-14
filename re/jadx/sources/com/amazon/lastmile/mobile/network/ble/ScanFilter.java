package com.amazon.lastmile.mobile.network.ble;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanFilter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/ScanFilter;", "", "<init>", "()V", "Service", "ManufacturerData", "Lcom/amazon/lastmile/mobile/network/ble/ScanFilter$ManufacturerData;", "Lcom/amazon/lastmile/mobile/network/ble/ScanFilter$Service;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ScanFilter {

    /* JADX INFO: compiled from: ScanFilter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/ScanFilter$ManufacturerData;", "Lcom/amazon/lastmile/mobile/network/ble/ScanFilter;", "id", "", "data", "", "dataMask", "<init>", "(I[B[B)V", "getId", "()I", "getData", "()[B", "getDataMask", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ManufacturerData extends ScanFilter {
        private final byte[] data;
        private final byte[] dataMask;
        private final int id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ManufacturerData(int i2, byte[] data, byte[] bArr) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.id = i2;
            this.data = data;
            this.dataMask = bArr;
            if (i2 < 0 || i2 >= 65536) {
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Company identifier must be 16-bits, was ").toString());
            }
            if (bArr != null && data.length != bArr.length) {
                throw new IllegalArgumentException("Data mask must be the same size as data");
            }
        }

        public /* synthetic */ ManufacturerData(int i2, byte[] bArr, byte[] bArr2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, bArr, (i3 & 4) != 0 ? null : bArr2);
        }

        public final byte[] getData() {
            return this.data;
        }

        public final byte[] getDataMask() {
            return this.dataMask;
        }

        public final int getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: ScanFilter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/ScanFilter$Service;", "Lcom/amazon/lastmile/mobile/network/ble/ScanFilter;", "uuid", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "<init>", "(Ljava/util/UUID;)V", "getUuid", "()Ljava/util/UUID;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Service extends ScanFilter {
        private final UUID uuid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Service(UUID uuid) {
            super(null);
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            this.uuid = uuid;
        }

        public final UUID getUuid() {
            return this.uuid;
        }
    }

    private ScanFilter() {
    }

    public /* synthetic */ ScanFilter(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
