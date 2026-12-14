package com.amazon.rabbit.platform.authentication.ui.statemachine;

import android.content.Context;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.platform.data.DataSyncSource;
import com.amazon.rabbit.platform.data.StateMachineDataSource;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitAuthenticationUIStateMachineSynchronizer.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\rH\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/statemachine/RabbitAuthenticationUIStateMachineSynchronizer;", "Lcom/amazon/rabbit/platform/data/DataSyncSource;", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext$RabbitAuthenticationUI_Android_release", "()Landroid/content/Context;", "setContext$RabbitAuthenticationUI_Android_release", "(Landroid/content/Context;)V", "stateMachines", "", "", "getSyncData", "", "loadStateMachineStream", "Ljava/io/ByteArrayInputStream;", "stateMachine", "loadAspectsStream", "Companion", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitAuthenticationUIStateMachineSynchronizer implements DataSyncSource<StateMachineDataSource> {
    public static final String AUTHENTICATION_STATE_MACHINE_EXECUTION_REQUEST_KEY = "AuthStateMachine_sm_key";
    public static final String AUTHENTICATION_STATE_MACHINE_NAME = "AuthStateMachine";
    public static final String STATE_MACHINE_SYNCHRONIZER_RESOURCE = "rabbit:authentication.ui:RabbitAuthenticationUIStateMachineSynchronizer";

    @Inject
    public Context context;
    private final List<String> stateMachines;

    public RabbitAuthenticationUIStateMachineSynchronizer() {
        DaggerAndroid.inject(this);
        this.stateMachines = CollectionsKt__CollectionsJVMKt.listOf(AUTHENTICATION_STATE_MACHINE_NAME);
    }

    private final ByteArrayInputStream loadAspectsStream(Context context, String stateMachine) {
        try {
            RLog.i("RabbitAuthenticationUIStateMachineSynchronizer", "Loading authentication ui " + stateMachine + " aspects", (Throwable) null);
            InputStream inputStreamOpen = context.getAssets().open("statemachines/" + stateMachine + "/aspects.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            return new ByteArrayInputStream(ByteStreamsKt.readBytes(inputStreamOpen));
        } catch (Throwable th) {
            RLog.e("RabbitAuthenticationUIStateMachineSynchronizer", "Failed to load authentication ui state machine", th);
            return new ByteArrayInputStream(new byte[0]);
        }
    }

    private final ByteArrayInputStream loadStateMachineStream(Context context, String stateMachine) {
        try {
            RLog.i("RabbitAuthenticationUIStateMachineSynchronizer", "Loading authentication ui " + stateMachine + " state machine", (Throwable) null);
            InputStream inputStreamOpen = context.getAssets().open("statemachines/" + stateMachine + "/statemachine.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            return new ByteArrayInputStream(ByteStreamsKt.readBytes(inputStreamOpen));
        } catch (Throwable th) {
            RLog.e("RabbitAuthenticationUIStateMachineSynchronizer", "Failed to load authentication ui state machine", th);
            return new ByteArrayInputStream(new byte[0]);
        }
    }

    public final Context getContext$RabbitAuthenticationUI_Android_release() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    @Override // com.amazon.rabbit.platform.data.DataSyncSource
    public Iterator<StateMachineDataSource> getSyncData() {
        List<String> list = this.stateMachines;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            arrayList.add(new StateMachineDataSource(str, loadStateMachineStream(getContext$RabbitAuthenticationUI_Android_release(), str), loadAspectsStream(getContext$RabbitAuthenticationUI_Android_release(), str), null, 8, null));
        }
        return arrayList.iterator();
    }

    public final void setContext$RabbitAuthenticationUI_Android_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }
}
