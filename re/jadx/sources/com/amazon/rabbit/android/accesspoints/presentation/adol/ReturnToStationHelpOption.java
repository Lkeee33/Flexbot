package com.amazon.rabbit.android.accesspoints.presentation.adol;

import androidx.annotation.StringRes;
import com.amazon.rabbit.android.accesspoints.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReturnToStationHelpOption.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/adol/ReturnToStationHelpOption;", "", "<init>", "()V", "titleRes", "", "getTitleRes", "()I", "subtitleRes", "getSubtitleRes", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReturnToStationHelpOption {
    public static final ReturnToStationHelpOption INSTANCE = new ReturnToStationHelpOption();

    @StringRes
    private static final int titleRes = R.string.adolHelpOptionReturnToStation;

    @StringRes
    private static final int subtitleRes = R.string.adolHelpOptionReturnToPickupLocation;

    private ReturnToStationHelpOption() {
    }

    public final int getSubtitleRes() {
        return subtitleRes;
    }

    public final int getTitleRes() {
        return titleRes;
    }
}
