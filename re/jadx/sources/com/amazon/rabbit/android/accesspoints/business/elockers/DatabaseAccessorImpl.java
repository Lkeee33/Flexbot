package com.amazon.rabbit.android.accesspoints.business.elockers;

import com.amazon.accesspointdxcore.interfaces.accessors.DatabaseAccessor;
import com.amazon.accesspointdxcore.interfaces.exceptions.SDKDatabaseException;
import com.amazon.accesspointdxcore.model.common.DBResponse;
import com.amazon.rabbit.android.data.elocker.ELockerSessionDao;
import com.amazon.rabbit.android.log.RLog;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DatabaseAccessorImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0016J(\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u0016J\"\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/DatabaseAccessorImpl;", "Lcom/amazon/accesspointdxcore/interfaces/accessors/DatabaseAccessor;", "eLockerSessionDao", "Lcom/amazon/rabbit/android/data/elocker/ELockerSessionDao;", "<init>", "(Lcom/amazon/rabbit/android/data/elocker/ELockerSessionDao;)V", "getELockerSessionDao", "()Lcom/amazon/rabbit/android/data/elocker/ELockerSessionDao;", "readBatch", "", "", "keys", "", "writeBatch", "Lcom/amazon/accesspointdxcore/model/common/DBResponse;", "records", "removeBatch", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DatabaseAccessorImpl implements DatabaseAccessor {
    private final ELockerSessionDao eLockerSessionDao;

    @Inject
    public DatabaseAccessorImpl(ELockerSessionDao eLockerSessionDao) {
        Intrinsics.checkNotNullParameter(eLockerSessionDao, "eLockerSessionDao");
        this.eLockerSessionDao = eLockerSessionDao;
    }

    public final ELockerSessionDao getELockerSessionDao() {
        return this.eLockerSessionDao;
    }

    @Override // com.amazon.accesspointdxcore.interfaces.accessors.DatabaseAccessor
    public Map<String, String> readBatch(List<String> keys) throws SDKDatabaseException {
        Intrinsics.checkNotNullParameter(keys, "keys");
        try {
            return this.eLockerSessionDao.readBatch(keys);
        } catch (Exception e2) {
            RLog.e("DatabaseAccessorImpl", "Unexpected error while reading batch: " + e2.getStackTrace(), (Throwable) null);
            throw new SDKDatabaseException(e2.getMessage());
        }
    }

    @Override // com.amazon.accesspointdxcore.interfaces.accessors.DatabaseAccessor
    public Map<String, DBResponse> removeBatch(List<String> keys) throws SDKDatabaseException {
        Intrinsics.checkNotNullParameter(keys, "keys");
        try {
            HashMap map = new HashMap();
            HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(keys);
            Map<String, String> batch = this.eLockerSessionDao.readBatch(keys);
            for (String str : keys) {
                if (!batch.containsKey(str)) {
                    map.put(str, new DBResponse(DBResponse.Status.FAILURE, DBResponse.DBErrorCode.RECORD_NOT_FOUND, "Record is not available"));
                    hashSet.remove(str);
                }
            }
            this.eLockerSessionDao.removeBatch(CollectionsKt___CollectionsKt.toList(hashSet));
            return map;
        } catch (Exception e2) {
            RLog.e("DatabaseAccessorImpl", "Unexpected error while removing batch: " + e2.getStackTrace(), (Throwable) null);
            throw new SDKDatabaseException(e2.getMessage());
        }
    }

    @Override // com.amazon.accesspointdxcore.interfaces.accessors.DatabaseAccessor
    public Map<String, DBResponse> writeBatch(Map<String, String> records) throws SDKDatabaseException {
        Intrinsics.checkNotNullParameter(records, "records");
        try {
            this.eLockerSessionDao.writeBatch(records);
            return MapsKt__MapsKt.emptyMap();
        } catch (Exception e2) {
            RLog.e("DatabaseAccessorImpl", "Unexpected error while writing batch: " + e2.getStackTrace(), (Throwable) null);
            throw new SDKDatabaseException(e2.getMessage());
        }
    }
}
