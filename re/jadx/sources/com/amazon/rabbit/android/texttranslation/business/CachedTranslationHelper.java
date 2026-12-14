package com.amazon.rabbit.android.texttranslation.business;

import com.amazon.rabbit.android.texttranslation.business.model.UITranslationStatus;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CachedTranslationHelper.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/CachedTranslationHelper;", "", "getTranslatedDeliveryHints", "", "", "Lcom/amazon/rabbit/android/texttranslation/business/model/UITranslationStatus;", "rawDeliveryHints", "", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CachedTranslationHelper {
    Map<String, UITranslationStatus> getTranslatedDeliveryHints(List<String> rawDeliveryHints);
}
