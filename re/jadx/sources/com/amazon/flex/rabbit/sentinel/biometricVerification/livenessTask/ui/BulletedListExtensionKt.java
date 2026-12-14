package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.ui;

import android.text.SpannableStringBuilder;
import android.text.style.BulletSpan;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.facebook.react.uimanager.ViewProps;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BulletedListExtension.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"toBulletedSpannableBuilder", "Landroid/text/SpannableStringBuilder;", "", "", ViewProps.GAP, "", "RabbitSentinelAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BulletedListExtensionKt {
    public static final SpannableStringBuilder toBulletedSpannableBuilder(List<String> list, int i2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            spannableStringBuilder.append(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m((String) obj, i3 < list.size() + (-1) ? "\n" : ""), new BulletSpan(i2), 33);
            i3 = i4;
        }
        return spannableStringBuilder;
    }

    public static /* synthetic */ SpannableStringBuilder toBulletedSpannableBuilder$default(List list, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 4;
        }
        return toBulletedSpannableBuilder(list, i2);
    }
}
