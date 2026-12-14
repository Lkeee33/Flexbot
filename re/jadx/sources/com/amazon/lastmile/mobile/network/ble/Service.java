package com.amazon.lastmile.mobile.network.ble;

import java.util.List;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: Service.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/Service;", "", "uuid", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "getUuid", "()Ljava/util/UUID;", "characteristics", "", "Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "getCharacteristics", "()Ljava/util/List;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Service {
    List<Characteristic> getCharacteristics();

    UUID getUuid();
}
