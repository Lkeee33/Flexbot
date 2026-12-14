package com.amazon.geospatial.offline.visualtile.tilewarehouse;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.meridian.input.MeridianInput$$ExternalSyntheticLambda12;
import java.time.Duration;
import java.time.LocalDateTime;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: VisualTileWarehouseCleanupManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/VisualTileWarehouseCleanupManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "sharedPreferences$delegate", "Lkotlin/Lazy;", "isTimeForCleanup", "", "updateLastCleanupDate", "", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VisualTileWarehouseCleanupManager {
    private static final int DAYS_WINDOW = 7;
    private static final String KEY = "cleanup_timestamp";
    private static final String NAME = "com.amazon.geo.maps.visualTiles";
    private static final String TAG;
    private final Context context;

    /* JADX INFO: renamed from: sharedPreferences$delegate, reason: from kotlin metadata */
    private final Lazy sharedPreferences;

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(VisualTileWarehouseCleanupManager.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "VisualTileWarehouseCleanupManager";
        }
        TAG = simpleName;
    }

    public VisualTileWarehouseCleanupManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.sharedPreferences = LazyKt.lazy(new MeridianInput$$ExternalSyntheticLambda12(this, 3));
    }

    private final SharedPreferences getSharedPreferences() {
        return (SharedPreferences) this.sharedPreferences.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences sharedPreferences_delegate$lambda$0(VisualTileWarehouseCleanupManager visualTileWarehouseCleanupManager) {
        return visualTileWarehouseCleanupManager.context.getSharedPreferences(NAME, 0);
    }

    public final boolean isTimeForCleanup() {
        LocalDateTime localDateTime;
        String string = getSharedPreferences().getString(KEY, null);
        return string == null || (localDateTime = LocalDateTime.parse(string)) == null || Duration.between(LocalDateTime.now(), localDateTime).toDays() > 7;
    }

    public final void updateLastCleanupDate() {
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putString(KEY, LocalDateTime.now().toString());
        editorEdit.apply();
    }
}
