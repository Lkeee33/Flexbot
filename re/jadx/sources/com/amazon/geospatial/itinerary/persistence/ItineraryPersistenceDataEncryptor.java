package com.amazon.geospatial.itinerary.persistence;

import kotlin.Metadata;

/* JADX INFO: compiled from: ItineraryPersistenceDataEncryptor.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/itinerary/persistence/ItineraryPersistenceDataEncryptor;", "", "encrypt", "", "data", "decrypt", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ItineraryPersistenceDataEncryptor {
    byte[] decrypt(byte[] data);

    byte[] encrypt(byte[] data);
}
