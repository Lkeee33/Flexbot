package com.iloq.sdk.plus.api;

import android.content.Intent;
import android.nfc.Tag;
import com.iloq.sdk.plus.api.data.LockOpenResult;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes16.dex */
public interface IloqSdkPlusApi extends IloqSdkPlusApiCommon {
    Flow<LockOpenResult> openLock(Tag tag, Intent intent, int i2, String str);
}
