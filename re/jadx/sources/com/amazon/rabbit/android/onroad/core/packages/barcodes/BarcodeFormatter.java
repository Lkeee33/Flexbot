package com.amazon.rabbit.android.onroad.core.packages.barcodes;

import android.text.SpannableString;
import android.text.style.StyleSpan;
import com.amazon.rabbit.android.onroad.core.config.OnRoadConfigurationProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: compiled from: BarcodeFormatter.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/packages/barcodes/BarcodeFormatter;", "", "onRoadConfigurationProvider", "Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfigurationProvider;", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfigurationProvider;)V", "getVisiblePackageBarcode", "", "fullBarcode", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BarcodeFormatter {
    private final OnRoadConfigurationProvider onRoadConfigurationProvider;

    @Inject
    public BarcodeFormatter(OnRoadConfigurationProvider onRoadConfigurationProvider) {
        Intrinsics.checkNotNullParameter(onRoadConfigurationProvider, "onRoadConfigurationProvider");
        this.onRoadConfigurationProvider = onRoadConfigurationProvider;
    }

    public CharSequence getVisiblePackageBarcode(String fullBarcode) {
        Intrinsics.checkNotNullParameter(fullBarcode, "fullBarcode");
        if (this.onRoadConfigurationProvider.getOnRoadConfiguration().isEnableBarcodeTruncation()) {
            return StringsKt___StringsKt.takeLast(fullBarcode, 4);
        }
        if (fullBarcode.length() < 7) {
            return fullBarcode;
        }
        int length = fullBarcode.length() - 7;
        int length2 = fullBarcode.length() - 3;
        SpannableString spannableString = new SpannableString(fullBarcode);
        spannableString.setSpan(new StyleSpan(1), length, length2, 33);
        return spannableString;
    }
}
