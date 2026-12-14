package com.amazon.rabbit.platform.demo.service;

import android.os.Binder;
import androidx.lifecycle.MutableLiveData;
import com.amazon.rabbit.platform.demo.models.LocalOperation;
import kotlin.Metadata;

/* JADX INFO: compiled from: StateMachineServiceBinder.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/platform/demo/service/StateMachineServiceBinder;", "Landroid/os/Binder;", "<init>", "()V", "operationLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/amazon/rabbit/platform/demo/models/LocalOperation;", "getOperationLiveData", "()Landroidx/lifecycle/MutableLiveData;", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StateMachineServiceBinder extends Binder {
    private final MutableLiveData<LocalOperation> operationLiveData = new MutableLiveData<>();

    public final MutableLiveData<LocalOperation> getOperationLiveData() {
        return this.operationLiveData;
    }
}
