package com.amazon.geospatial.offline.visualtile.tilewarehouse.room;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Tiles.kt */
/* JADX INFO: loaded from: classes24.dex */
@Dao
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\b\u0010\u0005\u001a\u00020\u0004H'J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H'J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H'J\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H'J7\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H'¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u000eH'¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/TilesDao;", "", "getAllIds", "", "", "getCount", "filterExistingTiles", "Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/TileKey;", "tileList", "", "insertTiles", "tiles", "Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/Tiles;", "updateTiles", "", "findId", "urlTemplate", "pixelRatio", "", "z", "x", "y", "(Ljava/lang/String;IIII)Ljava/lang/Long;", "cleanUpEntries", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TilesDao {
    @Query("\n        DELETE FROM tiles\n        WHERE id NOT IN (SELECT tile_id FROM region_tiles WHERE tile_id IS NOT NULL)\n    ")
    void cleanUpEntries();

    @Query("SELECT id, url_template, pixel_ratio, z, x, y FROM tiles WHERE url_template||'#'||x||'#'||y||'#'||z IN (:tileList)")
    List<TileKey> filterExistingTiles(List<String> tileList);

    @Query("SELECT id FROM tiles WHERE url_template = :urlTemplate AND pixel_ratio = :pixelRatio AND z = :z AND x = :x AND y = :y")
    Long findId(String urlTemplate, int pixelRatio, int z2, int x2, int y2);

    @Query("SELECT id FROM tiles")
    List<Long> getAllIds();

    @Query("SELECT COUNT(id) FROM tiles")
    long getCount();

    @Insert(onConflict = 1)
    List<Long> insertTiles(List<Tiles> tiles);

    @Update
    void updateTiles(List<Tiles> tiles);
}
