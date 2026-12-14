package com.withpersona.sdk2.inquiry.shared.ui.progessbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.R$attr;
import com.withpersona.sdk2.inquiry.shared.ExtensionsKt;
import com.withpersona.sdk2.inquiry.shared.ResToolsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Pi2ProgressStepsView.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0002\f\rB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/ui/progessbar/Pi2ProgressStepsView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "ProgressStepStatus", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Pi2ProgressStepsView extends LinearLayout {
    private static final String EMOJI_ERROR = "⭕️";
    private static final String EMOJI_NOT_PROCESSED = "⚪️";
    private static final String EMOJI_PASSED = "🟢";
    public final float dotSpacingPx;
    public final int dotTextColor;
    public final float dotTextSizePx;
    public final ArrayList dots;

    /* JADX INFO: compiled from: Pi2ProgressStepsView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/ui/progessbar/Pi2ProgressStepsView$ProgressStepStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_PROCESSED", "PASSED", "ERROR", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ProgressStepStatus {
        NOT_PROCESSED,
        PASSED,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ProgressStepStatus> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Pi2ProgressStepsView.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProgressStepStatus.values().length];
            try {
                iArr[ProgressStepStatus.PASSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProgressStepStatus.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProgressStepStatus.NOT_PROCESSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pi2ProgressStepsView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pi2ProgressStepsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Pi2ProgressStepsView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dots = new ArrayList();
        this.dotTextSizePx = (float) ExtensionsKt.getDpToPx(20.0d);
        this.dotSpacingPx = (float) ExtensionsKt.getDpToPx(4.0d);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.dotTextColor = ColorUtils.setAlphaComponent(ResToolsKt.getColorFromAttr$default(context2, R$attr.colorOnSurface, null, false, 6, null), 255);
        setOrientation(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void applyProgressStepStatus(TextView textView, ProgressStepStatus progressStepStatus) {
        Pair pair;
        int i2 = WhenMappings.$EnumSwitchMapping$0[progressStepStatus.ordinal()];
        if (i2 == 1) {
            pair = TuplesKt.to(EMOJI_PASSED, "passed");
        } else if (i2 == 2) {
            pair = TuplesKt.to(EMOJI_ERROR, "error");
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            pair = TuplesKt.to(EMOJI_NOT_PROCESSED, "not processed");
        }
        String str = (String) pair.first;
        String str2 = (String) pair.second;
        textView.setText(str);
        textView.setTextSize(0, this.dotTextSizePx);
        textView.setContentDescription("Step " + (this.dots.indexOf(textView) + 1) + " " + str2);
    }

    public final void checkIndex(int i2) {
        ArrayList arrayList = this.dots;
        if (i2 < 0 || i2 >= arrayList.size()) {
            throw new IllegalArgumentException(ExternalValue$$ExternalSyntheticOutline0.m("index ", i2, " out of [0..", arrayList.size() - 1, "]").toString());
        }
    }
}
