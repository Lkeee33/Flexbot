package com.amazon.geospatial.offline.storage;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.util.JsonExtentionsKt;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.geospatial.offline.RegionMetadata;
import com.amazon.geospatial.offline.RegionMetadataV3;
import com.amazon.geospatial.offline.management_v3.RegionDownloadMetadataV3;
import com.amazon.geospatial.offline.storage.data.LegacyRegionDownloadMetadata;
import com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager;
import com.amazon.majixplatform.log.MLog;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: OfflineRegionStorageManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010H\u0016J\u0018\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0015H\u0016J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010H\u0016J\u0010\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u0010H\u0016J\u0012\u0010#\u001a\u0004\u0018\u00010 2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/amazon/geospatial/offline/storage/OfflineRegionStorageManager;", "Lcom/amazon/geospatial/offline/storage/interfaces/IOfflineRegionStorageManager;", "offlineRegionStates", "Landroid/content/SharedPreferences;", "offlineRegionDownloads", "parser", "Lcom/google/gson/JsonParser;", "<init>", "(Landroid/content/SharedPreferences;Landroid/content/SharedPreferences;Lcom/google/gson/JsonParser;)V", "hasRegion", "", "regionId", "", "getRegionData", "Lcom/amazon/geospatial/offline/RegionMetadata;", "getAllRegionData", "", "setRegionData", "", "metadata", "getRegionDataV3", "Lcom/amazon/geospatial/offline/RegionMetadataV3;", "getAllRegionDataV3", "setRegionDataV3", "deleteRegionData", "getTemporaryDownload", "Lcom/amazon/geospatial/offline/storage/data/LegacyRegionDownloadMetadata;", "getAllTemporaryDownloads", "setTemporaryDownload", "downloadMetadata", "deleteTemporaryDownload", "setTemporaryDownloadV3", "Lcom/amazon/geospatial/offline/management_v3/RegionDownloadMetadataV3;", "deleteTemporaryDownloadV3", "getAllTemporaryDownloadsV3", "getTemporaryDownloadV3", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@SuppressLint({"ApplySharedPref"})
public final class OfflineRegionStorageManager implements IOfflineRegionStorageManager {
    private final SharedPreferences offlineRegionDownloads;
    private final SharedPreferences offlineRegionStates;
    private final JsonParser parser;

