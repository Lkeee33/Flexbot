package com.amazon.rabbit.android.accessinformation.api.guardrail.modal.main;

import android.content.Context;
import com.amazon.rabbit.android.accessinformation.api.guardrail.modal.data.AccessGuardrailRDSModalType;
import com.amazon.rabbit.android.accessinformation.api.guardrail.modal.listener.AccessGuardrailRDSModalListener;
import com.amazon.rds.modal.RDSModal;
import kotlin.Metadata;

/* JADX INFO: compiled from: AccessGuardrailRDSModalFactory.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/guardrail/modal/main/AccessGuardrailRDSModalFactory;", "", "create", "Lcom/amazon/rds/modal/RDSModal;", "context", "Landroid/content/Context;", "modalType", "Lcom/amazon/rabbit/android/accessinformation/api/guardrail/modal/data/AccessGuardrailRDSModalType;", "listener", "Lcom/amazon/rabbit/android/accessinformation/api/guardrail/modal/listener/AccessGuardrailRDSModalListener;", "stopId", "", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AccessGuardrailRDSModalFactory {
    RDSModal create(Context context, AccessGuardrailRDSModalType modalType, AccessGuardrailRDSModalListener listener, String stopId);
}
