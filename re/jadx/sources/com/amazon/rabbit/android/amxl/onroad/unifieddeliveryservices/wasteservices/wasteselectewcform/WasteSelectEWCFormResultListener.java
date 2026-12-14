package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wasteselectewcform;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.WasteSelectEWCFormConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: WasteSelectEWCFormInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormResultListener;", "", "onBricResume", "", "onBricPause", "onWasteSelectEWCFormComplete", "response", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/WasteSelectEWCFormConfig;", "onDemandOverride", "", "onHelpOptionClicked", "tag", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WasteSelectEWCFormResultListener {
    void onBricPause();

    void onBricResume();

    void onHelpOptionClicked(String tag);

    void onWasteSelectEWCFormComplete(WasteSelectEWCFormConfig response, boolean onDemandOverride);
}
