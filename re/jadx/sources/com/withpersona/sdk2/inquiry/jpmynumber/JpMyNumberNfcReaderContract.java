package com.withpersona.sdk2.inquiry.jpmynumber;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.os.BundleCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JpMyNumberNfcReaderContract.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcReaderContract;", "Landroidx/activity/result/contract/ActivityResultContract;", "Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcReaderConfig;", "Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcReaderOutput;", "<init>", "()V", "jp-my-number_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JpMyNumberNfcReaderContract extends ActivityResultContract<JpMyNumberNfcReaderConfig, JpMyNumberNfcReaderOutput> {
    @Override // androidx.activity.result.contract.ActivityResultContract
    public final Intent createIntent(Context context, JpMyNumberNfcReaderConfig jpMyNumberNfcReaderConfig) {
        JpMyNumberNfcReaderConfig input = jpMyNumberNfcReaderConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        JpMyNumberNfcUtils.INSTANCE.getClass();
        Intent intent = new Intent(context, (Class<?>) JpMyNumberNfcUtils.getJpMyNumberNfcActivityClass$jp_my_number_release());
        intent.putExtra("EXTRA_JP_MY_NUMBER_NFC_READER_CONFIG", input);
        return intent;
    }

    @Override // androidx.activity.result.contract.ActivityResultContract
    public final JpMyNumberNfcReaderOutput parseResult(int i2, Intent intent) {
        Bundle extras;
        JpMyNumberNfcReaderOutput jpMyNumberNfcReaderOutput;
        return (intent == null || (extras = intent.getExtras()) == null || (jpMyNumberNfcReaderOutput = (JpMyNumberNfcReaderOutput) BundleCompat.getParcelable(extras, "EXTRA_JP_MY_NUMBER_NFC_RESULT", JpMyNumberNfcReaderOutput.class)) == null) ? JpMyNumberNfcReaderOutput.Cancel.INSTANCE : jpMyNumberNfcReaderOutput;
    }
}
