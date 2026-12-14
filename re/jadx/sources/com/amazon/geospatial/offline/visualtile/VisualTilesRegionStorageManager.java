package com.amazon.geospatial.offline.visualtile;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import com.amazon.geo.mapsv2.util.JsonExtentionsKt;
import com.amazon.majixplatform.log.MLog;
import com.amazon.majixplatform.util.MajixPlatformModule;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: VisualTilesRegionStorageManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u001e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0016J\u0014\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0002\b\u0003\u0018\u00010\u0019H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/VisualTilesRegionStorageManager;", "Lcom/amazon/geospatial/offline/visualtile/IVisualTilesRegionStorageManager;", "visualTilesRegionStates", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "hasRegion", "", "regionId", "", "hasMapLibreRegionData", "hasCellBasedData", "getMapLibreRegionData", "", "", "getCellBasedRegionData", "setMapLibreRegionData", "", "ids", "setCellBasedRegionData", "cellBasedIds", "deleteRegionData", "deleteMapLibreRegionData", "deleteCellBasedRegionData", "getAllRegionData", "", "getAllCellBasedIds", "getMapLibreIdCount", "", "getCellBasedIdCount", "getAllMapLibreIds", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@SuppressLint({"ApplySharedPref"})
public final class VisualTilesRegionStorageManager implements IVisualTilesRegionStorageManager {
    private static final String TAG = "VisualTilesRegionStorageManager";
    private final SharedPreferences visualTilesRegionStates;

