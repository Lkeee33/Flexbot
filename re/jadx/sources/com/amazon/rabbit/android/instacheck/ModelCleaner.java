package com.amazon.rabbit.android.instacheck;

import androidx.compose.foundation.BasicTooltipKt$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.instacheck.datamodels.ModelEntry;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.machinelearning.ModelDataHandler;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelCleaner.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/ModelCleaner;", "", "modelDataHandlerCache", "Lcom/amazon/rabbit/android/instacheck/ModelDataHandlerCache;", "<init>", "(Lcom/amazon/rabbit/android/instacheck/ModelDataHandlerCache;)V", "cleanAllModels", "", "cleanModel", "modelCacheKey", "", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ModelCleaner {
    private final ModelDataHandlerCache modelDataHandlerCache;

    public ModelCleaner(ModelDataHandlerCache modelDataHandlerCache) {
        Intrinsics.checkNotNullParameter(modelDataHandlerCache, "modelDataHandlerCache");
        this.modelDataHandlerCache = modelDataHandlerCache;
    }

    public final void cleanAllModels() {
        Iterator<T> it = this.modelDataHandlerCache.getAllKeys().iterator();
        while (it.hasNext()) {
            cleanModel((String) it.next());
        }
    }

    public void cleanModel(String modelCacheKey) {
        Intrinsics.checkNotNullParameter(modelCacheKey, "modelCacheKey");
        ModelEntry modelEntry = this.modelDataHandlerCache.get(modelCacheKey);
        ModelDataHandler modelDataHandler = modelEntry != null ? modelEntry.getModelDataHandler() : null;
        if (modelDataHandler == null) {
            BasicTooltipKt$$ExternalSyntheticOutline1.m("ModelDataHandler with key: ", modelCacheKey, ", not found", null, "ModelCleaner");
            return;
        }
        modelDataHandler.close();
        this.modelDataHandlerCache.remove(modelCacheKey);
        RLog.i("ModelCleaner", "ModelDataHandler with key removed: " + modelCacheKey, (Throwable) null);
    }
}
