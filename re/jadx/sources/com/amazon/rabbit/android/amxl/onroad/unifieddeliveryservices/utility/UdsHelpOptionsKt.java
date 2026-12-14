package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import android.content.Context;
import com.amazon.rabbit.android.amxl.onroad.R;
import com.amazon.rabbit.android.shared.view.Toolbar;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UdsHelpOptions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\t\u001a\u0004\u0018\u00010\u0006*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"toToolbarHelpOption", "Lcom/amazon/rabbit/android/shared/view/Toolbar$HelpOption;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsHelpOptions;", "context", "Landroid/content/Context;", "title", "", "getTitle", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsHelpOptions;)I", "caption", "getCaption", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsHelpOptions;)Ljava/lang/Integer;", "RabbitAMXLOnroad-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class UdsHelpOptionsKt {

    /* JADX INFO: compiled from: UdsHelpOptions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UdsHelpOptions.values().length];
            try {
                iArr[UdsHelpOptions.CANCEL_SERVICES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UdsHelpOptions.RETURN_ITEMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UdsHelpOptions.CALL_SUPPORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UdsHelpOptions.UNABLE_TO_DELIVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Integer getCaption(UdsHelpOptions udsHelpOptions) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[udsHelpOptions.ordinal()];
        if (i2 == 1) {
            return Integer.valueOf(R.string.help_options_cancel_services_text);
        }
        if (i2 == 2) {
            return Integer.valueOf(R.string.help_options_return_items_text);
        }
        if (i2 != 4) {
            return null;
        }
        return Integer.valueOf(R.string.help_options_undeliverable_text);
    }

    private static final int getTitle(UdsHelpOptions udsHelpOptions) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[udsHelpOptions.ordinal()];
        if (i2 == 1) {
            return R.string.help_options_cancel_services_header;
        }
        if (i2 == 2) {
            return R.string.help_options_return_items_header;
        }
        if (i2 == 3) {
            return R.string.help_options_call_dispatcher_header;
        }
        if (i2 == 4) {
            return R.string.help_options_undeliverable_header;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Toolbar.HelpOption toToolbarHelpOption(UdsHelpOptions udsHelpOptions, Context context) {
        Intrinsics.checkNotNullParameter(udsHelpOptions, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        String tag = udsHelpOptions.getTag();
        String string = context.getString(getTitle(udsHelpOptions));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Integer caption = getCaption(udsHelpOptions);
        return new Toolbar.HelpOption(tag, string, caption != null ? context.getString(caption.intValue()) : null);
    }
}
