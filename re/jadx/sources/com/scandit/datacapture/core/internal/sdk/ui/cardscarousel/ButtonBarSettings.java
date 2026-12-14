package com.scandit.datacapture.core.internal.sdk.ui.cardscarousel;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/ui/cardscarousel/ButtonBarSettings;", "", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class ButtonBarSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ButtonBarShowMode f7086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7087b;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ButtonBarShowMode.values().length];
            try {
                iArr[ButtonBarShowMode.Never.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ButtonBarShowMode.WhileExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ButtonBarShowMode.Always.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ButtonBarSettings() {
        this(null, 31);
    }

    public ButtonBarSettings(ButtonBarShowMode buttonBarShowMode, int i2) {
        buttonBarShowMode = (i2 & 1) != 0 ? ButtonBarShowMode.Never : buttonBarShowMode;
        boolean z2 = (i2 & 2) == 0;
        Intrinsics.checkNotNullParameter(buttonBarShowMode, "buttonBarShowMode");
        this.f7086a = buttonBarShowMode;
        this.f7087b = z2;
    }

    public final int buttonBarVisibility(boolean z2) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.f7086a.ordinal()];
        if (i2 == 1) {
            return 4;
        }
        if (i2 == 2) {
            return z2 ? 0 : 4;
        }
        if (i2 == 3) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean buttonBarVisibilityCanChange() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.f7086a.ordinal()];
        if (i2 == 1) {
            return false;
        }
        if (i2 == 2) {
            return true;
        }
        if (i2 == 3) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
