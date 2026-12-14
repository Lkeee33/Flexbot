package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormData;
import com.amazon.rabbit.android.data.unifieddeliveryservices.wasteservices.form.EWasteFormDao;
import com.amazon.rabbit.android.util.JodaDateTimeAdapterFactory;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteFormDataManager.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/WasteFormDataManager;", "", "eWasteFormDao", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/wasteservices/form/EWasteFormDao;", "<init>", "(Lcom/amazon/rabbit/android/data/unifieddeliveryservices/wasteservices/form/EWasteFormDao;)V", "getEWasteFormDao", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/wasteservices/form/EWasteFormDao;", "gson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "loadForm", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormData;", "key", "", "saveForm", "", "data", "removeForm", "getFormKeys", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WasteFormDataManager {
    private final EWasteFormDao eWasteFormDao;
    private final Gson gson;

    @Inject
    public WasteFormDataManager(EWasteFormDao eWasteFormDao) {
        Intrinsics.checkNotNullParameter(eWasteFormDao, "eWasteFormDao");
        this.eWasteFormDao = eWasteFormDao;
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.factories.add(new JodaDateTimeAdapterFactory());
        this.gson = gsonBuilder.create();
    }

    public final EWasteFormDao getEWasteFormDao() {
        return this.eWasteFormDao;
    }

    public final List<String> getFormKeys() {
        return this.eWasteFormDao.getPrimaryKeys();
    }

    public final WasteFormData loadForm(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = this.eWasteFormDao.readBatch(CollectionsKt__CollectionsJVMKt.listOf(key)).get(key);
        if (str != null) {
            return (WasteFormData) this.gson.fromJson(WasteFormData.class, str);
        }
        return null;
    }

    public final void removeForm(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eWasteFormDao.removeBatch(CollectionsKt__CollectionsJVMKt.listOf(key));
    }

    public final void saveForm(String key, WasteFormData data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        this.eWasteFormDao.writeBatch(MapsKt__MapsJVMKt.mapOf(new Pair(key, this.gson.toJson(data))));
    }
}
