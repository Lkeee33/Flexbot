package com.amazon.rabbit.android.business.stopdetail;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.lasthundredyards.models.legacy.StopDetailType;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: AccessPointDetailHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/business/stopdetail/AccessPointDetailHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getAccessPointDetail", "", "stopDetailType", "Lcom/amazon/rabbit/android/lasthundredyards/models/legacy/StopDetailType;", "deviceMapAttributes", "", "getAccessPointDetailTitle", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AccessPointDetailHelper {
    public static final int $stable = 8;
    private final Context context;

    /* JADX INFO: compiled from: AccessPointDetailHelper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StopDetailType.values().length];
            try {
                iArr[StopDetailType.IN_HOME_DELIVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public AccessPointDetailHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final String getAccessPointDetail(StopDetailType stopDetailType, Map<String, String> deviceMapAttributes) {
        String str;
        Intrinsics.checkNotNullParameter(stopDetailType, "stopDetailType");
        Intrinsics.checkNotNullParameter(deviceMapAttributes, "deviceMapAttributes");
        if ((stopDetailType != StopDetailType.IN_HOME_DELIVERY && stopDetailType != StopDetailType.GARAGE_DELIVERY) || (str = deviceMapAttributes.get("ACCESS_POINT_NAME")) == null || StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public final String getAccessPointDetailTitle(StopDetailType stopDetailType) {
        Intrinsics.checkNotNullParameter(stopDetailType, "stopDetailType");
        if (WhenMappings.$EnumSwitchMapping$0[stopDetailType.ordinal()] == 1) {
            return this.context.getString(R.string.stop_detail_access_point_title);
        }
        return null;
    }
}
