package com.amazon.rabbit.android.shared.util;

import android.text.SpannableString;
import android.text.style.StyleSpan;
import androidx.compose.runtime.internal.StabilityInferred;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.text.Regex;

/* JADX INFO: compiled from: SortAssistFormatter.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0017¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/shared/util/SortAssistFormatter;", "", "<init>", "()V", "formatSortAssistId", "", "sortAssistId", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SortAssistFormatter {
    public static final int $stable = 0;

    @Inject
    public SortAssistFormatter() {
    }

    public CharSequence formatSortAssistId(String sortAssistId) {
        if (sortAssistId != null) {
            String str = new Regex("\\d{4}").matches(sortAssistId) ? sortAssistId : null;
            if (str != null) {
                SpannableString spannableString = new SpannableString(sortAssistId);
                spannableString.setSpan(new StyleSpan(1), str.length() - 3, str.length(), 33);
                return spannableString;
            }
        }
        return sortAssistId;
    }
}
