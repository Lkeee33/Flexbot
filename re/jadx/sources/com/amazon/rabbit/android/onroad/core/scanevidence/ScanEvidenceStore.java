package com.amazon.rabbit.android.onroad.core.scanevidence;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScanEvidenceStore.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JC\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\rJ&\u0010\u000e\u001a\u00020\u00032\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H&J$\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanevidence/ScanEvidenceStore;", "", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "", "scannableId", "", "trId", "routeId", "scanTimestamp", "", "scanLatitude", "", "scanLongitude", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Double;Ljava/lang/Double;)V", "saveAll", "records", "", "Lcom/amazon/rabbit/android/onroad/core/scanevidence/ScanRecord;", "exists", "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "query", "clear", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScanEvidenceStore {
    void clear(String routeId);

    boolean exists(List<String> scannableIds);

    Map<String, ScanRecord> query(List<String> scannableIds);

    void save(String scannableId, String trId, String routeId, long scanTimestamp, Double scanLatitude, Double scanLongitude);

    void saveAll(Map<String, ScanRecord> records, String routeId);
}