    public VisualTilesRegionStorageManager(SharedPreferences visualTilesRegionStates) {
        Intrinsics.checkNotNullParameter(visualTilesRegionStates, "visualTilesRegionStates");
        this.visualTilesRegionStates = visualTilesRegionStates;
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public void deleteCellBasedRegionData(String regionId) {
        RegionIds regionIds;
        List<Long> listEmptyList;
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        try {
            String string = this.visualTilesRegionStates.getString(regionId, null);
            if (string != null) {
                Object objFromJson = MajixPlatformModule.INSTANCE.getGson().fromJson(RegionIds.class, string);
                if (objFromJson == null) {
                    throw new JsonSyntaxException("Gson returned null for type " + Reflection.getOrCreateKotlinClass(RegionIds.class).getSimpleName());
                }
                regionIds = (RegionIds) objFromJson;
            } else {
                regionIds = null;
            }
        } catch (Exception e2) {
            MLog.w$default(MLog.INSTANCE, TAG, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Failed to parse existing data for ID: ", regionId), e2, null, 8, null);
        }
        List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        if (regionIds == null || (listEmptyList = regionIds.getMapLibreIds()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        RegionIds regionIds2 = new RegionIds(listEmptyList2, listEmptyList);
        SharedPreferences.Editor editorEdit = this.visualTilesRegionStates.edit();
        if (regionIds2.getMapLibreIds().isEmpty()) {
            editorEdit.remove(regionId);
            MLog mLog = MLog.INSTANCE;
        } else {
            editorEdit.putString(regionId, JsonExtentionsKt.toJsonString$default(regionIds2, false, 1, null));
            MLog mLog2 = MLog.INSTANCE;
            Objects.toString(regionIds2.getMapLibreIds());
        }
        editorEdit.apply();
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public void deleteMapLibreRegionData(String regionId) {
        RegionIds regionIds;
        List<Long> listEmptyList;
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        try {
            String string = this.visualTilesRegionStates.getString(regionId, null);
            if (string != null) {
                Object objFromJson = MajixPlatformModule.INSTANCE.getGson().fromJson(RegionIds.class, string);
                if (objFromJson == null) {
                    throw new JsonSyntaxException("Gson returned null for type " + Reflection.getOrCreateKotlinClass(RegionIds.class).getSimpleName());
                }
                regionIds = (RegionIds) objFromJson;
            } else {
                regionIds = null;
            }
        } catch (Exception e2) {
            MLog.w$default(MLog.INSTANCE, TAG, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Failed to parse existing data for ID: ", regionId), e2, null, 8, null);
        }
        if (regionIds == null || (listEmptyList = regionIds.getCellBasedIds()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        RegionIds regionIds2 = new RegionIds(listEmptyList, CollectionsKt__CollectionsKt.emptyList());
        SharedPreferences.Editor editorEdit = this.visualTilesRegionStates.edit();
        if (regionIds2.getCellBasedIds().isEmpty()) {
            editorEdit.remove(regionId);
            MLog mLog = MLog.INSTANCE;
        } else {
            editorEdit.putString(regionId, JsonExtentionsKt.toJsonString$default(regionIds2, false, 1, null));
            MLog mLog2 = MLog.INSTANCE;
            Objects.toString(regionIds2.getCellBasedIds());
        }
        editorEdit.apply();
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public void deleteRegionData(String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        SharedPreferences.Editor editorEdit = this.visualTilesRegionStates.edit();
        editorEdit.remove(regionId);
        editorEdit.apply();
        Unit unit = Unit.INSTANCE;
        MLog mLog = MLog.INSTANCE;
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public List<Long> getAllCellBasedIds() {
        ArrayList arrayList = new ArrayList();
        Map<String, ?> all = this.visualTilesRegionStates.getAll();
        if (all != null) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    try {
                        String string = value.toString();
                        if (string != null) {
                            JSONArray jSONArray = new JSONObject(string).getJSONArray("cellBasedIds");
                            int length = jSONArray.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                arrayList.add(Long.valueOf(jSONArray.getLong(i2)));
                            }
                        }
                    } catch (Exception e2) {
                        MLog.e$default(MLog.INSTANCE, TAG, Camera2CameraImpl$$ExternalSyntheticOutline1.m("Error processing region ", key, ": ", e2.getMessage()), null, null, 12, null);
                    }
                }
                MLog.e$default(MLog.INSTANCE, TAG, "Region " + key + " has null data", null, null, 12, null);
            }
        }
        MLog mLog = MLog.INSTANCE;
        arrayList.toString();
        return arrayList;
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public List<Long> getAllMapLibreIds() {
        ArrayList arrayList = new ArrayList();
        Map<String, ?> all = this.visualTilesRegionStates.getAll();
        if (all != null) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    try {
                        String string = value.toString();
                        if (string != null) {
                            JSONArray jSONArray = new JSONObject(string).getJSONArray("mapLibreIds");
                            int length = jSONArray.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                arrayList.add(Long.valueOf(jSONArray.getLong(i2)));
                            }
                        }
                    } catch (Exception e2) {
                        MLog.e$default(MLog.INSTANCE, TAG, Camera2CameraImpl$$ExternalSyntheticOutline1.m("Error processing region ", key, ": ", e2.getMessage()), null, null, 12, null);
                    }
                }
                MLog.e$default(MLog.INSTANCE, TAG, "Region " + key + " has null data", null, null, 12, null);
            }
        }
        MLog mLog = MLog.INSTANCE;
        arrayList.toString();
        return arrayList;
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public Map<String, ?> getAllRegionData() {
        Map<String, ?> all = this.visualTilesRegionStates.getAll();
        if (all == null) {
            return null;
        }
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            entry.getKey();
            Object value = entry.getValue();
            MLog mLog = MLog.INSTANCE;
            Objects.toString(value);
        }
        return all;
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public int getCellBasedIdCount() {
        int size = 0;
        for (String str : this.visualTilesRegionStates.getAll().keySet()) {
            Intrinsics.checkNotNull(str);
            List<Long> cellBasedRegionData = getCellBasedRegionData(str);
            size += cellBasedRegionData != null ? cellBasedRegionData.size() : 0;
        }
        MLog mLog = MLog.INSTANCE;
        return size;
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public List<Long> getCellBasedRegionData(String regionId) {
        RegionIds regionIds;
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        try {
            String string = this.visualTilesRegionStates.getString(regionId, null);
            if (string != null) {
                Object objFromJson = MajixPlatformModule.INSTANCE.getGson().fromJson(RegionIds.class, string);
                if (objFromJson == null) {
                    throw new JsonSyntaxException("Gson returned null for type " + Reflection.getOrCreateKotlinClass(RegionIds.class).getSimpleName());
                }
                regionIds = (RegionIds) objFromJson;
            } else {
                regionIds = null;
            }
            List<Long> cellBasedIds = regionIds != null ? regionIds.getCellBasedIds() : null;
            MLog mLog = MLog.INSTANCE;
            Objects.toString(cellBasedIds);
            return cellBasedIds;
        } catch (Exception unused) {
            MLog.e$default(MLog.INSTANCE, TAG, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Error retrieving cell-based region data for ID: ", regionId), null, null, 12, null);
            return null;
        }
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public int getMapLibreIdCount() {
        int size = 0;
        for (String str : this.visualTilesRegionStates.getAll().keySet()) {
            Intrinsics.checkNotNull(str);
            List<Long> mapLibreRegionData = getMapLibreRegionData(str);
            size += mapLibreRegionData != null ? mapLibreRegionData.size() : 0;
        }
        MLog mLog = MLog.INSTANCE;
        return size;
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public List<Long> getMapLibreRegionData(String regionId) {
        RegionIds regionIds;
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        try {
            String string = this.visualTilesRegionStates.getString(regionId, null);
            if (string != null) {
                Object objFromJson = MajixPlatformModule.INSTANCE.getGson().fromJson(RegionIds.class, string);
                if (objFromJson == null) {
                    throw new JsonSyntaxException("Gson returned null for type " + Reflection.getOrCreateKotlinClass(RegionIds.class).getSimpleName());
                }
                regionIds = (RegionIds) objFromJson;
            } else {
                regionIds = null;
            }
            List<Long> mapLibreIds = regionIds != null ? regionIds.getMapLibreIds() : null;
            MLog mLog = MLog.INSTANCE;
            Objects.toString(mapLibreIds);
            return mapLibreIds;
        } catch (Exception e2) {
            MLog.e$default(MLog.INSTANCE, TAG, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Error retrieving MapLibre region data for ID: ", regionId), e2, null, 8, null);
            return null;
        }
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public boolean hasCellBasedData(String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        boolean zContains = this.visualTilesRegionStates.contains(regionId);
        List<Long> cellBasedRegionData = getCellBasedRegionData(regionId);
        boolean z2 = zContains && !(cellBasedRegionData == null || cellBasedRegionData.isEmpty());
        MLog mLog = MLog.INSTANCE;
        return z2;
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public boolean hasMapLibreRegionData(String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        boolean zContains = this.visualTilesRegionStates.contains(regionId);
        List<Long> mapLibreRegionData = getMapLibreRegionData(regionId);
        boolean z2 = zContains && !(mapLibreRegionData == null || mapLibreRegionData.isEmpty());
        MLog mLog = MLog.INSTANCE;
        return z2;
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public boolean hasRegion(String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        return this.visualTilesRegionStates.contains(regionId);
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public void setCellBasedRegionData(String regionId, List<Long> cellBasedIds) {
        RegionIds regionIds;
        List<Long> listEmptyList;
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(cellBasedIds, "cellBasedIds");
        try {
            String string = this.visualTilesRegionStates.getString(regionId, null);
            if (string != null) {
                Object objFromJson = MajixPlatformModule.INSTANCE.getGson().fromJson(RegionIds.class, string);
                if (objFromJson == null) {
                    throw new JsonSyntaxException("Gson returned null for type " + Reflection.getOrCreateKotlinClass(RegionIds.class).getSimpleName());
                }
                regionIds = (RegionIds) objFromJson;
            } else {
                regionIds = null;
            }
        } catch (Exception e2) {
            MLog.w$default(MLog.INSTANCE, TAG, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Failed to parse existing data for ID: ", regionId), e2, null, 8, null);
        }
        MLog mLog = MLog.INSTANCE;
        List<Long> mapLibreIds = regionIds != null ? regionIds.getMapLibreIds() : null;
        List<Long> cellBasedIds2 = regionIds != null ? regionIds.getCellBasedIds() : null;
        Objects.toString(mapLibreIds);
        Objects.toString(cellBasedIds2);
        if (regionIds == null || (listEmptyList = regionIds.getMapLibreIds()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        RegionIds regionIds2 = new RegionIds(cellBasedIds, listEmptyList);
        SharedPreferences.Editor editorEdit = this.visualTilesRegionStates.edit();
        editorEdit.putString(regionId, JsonExtentionsKt.toJsonString$default(regionIds2, false, 1, null));
        editorEdit.apply();
        List<Long> mapLibreIds2 = regionIds2.getMapLibreIds();
        List<Long> cellBasedIds3 = regionIds2.getCellBasedIds();
        Objects.toString(mapLibreIds2);
        Objects.toString(cellBasedIds3);
    }

    @Override // com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager
    public void setMapLibreRegionData(String regionId, List<Long> ids) {
        RegionIds regionIds;
        List<Long> listEmptyList;
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(ids, "ids");
        try {
            String string = this.visualTilesRegionStates.getString(regionId, null);
            if (string != null) {
                Object objFromJson = MajixPlatformModule.INSTANCE.getGson().fromJson(RegionIds.class, string);
                if (objFromJson == null) {
                    throw new JsonSyntaxException("Gson returned null for type " + Reflection.getOrCreateKotlinClass(RegionIds.class).getSimpleName());
                }
                regionIds = (RegionIds) objFromJson;
            } else {
                regionIds = null;
            }
        } catch (Exception e2) {
            MLog.w$default(MLog.INSTANCE, TAG, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Failed to parse existing data for ID: ", regionId), e2, null, 8, null);
        }
        MLog mLog = MLog.INSTANCE;
        List<Long> mapLibreIds = regionIds != null ? regionIds.getMapLibreIds() : null;
        List<Long> cellBasedIds = regionIds != null ? regionIds.getCellBasedIds() : null;
        Objects.toString(mapLibreIds);
        Objects.toString(cellBasedIds);
        if (regionIds == null || (listEmptyList = regionIds.getCellBasedIds()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        RegionIds regionIds2 = new RegionIds(listEmptyList, ids);
        SharedPreferences.Editor editorEdit = this.visualTilesRegionStates.edit();
        editorEdit.putString(regionId, JsonExtentionsKt.toJsonString$default(regionIds2, false, 1, null));
        editorEdit.apply();
        List<Long> mapLibreIds2 = regionIds2.getMapLibreIds();
        List<Long> cellBasedIds2 = regionIds2.getCellBasedIds();
        Objects.toString(mapLibreIds2);
        Objects.toString(cellBasedIds2);
    }
}
