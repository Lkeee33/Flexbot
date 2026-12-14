package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util;

import android.content.Context;
import com.amazon.rabbit.android.amxl.onroad.R;
import com.amazon.rabbit.android.shared.view.Toolbar;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteHelpOptions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"toToolbarHelpOption", "Lcom/amazon/rabbit/android/shared/view/Toolbar$HelpOption;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/WasteHelpOptions;", "context", "Landroid/content/Context;", "title", "", "getTitle", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/WasteHelpOptions;)I", "caption", "", "getCaption", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/WasteHelpOptions;)Ljava/lang/Void;", "RabbitAMXLOnroad-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WasteHelpOptionsKt {

    /* JADX INFO: compiled from: WasteHelpOptions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WasteHelpOptions.values().length];
            try {
                iArr[WasteHelpOptions.SKIP_WORKFLOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Void getCaption(WasteHelpOptions wasteHelpOptions) {
        if (WhenMappings.$EnumSwitchMapping$0[wasteHelpOptions.ordinal()] == 1) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int getTitle(WasteHelpOptions wasteHelpOptions) {
        if (WhenMappings.$EnumSwitchMapping$0[wasteHelpOptions.ordinal()] == 1) {
            return R.string.help_options_ewaste_skip_workflow_header;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Toolbar.HelpOption toToolbarHelpOption(WasteHelpOptions wasteHelpOptions, Context context) {
        Intrinsics.checkNotNullParameter(wasteHelpOptions, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        String tag = wasteHelpOptions.getTag();
        String string = context.getString(getTitle(wasteHelpOptions));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Object caption = getCaption(wasteHelpOptions);
        return new Toolbar.HelpOption(tag, string, caption != null ? context.getString(((Number) caption).intValue()) : null);
    }
}
