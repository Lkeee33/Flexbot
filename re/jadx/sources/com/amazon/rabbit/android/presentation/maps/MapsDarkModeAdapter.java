package com.amazon.rabbit.android.presentation.maps;

import android.app.Activity;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.majixplatform.external.DarkModeSetting;
import com.amazon.majixplatform.external.MapsDarkModeManager;
import com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager;
import com.amazon.rabbit.android.log.RLog;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsDarkModeAdapter.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/maps/MapsDarkModeAdapter;", "Lcom/amazon/majixplatform/external/MapsDarkModeManager;", "darkModeManager", "Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;", "<init>", "(Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;)V", "getDarkModeSetting", "Lcom/amazon/majixplatform/external/DarkModeSetting;", "setDarkModeSetting", "", ConfigurationConstants.AttrKeys.mode, "activity", "Landroid/app/Activity;", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsDarkModeAdapter implements MapsDarkModeManager {
    private static final String TAG = "DarkModeAdapter";
    private final RabbitDarkModeManager darkModeManager;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MapsDarkModeAdapter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DarkModeSetting.values().length];
            try {
                iArr[DarkModeSetting.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DarkModeSetting.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DarkModeSetting.SYSTEM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public MapsDarkModeAdapter(RabbitDarkModeManager darkModeManager) {
        Intrinsics.checkNotNullParameter(darkModeManager, "darkModeManager");
        this.darkModeManager = darkModeManager;
    }

    @Override // com.amazon.majixplatform.external.MapsDarkModeManager
    public DarkModeSetting getDarkModeSetting() {
        DarkModeSetting darkModeSetting;
        int globalDarkModePreference = this.darkModeManager.getGlobalDarkModePreference();
        if (globalDarkModePreference == -100 || globalDarkModePreference == -1) {
            darkModeSetting = DarkModeSetting.SYSTEM;
        } else if (globalDarkModePreference == 1) {
            darkModeSetting = DarkModeSetting.OFF;
        } else if (globalDarkModePreference != 2) {
            RLog.e(TAG, "getDarkModeSetting: unexpected value " + globalDarkModePreference);
            darkModeSetting = DarkModeSetting.OFF;
        } else {
            darkModeSetting = DarkModeSetting.ON;
        }
        Objects.toString(darkModeSetting);
        return darkModeSetting;
    }

    @Override // com.amazon.majixplatform.external.MapsDarkModeManager
    public void setDarkModeSetting(DarkModeSetting mode, Activity activity) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i2 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i2 == 1) {
            this.darkModeManager.updateGlobalDarkMode(1);
        } else if (i2 == 2) {
            this.darkModeManager.updateGlobalDarkMode(2);
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.darkModeManager.updateGlobalDarkMode(-1);
        }
        if (activity != null) {
            this.darkModeManager.applyDarkMode(activity);
        }
    }
}
