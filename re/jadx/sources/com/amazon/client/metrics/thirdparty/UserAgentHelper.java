package com.amazon.client.metrics.thirdparty;

import a.C0742g$$ExternalSyntheticOutline0;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.client.metrics.thirdparty.clickstream.internal.ClickStreamData;
import com.amazon.client.metrics.thirdparty.utils.DeviceCategoryUtil;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes23.dex */
public class UserAgentHelper {
    private Context mContext;
    private String mDeviceCategory;
    private DeviceInfoManager mDeviceInfoManager;
    private String mUserAgent;

    public UserAgentHelper(Context context, DeviceInfoManager deviceInfoManager) {
        this.mContext = context;
        this.mDeviceInfoManager = deviceInfoManager;
    }

    private String emptyIfNull(String str) {
        return str == null ? "" : str;
    }

    private String generateUserAgent() {
        if (TextUtils.isEmpty(this.mDeviceCategory)) {
            this.mDeviceCategory = DeviceCategoryUtil.getDeviceCategory(this.mContext);
        }
        Locale locale = Locale.US;
        String strEmptyIfNull = emptyIfNull(this.mDeviceCategory);
        String str = Build.PRODUCT;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("AMZN(", strEmptyIfNull, "/", str, "/"), this.mDeviceInfoManager.getDeviceInfo().getDeviceInfo("deviceType"), ",Android/", Build.VERSION.RELEASE, ",//,DCM)");
    }

    private boolean hasUserAgent(MetricEntry metricEntry) {
        Iterator<DataPoint> it = metricEntry.getDatapoints().iterator();
        while (it.hasNext()) {
            if (ClickStreamData.USER_AGENT.getName().equals(it.next().getName())) {
                return true;
            }
        }
        return false;
    }

    public void addUserAgentIfNotSet(MetricEntry metricEntry) {
        if (hasUserAgent(metricEntry)) {
            return;
        }
        if (TextUtils.isEmpty(this.mUserAgent)) {
            this.mUserAgent = generateUserAgent();
        }
        metricEntry.getDatapoints().add(new DataPoint(ClickStreamData.USER_AGENT.getName(), this.mUserAgent, 1, DataPointType.DV));
    }
}
