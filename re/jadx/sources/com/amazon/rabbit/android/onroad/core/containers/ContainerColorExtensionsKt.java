package com.amazon.rabbit.android.onroad.core.containers;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.rds.bagid.RDSBagId;
import com.facebook.common.util.UriUtil;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContainerColorExtensions.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0004\"\u0018\u0010\u0007\u001a\u00020\b*\u00020\u00028CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u0015\u0010\u000b\u001a\u00020\b*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\f\u0010\n\"\u0015\u0010\r\u001a\u00020\u000e*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0011\u001a\u00020\b*\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"toDrawable", "Landroid/graphics/drawable/Drawable;", "Lcom/amazon/rabbit/lasthundredyards/models/ContainerColor;", UriUtil.LOCAL_RESOURCE_SCHEME, "Landroid/content/res/Resources;", "toChipBackgroundDrawable", "resources", "drawableRes", "", "getDrawableRes", "(Lcom/amazon/rabbit/lasthundredyards/models/ContainerColor;)I", "tintColorRes", "getTintColorRes", "rdsBagIdColor", "Lcom/amazon/rds/bagid/RDSBagId$BagIdColor;", "getRdsBagIdColor", "(Lcom/amazon/rabbit/lasthundredyards/models/ContainerColor;)Lcom/amazon/rds/bagid/RDSBagId$BagIdColor;", "containerTintColorRes", "getContainerTintColorRes", "(Lcom/amazon/rds/bagid/RDSBagId$BagIdColor;)I", "RabbitAndroidOnRoadCore_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ContainerColorExtensionsKt {

    /* JADX INFO: compiled from: ContainerColorExtensions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[com.amazon.rabbit.lasthundredyards.models.ContainerColor.values().length];
            try {
                iArr[com.amazon.rabbit.lasthundredyards.models.ContainerColor.BLACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.amazon.rabbit.lasthundredyards.models.ContainerColor.BROWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.amazon.rabbit.lasthundredyards.models.ContainerColor.GRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.amazon.rabbit.lasthundredyards.models.ContainerColor.GREEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[com.amazon.rabbit.lasthundredyards.models.ContainerColor.NAVY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[com.amazon.rabbit.lasthundredyards.models.ContainerColor.ORANGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[com.amazon.rabbit.lasthundredyards.models.ContainerColor.PINK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[com.amazon.rabbit.lasthundredyards.models.ContainerColor.PURPLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[com.amazon.rabbit.lasthundredyards.models.ContainerColor.RED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[com.amazon.rabbit.lasthundredyards.models.ContainerColor.WHITE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[com.amazon.rabbit.lasthundredyards.models.ContainerColor.YELLOW.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[com.amazon.rabbit.lasthundredyards.models.ContainerColor.BLUE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RDSBagId.BagIdColor.values().length];
            try {
                iArr2[RDSBagId.BagIdColor.RED.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[RDSBagId.BagIdColor.NAVY.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[RDSBagId.BagIdColor.GRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[RDSBagId.BagIdColor.PINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[RDSBagId.BagIdColor.BLACK.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[RDSBagId.BagIdColor.BROWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[RDSBagId.BagIdColor.GREEN.ordinal()] = 7;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[RDSBagId.BagIdColor.WHITE.ordinal()] = 8;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[RDSBagId.BagIdColor.ORANGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[RDSBagId.BagIdColor.PURPLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[RDSBagId.BagIdColor.YELLOW.ordinal()] = 11;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @ColorRes
    public static final int getContainerTintColorRes(RDSBagId.BagIdColor bagIdColor) {
        Intrinsics.checkNotNullParameter(bagIdColor, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$1[bagIdColor.ordinal()]) {
            case 1:
                return R.color.container_red;
            case 2:
                return R.color.container_navy;
            case 3:
                return R.color.container_gray;
            case 4:
                return R.color.container_pink;
            case 5:
                return R.color.container_black;
            case 6:
                return R.color.container_brown;
            case 7:
                return R.color.container_green;
            case 8:
                return 0;
            case 9:
                return R.color.container_orange;
            case 10:
                return R.color.container_purple;
            case 11:
                return R.color.container_yellow;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @DrawableRes
    private static final int getDrawableRes(com.amazon.rabbit.lasthundredyards.models.ContainerColor containerColor) {
        switch (WhenMappings.$EnumSwitchMapping$0[containerColor.ordinal()]) {
            case 1:
                return R.drawable.container_color_indicator_basic;
            case 2:
                return R.drawable.container_color_indicator_basic;
            case 3:
                return R.drawable.container_color_indicator_basic;
            case 4:
                return R.drawable.container_color_indicator_basic;
            case 5:
                return R.drawable.container_color_indicator_basic;
            case 6:
                return R.drawable.container_color_indicator_basic;
            case 7:
                return R.drawable.container_color_indicator_basic;
            case 8:
                return R.drawable.container_color_indicator_basic;
            case 9:
                return R.drawable.container_color_indicator_basic;
            case 10:
                return R.drawable.container_color_indicator_white;
            case 11:
                return R.drawable.container_color_indicator_basic;
            case 12:
                return R.drawable.container_color_indicator_basic;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final RDSBagId.BagIdColor getRdsBagIdColor(com.amazon.rabbit.lasthundredyards.models.ContainerColor containerColor) {
        Intrinsics.checkNotNullParameter(containerColor, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[containerColor.ordinal()]) {
            case 1:
                return RDSBagId.BagIdColor.BLACK;
            case 2:
                return RDSBagId.BagIdColor.BROWN;
            case 3:
                return RDSBagId.BagIdColor.GRAY;
            case 4:
                return RDSBagId.BagIdColor.GREEN;
            case 5:
                return RDSBagId.BagIdColor.NAVY;
            case 6:
                return RDSBagId.BagIdColor.ORANGE;
            case 7:
                return RDSBagId.BagIdColor.PINK;
            case 8:
                return RDSBagId.BagIdColor.PURPLE;
            case 9:
                return RDSBagId.BagIdColor.RED;
            case 10:
                return RDSBagId.BagIdColor.WHITE;
            case 11:
                return RDSBagId.BagIdColor.YELLOW;
            case 12:
                return RDSBagId.BagIdColor.NAVY;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @ColorRes
    public static final int getTintColorRes(com.amazon.rabbit.lasthundredyards.models.ContainerColor containerColor) {
        Intrinsics.checkNotNullParameter(containerColor, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[containerColor.ordinal()]) {
            case 1:
                return R.color.container_black;
            case 2:
                return R.color.container_brown;
            case 3:
                return R.color.container_gray;
            case 4:
                return R.color.container_green;
            case 5:
                return R.color.container_navy;
            case 6:
                return R.color.container_orange;
            case 7:
                return R.color.container_pink;
            case 8:
                return R.color.container_purple;
            case 9:
                return R.color.container_red;
            case 10:
                return 0;
            case 11:
                return R.color.container_yellow;
            case 12:
                return R.color.container_blue;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final Drawable toChipBackgroundDrawable(com.amazon.rabbit.lasthundredyards.models.ContainerColor containerColor, Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (containerColor == null) {
            Drawable drawable = resources.getDrawable(R.drawable.container_chip_without_indicator_bg);
            Intrinsics.checkNotNull(drawable);
            return drawable;
        }
        Drawable drawableMutate = resources.getDrawable(R.drawable.container_chip_with_indicator_bg).mutate();
        Integer numValueOf = Integer.valueOf(getTintColorRes(containerColor));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            drawableMutate.setTint(resources.getColor(numValueOf.intValue()));
        }
        Intrinsics.checkNotNull(drawableMutate);
        return drawableMutate;
    }

    public static final Drawable toDrawable(com.amazon.rabbit.lasthundredyards.models.ContainerColor containerColor, Resources res) {
        Intrinsics.checkNotNullParameter(containerColor, "<this>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (getDrawableRes(containerColor) == 0) {
            return null;
        }
        Drawable drawable = res.getDrawable(getDrawableRes(containerColor));
        if (getTintColorRes(containerColor) != 0) {
            drawable.mutate().setColorFilter(res.getColor(getTintColorRes(containerColor)), PorterDuff.Mode.SRC_IN);
        }
        return drawable;
    }
}
