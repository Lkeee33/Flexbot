package com.amazon.rabbit.android.data.unifieddeliveryservices.wasteservices.form;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: EWasteFormDao.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H&J\u001c\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\n\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/wasteservices/form/EWasteFormDao;", "", "readBatch", "", "", "primaryKeys", "", "writeBatch", "", "primaryKeyToData", "removeBatch", "getPrimaryKeys", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EWasteFormDao {
    List<String> getPrimaryKeys();

    Map<String, String> readBatch(List<String> primaryKeys);

    void removeBatch(List<String> primaryKeys);

    void writeBatch(Map<String, String> primaryKeyToData);
}
