package com.amazon.rabbit.android.business.gating;

import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: OlsenUtdGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&R\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/OlsenUtdGate;", "", "isOlsenUtdCnaEnabled", "", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "businessType", "", "reactiveTimerSeconds", "", "getReactiveTimerSeconds", "()I", "isMarkUndeliverableDisabled", "()Z", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OlsenUtdGate {
    int getReactiveTimerSeconds();

    boolean isMarkUndeliverableDisabled();

    boolean isOlsenUtdCnaEnabled(String businessType);

    boolean isOlsenUtdCnaEnabled(List<TransportRequest> transportRequests);
}