    public OfflineRegionStorageManager(SharedPreferences offlineRegionStates, SharedPreferences offlineRegionDownloads, JsonParser parser) {
        Intrinsics.checkNotNullParameter(offlineRegionStates, "offlineRegionStates");
        Intrinsics.checkNotNullParameter(offlineRegionDownloads, "offlineRegionDownloads");
        Intrinsics.checkNotNullParameter(parser, "parser");
        this.offlineRegionStates = offlineRegionStates;
        this.offlineRegionDownloads = offlineRegionDownloads;
        this.parser = parser;
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public void deleteRegionData(String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        this.offlineRegionStates.edit().remove(regionId).apply();
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public boolean deleteTemporaryDownload(String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        this.offlineRegionDownloads.edit().remove(regionId).commit();
        return true;
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public boolean deleteTemporaryDownloadV3(String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        return deleteTemporaryDownload(regionId);
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public List<RegionMetadata> getAllRegionData() {
        RegionMetadata regionMetadataSafeGetRegionMetadata;
        Collection<?> collectionValues = this.offlineRegionStates.getAll().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!(obj instanceof String) || StringsKt__StringsKt.isBlank((CharSequence) obj)) {
                MLog.e$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), PendingValue$$ExternalSyntheticOutline0.m(obj, "Unexpected value in storage: "), null, null, 12, null);
                regionMetadataSafeGetRegionMetadata = null;
            } else {
                regionMetadataSafeGetRegionMetadata = StorageDataConversionHelper.INSTANCE.safeGetRegionMetadata((String) obj, this.parser);
            }
            if (regionMetadataSafeGetRegionMetadata != null) {
                arrayList.add(regionMetadataSafeGetRegionMetadata);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public List<RegionMetadataV3> getAllRegionDataV3() {
        RegionMetadataV3 regionMetadataV3SafeGetRegionMetadataV3;
        Collection<?> collectionValues = this.offlineRegionStates.getAll().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!(obj instanceof String) || StringsKt__StringsKt.isBlank((CharSequence) obj)) {
                MLog.e$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), PendingValue$$ExternalSyntheticOutline0.m(obj, "Unexpected value in storage: "), null, null, 12, null);
                regionMetadataV3SafeGetRegionMetadataV3 = null;
            } else {
                regionMetadataV3SafeGetRegionMetadataV3 = StorageDataConversionHelper.INSTANCE.safeGetRegionMetadataV3((String) obj, this.parser);
            }
            if (regionMetadataV3SafeGetRegionMetadataV3 != null) {
                arrayList.add(regionMetadataV3SafeGetRegionMetadataV3);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public List<LegacyRegionDownloadMetadata> getAllTemporaryDownloads() {
        LegacyRegionDownloadMetadata legacyRegionDownloadMetadataSafeGetRegionDownloadMetadata;
        Collection<?> collectionValues = this.offlineRegionDownloads.getAll().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!(obj instanceof String) || StringsKt__StringsKt.isBlank((CharSequence) obj)) {
                MLog.e$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), PendingValue$$ExternalSyntheticOutline0.m(obj, "Unexpected value in storage: "), null, null, 12, null);
                legacyRegionDownloadMetadataSafeGetRegionDownloadMetadata = null;
            } else {
                legacyRegionDownloadMetadataSafeGetRegionDownloadMetadata = StorageDataConversionHelper.INSTANCE.safeGetRegionDownloadMetadata((String) obj, this.parser);
            }
            if (legacyRegionDownloadMetadataSafeGetRegionDownloadMetadata != null) {
                arrayList.add(legacyRegionDownloadMetadataSafeGetRegionDownloadMetadata);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public List<RegionDownloadMetadataV3> getAllTemporaryDownloadsV3() {
        RegionDownloadMetadataV3 regionDownloadMetadataV3SafeGetRegionDownloadMetadataV3;
        Collection<?> collectionValues = this.offlineRegionDownloads.getAll().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!(obj instanceof String) || StringsKt__StringsKt.isBlank((CharSequence) obj)) {
                MLog.e$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), PendingValue$$ExternalSyntheticOutline0.m(obj, "Unexpected value in storage: "), null, null, 12, null);
                regionDownloadMetadataV3SafeGetRegionDownloadMetadataV3 = null;
            } else {
                regionDownloadMetadataV3SafeGetRegionDownloadMetadataV3 = StorageDataConversionHelper.INSTANCE.safeGetRegionDownloadMetadataV3((String) obj, this.parser);
            }
            if (regionDownloadMetadataV3SafeGetRegionDownloadMetadataV3 != null) {
                arrayList.add(regionDownloadMetadataV3SafeGetRegionDownloadMetadataV3);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public RegionMetadata getRegionData(String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        String string = this.offlineRegionStates.getString(regionId, null);
        if (string != null) {
            return StorageDataConversionHelper.INSTANCE.safeGetRegionMetadata(string, this.parser);
        }
        return null;
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public RegionMetadataV3 getRegionDataV3(String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        String string = this.offlineRegionStates.getString(regionId, null);
        if (string != null) {
            return StorageDataConversionHelper.INSTANCE.safeGetRegionMetadataV3(string, this.parser);
        }
        return null;
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public LegacyRegionDownloadMetadata getTemporaryDownload(String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        String string = this.offlineRegionDownloads.getString(regionId, null);
        if (string != null) {
            return StorageDataConversionHelper.INSTANCE.safeGetRegionDownloadMetadata(string, this.parser);
        }
        return null;
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public RegionDownloadMetadataV3 getTemporaryDownloadV3(String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        String string = this.offlineRegionDownloads.getString(regionId, null);
        if (string != null) {
            return StorageDataConversionHelper.INSTANCE.safeGetRegionDownloadMetadataV3(string, this.parser);
        }
        return null;
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public boolean hasRegion(String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        return this.offlineRegionStates.contains(regionId);
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public void setRegionData(String regionId, RegionMetadata metadata) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.offlineRegionStates.edit().putString(regionId, JsonExtentionsKt.toJsonString$default(metadata, false, 1, null)).commit();
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public void setRegionDataV3(String regionId, RegionMetadataV3 metadata) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.offlineRegionStates.edit().putString(regionId, JsonExtentionsKt.toJsonString$default(metadata, false, 1, null)).apply();
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public boolean setTemporaryDownload(LegacyRegionDownloadMetadata downloadMetadata) {
        Intrinsics.checkNotNullParameter(downloadMetadata, "downloadMetadata");
        return this.offlineRegionDownloads.edit().putString(downloadMetadata.getRegionMetadata().getMedasId(), JsonExtentionsKt.toJsonString$default(downloadMetadata, false, 1, null)).commit();
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IOfflineRegionStorageManager
    public void setTemporaryDownloadV3(RegionDownloadMetadataV3 downloadMetadata) {
        Intrinsics.checkNotNullParameter(downloadMetadata, "downloadMetadata");
        this.offlineRegionDownloads.edit().putString(downloadMetadata.getRegionMetadata().getRegionId(), JsonExtentionsKt.toJsonString$default(downloadMetadata, false, 1, null)).apply();
    }
}
