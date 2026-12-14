package com.amazon.client.metrics.thirdparty.batch.transmitter;

import android.content.Context;
import android.content.Intent;
import com.amazon.client.metrics.thirdparty.MetricsServiceConstants;

/* JADX INFO: loaded from: classes23.dex */
public class UploadResultBroadcaster {
    private static final String DEFAULT_QUEUE_NAME = "Unspecified";
    private static boolean mIsDebugFlagEnabled = false;
    private Context mContext;

    public UploadResultBroadcaster(Context context) {
        this.mContext = context;
        mIsDebugFlagEnabled = (context.getApplicationInfo().flags & 2) != 0;
    }

    public void broadcastResult(int i2, int i3) {
        broadcastResult(i2, i3, DEFAULT_QUEUE_NAME);
    }

    public void broadcastResult(int i2, int i3, String str) {
        if (mIsDebugFlagEnabled) {
            this.mContext.sendBroadcast(new Intent(MetricsServiceConstants.ACTION_METRICS_UPLOAD_RESULT).putExtra(MetricsServiceConstants.NUM_BATCHES_SENT_KEY, i3).putExtra(MetricsServiceConstants.RESULT_CODE_KEY, i2).putExtra(MetricsServiceConstants.QUEUE_NAME_KEY, str));
        }
    }
}
