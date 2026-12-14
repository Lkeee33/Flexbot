package com.amazon.rabbit.android.adaptiveguardrails;

import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.adaptiveguardrails.models.BusinessType;
import com.amazon.rabbit.android.adaptiveguardrails.models.Country;
import com.amazon.rabbit.android.adaptiveguardrails.models.TransporterType;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScanEvidenceConfigProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceConfigProviding;", "", "isEnabled", "", "country", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/Country;", "businessType", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/BusinessType;", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "Lcom/amazon/rabbit/android/adaptiveguardrails/models/TransporterType;", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScanEvidenceConfigProviding {
    boolean isEnabled(Country country, BusinessType businessType, TransporterType transporterType);
}
