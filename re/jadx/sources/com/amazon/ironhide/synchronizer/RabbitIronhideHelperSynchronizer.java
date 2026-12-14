package com.amazon.ironhide.synchronizer;

import android.content.Context;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.platform.data.DataSyncSource;
import com.amazon.rabbit.platform.data.StateMachineDataSource;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: RabbitIronhideHelperSynchronizer.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\rH\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/ironhide/synchronizer/RabbitIronhideHelperSynchronizer;", "Lcom/amazon/rabbit/platform/data/DataSyncSource;", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext$RabbitIronhideHelper_Kotlin_release", "()Landroid/content/Context;", "setContext$RabbitIronhideHelper_Kotlin_release", "(Landroid/content/Context;)V", "stateMachineAspectNames", "", "", "getSyncData", "", "load", "Ljava/io/ByteArrayInputStream;", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "loadStateMachineStream", "Companion", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitIronhideHelperSynchronizer implements DataSyncSource<StateMachineDataSource> {
    public static final String ASPECTS_FILE = "aspects.json";
    public static final String GET_PROVIDER_DETAILS_DOCUMENT_STATE_MACHINE = "GetProviderDetailsDocumentStateMachine";
    public static final String HELPER_CHECKIN_WORKFLOW_STATE_MACHINE = "HelperCheckinWorkflowStateMachine";
    public static final String IRONHIDE_STATE_MACHINES_SYNCHRONIZER_RESOURCE = "ironhide:StateMachineSynchronizer";
    public static final String STATE_MACHINE_DIRECTORY = "statemachines";
    public static final String STATE_MACHINE_FILE = "statemachine.json";
    public static final String UNPAIR_HELPER_STATE_MACHINE = "UnPairWithHelper";

    @Inject
    public Context context;
    private final List<String> stateMachineAspectNames;

    /* JADX INFO: renamed from: com.amazon.ironhide.synchronizer.RabbitIronhideHelperSynchronizer$getSyncData$1, reason: invalid class name */
    /* JADX INFO: compiled from: RabbitIronhideHelperSynchronizer.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\n\u0010\u0003\u001a\u00020\u0004H\u0096\u0082\u0004J\n\u0010\u0005\u001a\u00020\u0002H\u0096\u0082\u0004¨\u0006\u0006"}, d2 = {"com/amazon/ironhide/synchronizer/RabbitIronhideHelperSynchronizer$getSyncData$1", "", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "hasNext", "", "next", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<StateMachineDataSource>, KMappedMarker {
        final /* synthetic */ Iterator<String> $iterator;
        final /* synthetic */ RabbitIronhideHelperSynchronizer this$0;

        public AnonymousClass1(Iterator<String> it, RabbitIronhideHelperSynchronizer rabbitIronhideHelperSynchronizer) {
            this.$iterator = it;
            this.this$0 = rabbitIronhideHelperSynchronizer;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.$iterator.hasNext();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public StateMachineDataSource next() {
            ByteArrayInputStream byteArrayInputStreamLoad;
            String next = this.$iterator.next();
            RabbitIronhideHelperSynchronizer rabbitIronhideHelperSynchronizer = this.this$0;
            ByteArrayInputStream byteArrayInputStreamLoadStateMachineStream = rabbitIronhideHelperSynchronizer.loadStateMachineStream(rabbitIronhideHelperSynchronizer.getContext$RabbitIronhideHelper_Kotlin_release(), next);
            if (Intrinsics.areEqual(next, RabbitIronhideHelperSynchronizer.HELPER_CHECKIN_WORKFLOW_STATE_MACHINE)) {
                RabbitIronhideHelperSynchronizer rabbitIronhideHelperSynchronizer2 = this.this$0;
                byteArrayInputStreamLoad = rabbitIronhideHelperSynchronizer2.load(rabbitIronhideHelperSynchronizer2.getContext$RabbitIronhideHelper_Kotlin_release(), next);
            } else {
                byteArrayInputStreamLoad = null;
            }
            return new StateMachineDataSource(next, byteArrayInputStreamLoadStateMachineStream, byteArrayInputStreamLoad, null, 8, null);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public RabbitIronhideHelperSynchronizer() {
        DaggerAndroid.inject(this);
        this.stateMachineAspectNames = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{GET_PROVIDER_DETAILS_DOCUMENT_STATE_MACHINE, HELPER_CHECKIN_WORKFLOW_STATE_MACHINE, UNPAIR_HELPER_STATE_MACHINE});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ByteArrayInputStream load(Context context, String stateMachineName) {
        try {
            InputStream inputStreamOpen = context.getAssets().open("statemachines/" + stateMachineName + "/aspects.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            return new ByteArrayInputStream(ByteStreamsKt.readBytes(inputStreamOpen));
        } catch (Throwable unused) {
            return new ByteArrayInputStream(new byte[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ByteArrayInputStream loadStateMachineStream(Context context, String stateMachineName) {
        try {
            RLog.i("RabbitIronhideHelperSynchronizer", "Loading ironhide state machine: " + stateMachineName, (Throwable) null);
            InputStream inputStreamOpen = context.getAssets().open("statemachines/" + stateMachineName + "/statemachine.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            return new ByteArrayInputStream(ByteStreamsKt.readBytes(inputStreamOpen));
        } catch (Throwable th) {
            RLog.e("RabbitIronhideHelperSynchronizer", "Failed to load " + stateMachineName, th);
            return new ByteArrayInputStream(new byte[0]);
        }
    }

    public final Context getContext$RabbitIronhideHelper_Kotlin_release() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    @Override // com.amazon.rabbit.platform.data.DataSyncSource
    public Iterator<StateMachineDataSource> getSyncData() {
        return new AnonymousClass1(this.stateMachineAspectNames.iterator(), this);
    }

    public final void setContext$RabbitIronhideHelper_Kotlin_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }
}
