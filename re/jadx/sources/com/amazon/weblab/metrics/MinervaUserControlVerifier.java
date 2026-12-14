package com.amazon.weblab.metrics;

import com.amazon.minerva.client.common.compliance.UserControlVerifier;
import kotlin.Metadata;

/* JADX INFO: compiled from: MinervaUserControlVerifier.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/amazon/weblab/metrics/MinervaUserControlVerifier;", "Lcom/amazon/minerva/client/common/compliance/UserControlVerifier;", "()V", "isUsageCollectionEnabled", "", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MinervaUserControlVerifier implements UserControlVerifier {
    @Override // com.amazon.minerva.client.common.compliance.UserControlVerifier
    public boolean isUsageCollectionEnabled() {
        return true;
    }
}
