package com.amazon.majixplatform.external;

import android.app.Activity;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapsDarkModeManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/external/MapsDarkModeManager;", "", "getDarkModeSetting", "Lcom/amazon/majixplatform/external/DarkModeSetting;", "setDarkModeSetting", "", ConfigurationConstants.AttrKeys.mode, "activity", "Landroid/app/Activity;", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapsDarkModeManager {
    DarkModeSetting getDarkModeSetting();

    void setDarkModeSetting(DarkModeSetting mode, Activity activity);
}
