package com.amazon.rabbit.android.data.deg.itinerary.metadata;

import com.amazon.rabbit.itinerarycontract.RefreshItineraryResponseMetadata;
import kotlin.Metadata;

/* JADX INFO: compiled from: RefreshItineraryMetadataDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u000f\u0010\b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/itinerary/metadata/RefreshItineraryMetadataDao;", "", "deleteMetadata", "", "updateMetadata", "metadata", "Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata;", "getMetadata", "getItineraryVersion", "", "()Ljava/lang/Long;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RefreshItineraryMetadataDao {
    void deleteMetadata();

    Long getItineraryVersion();

    RefreshItineraryResponseMetadata getMetadata();

    void updateMetadata(RefreshItineraryResponseMetadata metadata);
}
