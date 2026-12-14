package com.amazon.geospatial.offline.visualtile.tilewarehouse.room;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.amazonaws.services.s3.internal.Constants;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Resources.kt */
/* JADX INFO: loaded from: classes24.dex */
@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\b\u0010\u0005\u001a\u00020\u0004H'J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H'J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H'J\u0016\u0010\f\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H'J\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0007H'¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\rH'¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/ResourcesDao;", "", "getAllIds", "", "", "getCount", "filterExistingResourceUrls", "", "resourceUrls", "insertResources", "resources", "Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/Resources;", "updateResources", "", "findId", Constants.URL_ENCODING, "(Ljava/lang/String;)Ljava/lang/Long;", "cleanUpEntries", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ResourcesDao {
    @Query("\n        DELETE FROM resources\n        WHERE id NOT IN (SELECT resource_id FROM region_resources WHERE resource_id IS NOT NULL)\n    ")
    void cleanUpEntries();

    @Query("SELECT url FROM resources WHERE url IN (:resourceUrls)")
    List<String> filterExistingResourceUrls(List<String> resourceUrls);

    @Query("SELECT id FROM resources WHERE url = :url")
    Long findId(String url);

    @Query("SELECT id FROM resources")
    List<Long> getAllIds();

    @Query("SELECT COUNT(id) FROM resources")
    long getCount();

    @Insert(onConflict = 1)
    List<Long> insertResources(List<Resources> resources);

    @Update
    void updateResources(List<Resources> resources);
}
