package com.amazon.meridian.tag;

import android.content.Context;
import com.amazon.meridian.R;
import com.amazon.meridian.theme.MeridianThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: MeridianTagShape.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"getColor", "", "context", "Landroid/content/Context;", "type", "Lcom/amazon/meridian/tag/MeridianTag$Type;", "RDSMeridianAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MeridianTagShapeKt {

    /* JADX INFO: compiled from: MeridianTagShape.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MeridianTag.Type.values().length];
            try {
                iArr[MeridianTag.Type.THEME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MeridianTag.Type.NEUTRAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MeridianTag.Type.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MeridianTag.Type.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MeridianTag.Type.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getColor(Context context, MeridianTag.Type type) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i2 == 1) {
            return MeridianThemeKt.themeColor(context, R.attr.meridianTagBorderStatusTheme);
        }
        if (i2 == 2) {
            return MeridianThemeKt.themeColor(context, R.attr.meridianTagBorderStatusNeutral);
        }
        if (i2 == 3) {
            return MeridianThemeKt.themeColor(context, R.attr.meridianTagBorderStatusSuccess);
        }
        if (i2 == 4) {
            return MeridianThemeKt.themeColor(context, R.attr.meridianTagBorderStatusWarning);
        }
        if (i2 == 5) {
            return MeridianThemeKt.themeColor(context, R.attr.meridianTagBorderStatusError);
        }
        throw new NoWhenBranchMatchedException();
    }
}
