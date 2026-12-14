package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.stops.model.Address;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.onroad.core.securedelivery.DeliveryMethod;
import com.amazon.rabbit.platform.MessageBusConstant;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: DestinationDetailsHelper.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eJ,\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J&\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/DestinationDetailsHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getDestinationDetails", "Lcom/amazon/rabbit/android/presentation/view/DestinationDetailsInfo;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/rabbit/android/data/stops/model/Address;", MessageBusConstant.ATTRIBUTES, "", "", "deliveryMethod", "Lcom/amazon/rabbit/android/onroad/core/securedelivery/DeliveryMethod;", "getAccessPointDetails", "getDeliveryType", "deliverMethod", "getAccessPointField", "Landroid/text/SpannableString;", "formatAccessPointString", "resString", "", "accessPointName", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DestinationDetailsHelper {
    public static final int $stable = 8;
    private final Context context;

    /* JADX INFO: compiled from: DestinationDetailsHelper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeliveryMethod.values().length];
            try {
                iArr[DeliveryMethod.IN_HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeliveryMethod.IN_BOX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeliveryMethod.GARAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DestinationDetailsHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final SpannableString formatAccessPointString(int resString, String accessPointName) {
        if (accessPointName == null || StringsKt__StringsKt.isBlank(accessPointName)) {
            RLog.i("DestinationDetailsHelper", "Access point is null or blank", (Throwable) null);
            return null;
        }
        String string = this.context.getString(resString, accessPointName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new StyleSpan(1), StringsKt__StringsKt.indexOf$default((CharSequence) string, accessPointName, 0, false, 6, (Object) null), string.length(), 0);
        return spannableString;
    }

    private final DestinationDetailsInfo getAccessPointDetails(Address address, Map<String, String> attributes, DeliveryMethod deliveryMethod) {
        if (deliveryMethod == DeliveryMethod.IN_BOX) {
            RLog.w("DestinationDetailsHelper", "DeliveryMethod.IN_BOX is not supported yet. ", (Throwable) null);
        }
        return new DestinationDetailsInfo(address.getName(), null, getAccessPointField(attributes, deliveryMethod), address.getAddress1(), getDeliveryType(deliveryMethod), 2, null);
    }

    private final SpannableString getAccessPointField(Map<String, String> attributes, DeliveryMethod deliveryMethod) {
        String str = attributes.get("ACCESS_POINT_NAME");
        if (WhenMappings.$EnumSwitchMapping$0[deliveryMethod.ordinal()] == 1) {
            return formatAccessPointString(R.string.secure_delivery_in_home_access_point_name, str);
        }
        return null;
    }

    private final String getDeliveryType(DeliveryMethod deliverMethod) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[deliverMethod.ordinal()];
        if (i2 == 1) {
            return this.context.getString(R.string.stop_detail_in_home_delivery);
        }
        if (i2 == 2) {
            return this.context.getString(R.string.stop_detail_in_box_delivery);
        }
        if (i2 != 3) {
            return null;
        }
        return this.context.getString(R.string.stop_detail_in_garage_delivery);
    }

    public final DestinationDetailsInfo getDestinationDetails(Address address, Map<String, String> attributes, DeliveryMethod deliveryMethod) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
        int i2 = WhenMappings.$EnumSwitchMapping$0[deliveryMethod.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            return getAccessPointDetails(address, attributes, deliveryMethod);
        }
        return null;
    }
}
