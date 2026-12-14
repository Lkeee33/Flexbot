package com.amazon.geospatial.offline.visualtile.tilewarehouse.room;

import androidx.room.Dao;
import androidx.room.Insert;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RegionResources.kt */
/* JADX INFO: loaded from: classes24.dex */
@Dao
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H'¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/RegionResourcesDao;", "", "insert", "", "", "regionResources", "Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/RegionResources;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RegionResourcesDao {
    @Insert(onConflict = 1)
    List<Long> insert(List<RegionResources> regionResources);
}
