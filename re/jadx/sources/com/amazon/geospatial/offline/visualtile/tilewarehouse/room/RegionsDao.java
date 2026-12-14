package com.amazon.geospatial.offline.visualtile.tilewarehouse.room;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Region.kt */
/* JADX INFO: loaded from: classes24.dex */
@Dao
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H'J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0097@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0004H'J\b\u0010\n\u001a\u00020\u000bH'J\u0016\u0010\f\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\r\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/RegionsDao;", "", "insertRegions", "", "", "regions", "Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/Region;", "insertAllRegionsInTransaction", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCount", "deleteAllEntries", "", "deleteEntries", "deleteEntriesNotIn", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RegionsDao {

    /* JADX INFO: compiled from: Region.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Transaction
        @Deprecated
        public static Object insertAllRegionsInTransaction(RegionsDao regionsDao, List<Region> list, Continuation<? super List<Long>> continuation) {
            return RegionsDao.super.insertAllRegionsInTransaction(list, continuation);
        }
    }

    @Transaction
    static /* synthetic */ Object insertAllRegionsInTransaction$suspendImpl(RegionsDao regionsDao, List<Region> list, Continuation<? super List<Long>> continuation) {
        return regionsDao.insertRegions(list);
    }

    @Query("DELETE FROM regions")
    void deleteAllEntries();

    @Query("DELETE FROM regions WHERE id IN (:regions)")
    void deleteEntries(List<Long> regions);

    @Query("DELETE FROM regions WHERE id NOT IN (:regions)")
    void deleteEntriesNotIn(List<Long> regions);

    @Query("SELECT COUNT(id) FROM regions")
    long getCount();

    @Transaction
    default Object insertAllRegionsInTransaction(List<Region> list, Continuation<? super List<Long>> continuation) {
        return insertAllRegionsInTransaction$suspendImpl(this, list, continuation);
    }

    @Insert(onConflict = 1)
    List<Long> insertRegions(List<Region> regions);
}
