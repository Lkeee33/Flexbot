package com.amazon.kirchhoff.database;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: DataRecordDao.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000 \u0019*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0019J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH&J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0006\u001a\u00020\u0007H&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rH&J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\nH&J\b\u0010\u0013\u001a\u00020\u000fH&J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\u0015\u001a\u00020\u0016H&J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0002\u0010\u0018¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/amazon/kirchhoff/database/DataRecordDao;", ExifInterface.GPS_DIRECTION_TRUE, "", "insertRecord", "", "record", "transporterId", "", "(Ljava/lang/Object;Ljava/lang/String;)J", "getAllRecords", "", "getRecordsForTransporter", "getUniqueTransporterIds", "", "deleteRecord", "", "(Ljava/lang/Object;)V", "deleteRecords", "records", "deleteAllRecords", "deleteRecordsForTransporter", "getRecordCount", "", "getTableSizeBytes", "()Ljava/lang/Long;", "Companion", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DataRecordDao<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int MAX_RECORDS = 3600;

    /* JADX INFO: compiled from: DataRecordDao.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/kirchhoff/database/DataRecordDao$Companion;", "", "<init>", "()V", "MAX_RECORDS", "", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int MAX_RECORDS = 3600;

        private Companion() {
        }
    }

    void deleteAllRecords();

    void deleteRecord(T record);

    void deleteRecords(List<? extends T> records);

    void deleteRecordsForTransporter(String transporterId);

    List<T> getAllRecords();

    int getRecordCount();

    List<T> getRecordsForTransporter(String transporterId);

    Long getTableSizeBytes();

    Set<String> getUniqueTransporterIds();

    long insertRecord(T record, String transporterId);
}
