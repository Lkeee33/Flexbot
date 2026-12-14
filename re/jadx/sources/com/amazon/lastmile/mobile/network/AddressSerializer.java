package com.amazon.lastmile.mobile.network;

import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: Address.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J\u0016\u0010\u000f\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/AddressSerializer;", "", "type", "", "getType", "()I", "name", "", "getName", "()Ljava/lang/String;", "isValid", "", "bytes", "", "toString", "toBytes", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AddressSerializer {
    String getName();

    int getType();

    boolean isValid(byte[] bytes);

    byte[] toBytes(Iterator<String> address);

    String toString(byte[] bytes);
}
