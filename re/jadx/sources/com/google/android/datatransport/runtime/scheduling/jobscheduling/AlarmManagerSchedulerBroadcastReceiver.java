package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.google.android.datatransport.runtime.AutoValue_TransportContext;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.datatransport.runtime.util.PriorityMapping;

/* JADX INFO: loaded from: classes5.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onReceive$0() {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter(ExtendedNewsfeedRow.PRIORITY)).intValue();
        int i2 = intent.getExtras().getInt("attemptNumber");
        TransportRuntime.initialize(context);
        AutoValue_TransportContext.Builder backendName = TransportContext.builder().setBackendName(queryParameter);
        backendName.setPriority(PriorityMapping.valueOf(iIntValue));
        if (queryParameter2 != null) {
            backendName.extras = Base64.decode(queryParameter2, 0);
        }
        Uploader uploader = TransportRuntime.getInstance().uploader;
        uploader.executor.execute(new Uploader$$ExternalSyntheticLambda0(uploader, backendName.build(), i2, new AlarmManagerSchedulerBroadcastReceiver$$ExternalSyntheticLambda0()));
    }
}
