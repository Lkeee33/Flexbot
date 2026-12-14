package com.amazon.rabbit.android.accesspoints.business.elockers.openslot;

import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import androidx.compose.foundation.text.BasicTextKt$$ExternalSyntheticLambda3;
import androidx.datastore.DataStoreDelegateKt$$ExternalSyntheticOutline0;
import com.amazon.accesspointdxcore.model.common.enums.PackagePurpose;
import com.amazon.geostudio.sdk.GeoStudioSession$$ExternalSyntheticLambda2;
import com.amazon.lastmile.itinerary.models.FulfillmentType;
import com.amazon.rabbit.android.accesspoints.business.elockers.ELockerManager;
import com.amazon.rabbit.android.accesspoints.business.elockers.exceptions.ELockerOpenSlotFailureThrowable;
import com.amazon.rabbit.android.accesspoints.business.elockers.monitorstatus.ELockerStatusFailureException;
import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerConnectionStatus;
import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerOpenSlotFailureReason;
import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerReattemptOpenReason;
import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerSlotStatus;
import com.amazon.rabbit.android.accesspoints.metrics.APMetricsHelper;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.presentation.presentgenericcontent.PresentGenericContentAction;
import com.amazon.rabbit.android.presentation.presentgenericcontent.PresentGenericContentContract;
import com.amazon.rabbit.brics.Interactor;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt$$ExternalSyntheticLambda4;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import com.amazonaws.services.s3.model.InstructionFileId;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: OpenELockerSlotInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0010\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0014J\b\u00100\u001a\u00020-H\u0014J\r\u00101\u001a\u00020-H\u0001¢\u0006\u0002\b2J\b\u00103\u001a\u00020\u000fH\u0002J\b\u00104\u001a\u00020-H\u0002J\b\u00105\u001a\u00020\u000fH\u0002J\b\u00106\u001a\u000207H\u0002J\b\u00108\u001a\u00020-H\u0002J\b\u00109\u001a\u00020-H\u0002J\b\u0010:\u001a\u00020-H\u0002J\n\u0010;\u001a\u0004\u0018\u00010<H\u0002J\n\u0010=\u001a\u0004\u0018\u00010<H\u0002J\r\u0010>\u001a\u00020-H\u0010¢\u0006\u0002\b?J\u0010\u0010@\u001a\u00020-2\u0006\u0010A\u001a\u00020\u000fH\u0002J\u0010\u0010B\u001a\u00020-2\u0006\u0010C\u001a\u00020DH\u0002J\u001e\u0010E\u001a\u00020-2\b\b\u0002\u0010F\u001a\u00020G2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010IH\u0002J\u0010\u0010J\u001a\u00020-2\u0006\u0010K\u001a\u00020IH\u0002J\u0010\u0010L\u001a\u00020-2\u0006\u0010M\u001a\u00020IH\u0002J\u0010\u0010N\u001a\u00020-2\u0006\u0010O\u001a\u00020\u0012H\u0002J\b\u0010P\u001a\u00020-H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R!\u0010\u0018\u001a\u0015\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00150\u00150\u0019¢\u0006\u0002\b\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u001c\u001a\u00020\u001d8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R!\u0010$\u001a\u00020\u001d8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\b'\u0010#\u0012\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!R!\u0010(\u001a\u00020\u001d8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\b+\u0010#\u0012\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!¨\u0006Q"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotInteractor;", "Lcom/amazon/rabbit/brics/Interactor;", "lockerManager", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/ELockerManager;", "metricsHelper", "Lcom/amazon/rabbit/android/accesspoints/metrics/APMetricsHelper;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "contract", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotContract;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/business/elockers/ELockerManager;Lcom/amazon/rabbit/android/accesspoints/metrics/APMetricsHelper;Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotContract;)V", "connectionStatusDisposable", "Lio/reactivex/rxjava3/disposables/Disposable;", "currentLockerStatus", "Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerSlotStatus;", "openSlotDisposable", "metric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "commands", "Lio/reactivex/rxjava3/core/Observable;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotCommand;", "getCommands$RabbitAndroidAccessPoints_release", "()Lio/reactivex/rxjava3/core/Observable;", "commandsSubject", "Lio/reactivex/rxjava3/subjects/PublishSubject;", "kotlin.jvm.PlatformType", "Lio/reactivex/rxjava3/annotations/NonNull;", "defaultListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "getDefaultListener$RabbitAndroidAccessPoints_release$annotations", "()V", "getDefaultListener$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/platform/tasks/TaskListener;", "defaultListener$delegate", "Lkotlin/Lazy;", "disconnectedListener", "getDisconnectedListener$RabbitAndroidAccessPoints_release$annotations", "getDisconnectedListener$RabbitAndroidAccessPoints_release", "disconnectedListener$delegate", "promptCompletionListener", "getPromptCompletionListener$RabbitAndroidAccessPoints_release$annotations", "getPromptCompletionListener$RabbitAndroidAccessPoints_release", "promptCompletionListener$delegate", "onAttach", "", "savedState", "Landroid/os/Bundle;", "onDetach", "monitorELockerConnection", "monitorELockerConnection$RabbitAndroidAccessPoints_release", "getSlotStatus", "updateViewDisconnected", "getDisconnectedDeliverySlotStatus", "getDisconnectedResult", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotResult;", "updateViewInProgress", "updateViewSlotOpen", "updateViewPromptFulfillmentCompleted", "getUpdatedReattemptReasonForDelivery", "Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerReattemptOpenReason;", "getUpdatedReattemptReason", "openSlot", "openSlot$RabbitAndroidAccessPoints_release", "onSlotOpenResult", "lockerStatus", "onSlotOpenFailure", "throwable", "", "recordMetric", "success", "", "failureReason", "", "recordUserTappedButton", "buttonName", "recordAppLoadedPageMetric", "pageName", "tagCommonAttributesAndRecordMetric", "rabbitMetric", "cleanup", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class OpenELockerSlotInteractor extends Interactor {
    private final PublishSubject<OpenELockerSlotCommand> commandsSubject;
    private Disposable connectionStatusDisposable;
    private final OpenELockerSlotContract contract;
    private ELockerSlotStatus currentLockerStatus;

    /* JADX INFO: renamed from: defaultListener$delegate, reason: from kotlin metadata */
    private final Lazy defaultListener;

    /* JADX INFO: renamed from: disconnectedListener$delegate, reason: from kotlin metadata */
    private final Lazy disconnectedListener;
    private final ELockerManager lockerManager;
    private final RabbitMetric metric;
    private final APMetricsHelper metricsHelper;
    private Disposable openSlotDisposable;

    /* JADX INFO: renamed from: promptCompletionListener$delegate, reason: from kotlin metadata */
    private final Lazy promptCompletionListener;
    private final WeblabManager weblabManager;

    /* JADX INFO: compiled from: OpenELockerSlotInteractor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ELockerReattemptOpenReason.values().length];
            try {
                iArr[ELockerReattemptOpenReason.SWITCHEROO_CORRECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ELockerReattemptOpenReason.PACKAGE_NOT_PICKEDUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FulfillmentType.values().length];
            try {
                iArr2[FulfillmentType.LOCKER_DELIVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[FulfillmentType.ELOCKER_DELIVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.amazon.rabbit.android.accesspoints.business.elockers.openslot.OpenELockerSlotInteractor$onAttach$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenELockerSlotInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.rabbit.android.accesspoints.business.elockers.openslot.OpenELockerSlotInteractor$onAttach$1", f = "OpenELockerSlotInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenELockerSlotInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OpenELockerSlotInteractor.this.openSlot$RabbitAndroidAccessPoints_release();
            return Unit.INSTANCE;
        }
    }

    public OpenELockerSlotInteractor(ELockerManager lockerManager, APMetricsHelper metricsHelper, WeblabManager weblabManager, OpenELockerSlotContract contract) {
        Intrinsics.checkNotNullParameter(lockerManager, "lockerManager");
        Intrinsics.checkNotNullParameter(metricsHelper, "metricsHelper");
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(contract, "contract");
        this.lockerManager = lockerManager;
        this.metricsHelper = metricsHelper;
        this.weblabManager = weblabManager;
        this.contract = contract;
        this.metric = new RabbitMetric(EventNames.USER_OPENED_LOCKER);
        PublishSubject<OpenELockerSlotCommand> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.commandsSubject = publishSubjectCreate;
        this.defaultListener = LazyKt.lazy(new String0_commonMainKt$$ExternalSyntheticLambda4(4));
        int i2 = 7;
        this.disconnectedListener = LazyKt.lazy(new GeoStudioSession$$ExternalSyntheticLambda2(this, i2));
        this.promptCompletionListener = LazyKt.lazy(new BasicTextKt$$ExternalSyntheticLambda3(this, i2));
    }

    private final void cleanup() {
        Disposable disposable = this.openSlotDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        this.openSlotDisposable = null;
        Disposable disposable2 = this.connectionStatusDisposable;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.connectionStatusDisposable = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.amazon.rabbit.android.accesspoints.business.elockers.openslot.OpenELockerSlotInteractor$defaultListener$2$1] */
    public static final OpenELockerSlotInteractor$defaultListener$2$1 defaultListener_delegate$lambda$0() {
        return new TaskListener() { // from class: com.amazon.rabbit.android.accesspoints.business.elockers.openslot.OpenELockerSlotInteractor$defaultListener$2$1
            @Override // com.amazon.rabbit.platform.tasks.TaskListener
            public void onCompletion(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
            }

            @Override // com.amazon.rabbit.platform.tasks.TaskListener
            public void onFailure(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.amazon.rabbit.android.accesspoints.business.elockers.openslot.OpenELockerSlotInteractor$disconnectedListener$2$1] */
    public static final OpenELockerSlotInteractor$disconnectedListener$2$1 disconnectedListener_delegate$lambda$0(final OpenELockerSlotInteractor openELockerSlotInteractor) {
        return new TaskListener() { // from class: com.amazon.rabbit.android.accesspoints.business.elockers.openslot.OpenELockerSlotInteractor$disconnectedListener$2$1
            @Override // com.amazon.rabbit.platform.tasks.TaskListener
            public void onCompletion(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.this$0.recordUserTappedButton(OpenELockerSlotMetricsConstants.CLOSED_DISCONNECTED_ELOCKER_BUTTON);
                OpenELockerSlotInteractor.recordMetric$default(this.this$0, false, null, 3, null);
                this.this$0.commandsSubject.onNext(new OpenELockerSlotCommand.Complete(this.this$0.getDisconnectedResult()));
            }

            @Override // com.amazon.rabbit.platform.tasks.TaskListener
            public void onFailure(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.this$0.commandsSubject.onError(throwable);
            }
        };
    }

    @VisibleForTesting
    public static /* synthetic */ void getDefaultListener$RabbitAndroidAccessPoints_release$annotations() {
    }

    private final ELockerSlotStatus getDisconnectedDeliverySlotStatus() {
        ELockerReattemptOpenReason reattemptReason$RabbitAndroidAccessPoints_release = this.contract.getReattemptReason$RabbitAndroidAccessPoints_release();
        int i2 = reattemptReason$RabbitAndroidAccessPoints_release == null ? -1 : WhenMappings.$EnumSwitchMapping$0[reattemptReason$RabbitAndroidAccessPoints_release.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return new ELockerSlotStatus(false, Boolean.TRUE, false, null, 12, null);
        }
        return new ELockerSlotStatus(false, Boolean.FALSE, false, null, 12, null);
    }

    @VisibleForTesting
    public static /* synthetic */ void getDisconnectedListener$RabbitAndroidAccessPoints_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OpenELockerSlotResult getDisconnectedResult() {
        ELockerSlotStatus disconnectedDeliverySlotStatus;
        int i2 = WhenMappings.$EnumSwitchMapping$1[this.contract.getFulfillmentType$RabbitAndroidAccessPoints_release().ordinal()];
        if (i2 == 1 || i2 == 2) {
            disconnectedDeliverySlotStatus = getDisconnectedDeliverySlotStatus();
        } else {
            disconnectedDeliverySlotStatus = new ELockerSlotStatus(false, Boolean.TRUE, false, null, 12, null);
        }
        return new OpenELockerSlotResult(disconnectedDeliverySlotStatus, null, null, false, null, 22, null);
    }

    @VisibleForTesting
    public static /* synthetic */ void getPromptCompletionListener$RabbitAndroidAccessPoints_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ELockerSlotStatus getSlotStatus() {
        return this.lockerManager.openSlotStatus((this.contract.getFulfillmentType$RabbitAndroidAccessPoints_release() == FulfillmentType.LOCKER_DELIVERY || this.contract.getFulfillmentType$RabbitAndroidAccessPoints_release() == FulfillmentType.ELOCKER_DELIVERY) ? PackagePurpose.PACKAGE_DELIVERY : PackagePurpose.PACKAGE_PICKUP);
    }

    private final ELockerReattemptOpenReason getUpdatedReattemptReason() {
        int i2 = WhenMappings.$EnumSwitchMapping$1[this.contract.getFulfillmentType$RabbitAndroidAccessPoints_release().ordinal()];
        return (i2 == 1 || i2 == 2) ? getUpdatedReattemptReasonForDelivery() : this.contract.getReattemptReason$RabbitAndroidAccessPoints_release();
    }

    private final ELockerReattemptOpenReason getUpdatedReattemptReasonForDelivery() {
        ELockerSlotStatus slotStatus = getSlotStatus();
        ELockerReattemptOpenReason reattemptReason$RabbitAndroidAccessPoints_release = this.contract.getReattemptReason$RabbitAndroidAccessPoints_release();
        int i2 = reattemptReason$RabbitAndroidAccessPoints_release == null ? -1 : WhenMappings.$EnumSwitchMapping$0[reattemptReason$RabbitAndroidAccessPoints_release.ordinal()];
        if (i2 != 1 && i2 != 2) {
            return this.contract.getReattemptReason$RabbitAndroidAccessPoints_release();
        }
        if (!slotStatus.isRequestInProgress() && !slotStatus.isOpen() && !Intrinsics.areEqual(slotStatus.isEmpty(), Boolean.TRUE)) {
            return this.contract.getReattemptReason$RabbitAndroidAccessPoints_release();
        }
        RLog.i("OpenELockerSlotInteractor", "Open slot command is already sent for " + this.contract.getReattemptReason$RabbitAndroidAccessPoints_release() + InstructionFileId.DOT, (Throwable) null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSlotOpenFailure(Throwable throwable) {
        ELockerSlotStatus eLockerSlotStatus = this.currentLockerStatus;
        Boolean boolValueOf = eLockerSlotStatus != null ? Boolean.valueOf(eLockerSlotStatus.isOpen()) : null;
        ELockerSlotStatus eLockerSlotStatus2 = this.currentLockerStatus;
        RLog.e("OpenELockerSlotInteractor", "Error connecting to ELocker isOpen: " + boolValueOf + ", isEmpty: " + (eLockerSlotStatus2 != null ? eLockerSlotStatus2.isEmpty() : null), throwable);
        ELockerOpenSlotFailureThrowable eLockerOpenSlotFailureThrowable = throwable instanceof ELockerOpenSlotFailureThrowable ? (ELockerOpenSlotFailureThrowable) throwable : new ELockerOpenSlotFailureThrowable("unknown error", ELockerOpenSlotFailureReason.UNKNOWN_ERROR, null, null, 12, null);
        ELockerSlotStatus eLockerSlotStatus3 = this.currentLockerStatus;
        ELockerSlotStatus eLockerSlotStatusCopy$default = eLockerSlotStatus3 != null ? ELockerSlotStatus.copy$default(eLockerSlotStatus3, false, null, false, null, 11, null) : null;
        this.currentLockerStatus = eLockerSlotStatusCopy$default;
        this.commandsSubject.onNext(new OpenELockerSlotCommand.Complete(new OpenELockerSlotResult(eLockerSlotStatusCopy$default, eLockerOpenSlotFailureThrowable.getFailureReason(), null, false, null, 28, null)));
        recordMetric(false, eLockerOpenSlotFailureThrowable.getFailureReason().name());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSlotOpenResult(ELockerSlotStatus lockerStatus) {
        this.currentLockerStatus = lockerStatus;
        if (lockerStatus.isRequestInProgress()) {
            RLog.i("OpenELockerSlotInteractor", "Slot request in progress, update view to in progress", (Throwable) null);
            updateViewInProgress();
            return;
        }
        if (lockerStatus.isOpen()) {
            RLog.i("OpenELockerSlotInteractor", "Slot is open, requesting time out with increased values.", (Throwable) null);
            updateViewSlotOpen();
            this.lockerManager.resetTimeout(360, 30);
        } else {
            if (lockerStatus.isOpen()) {
                return;
            }
            RLog.i("OpenELockerSlotInteractor", "Slot is now closed.", (Throwable) null);
            recordMetric$default(this, true, null, 2, null);
            this.commandsSubject.onNext(new OpenELockerSlotCommand.Complete(new OpenELockerSlotResult(lockerStatus, null, null, false, null, 30, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.amazon.rabbit.android.accesspoints.business.elockers.openslot.OpenELockerSlotInteractor$promptCompletionListener$2$1] */
    public static final OpenELockerSlotInteractor$promptCompletionListener$2$1 promptCompletionListener_delegate$lambda$0(final OpenELockerSlotInteractor openELockerSlotInteractor) {
        return new TaskListener() { // from class: com.amazon.rabbit.android.accesspoints.business.elockers.openslot.OpenELockerSlotInteractor$promptCompletionListener$2$1

            /* JADX INFO: compiled from: OpenELockerSlotInteractor.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[PresentGenericContentAction.values().length];
                    try {
                        iArr[PresentGenericContentAction.PRIMARY_BUTTON_CLICKED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[PresentGenericContentAction.SECONDARY_BUTTON_CLICKED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.amazon.rabbit.platform.tasks.TaskListener
            public void onCompletion(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (value instanceof PresentGenericContentAction) {
                    int i2 = WhenMappings.$EnumSwitchMapping$0[((PresentGenericContentAction) value).ordinal()];
                    if (i2 == 1) {
                        this.this$0.recordUserTappedButton(OpenELockerSlotMetricsConstants.YES_FULFILLMENT_COMPLETED_AFTER_EARLY_DISCONNECT);
                        OpenELockerSlotInteractor.recordMetric$default(this.this$0, false, null, 3, null);
                        this.this$0.commandsSubject.onNext(new OpenELockerSlotCommand.Complete(this.this$0.getDisconnectedResult()));
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.this$0.recordUserTappedButton(OpenELockerSlotMetricsConstants.NO_SLOT_DID_NOT_OPEN_AFTER_EARLY_DISCONNECT);
                        this.this$0.commandsSubject.onError(new ELockerStatusFailureException());
                    }
                }
                this.this$0.commandsSubject.onNext(new OpenELockerSlotCommand.Complete(this.this$0.getDisconnectedResult()));
            }

            @Override // com.amazon.rabbit.platform.tasks.TaskListener
            public void onFailure(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.this$0.commandsSubject.onError(throwable);
            }
        };
    }

    private final void recordAppLoadedPageMetric(String pageName) {
        RabbitMetric rabbitMetricAddAttribute = new RabbitMetric(EventNames.APP_LOADED_PAGE).addAttribute(EventAttributes.PAGE_LOADED, pageName);
        Intrinsics.checkNotNull(rabbitMetricAddAttribute);
        tagCommonAttributesAndRecordMetric(rabbitMetricAddAttribute);
    }

    private final void recordMetric(boolean success, String failureReason) {
        this.metric.stopTimer(EventMetrics.DURATION).addSuccessMetric(success);
        this.metric.addAttribute(EventAttributes.ERROR_TYPE, failureReason);
        tagCommonAttributesAndRecordMetric(this.metric);
    }

    public static /* synthetic */ void recordMetric$default(OpenELockerSlotInteractor openELockerSlotInteractor, boolean z2, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordMetric");
        }
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        openELockerSlotInteractor.recordMetric(z2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordUserTappedButton(String buttonName) {
        RabbitMetric rabbitMetricAddAttribute = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT).addAttribute(EventAttributes.UI_ELEMENT, buttonName);
        Intrinsics.checkNotNull(rabbitMetricAddAttribute);
        tagCommonAttributesAndRecordMetric(rabbitMetricAddAttribute);
    }

    private final void tagCommonAttributesAndRecordMetric(RabbitMetric rabbitMetric) {
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, "EVERYWHERE_LOCKER").addAttribute(EventAttributes.SCANNABLE_ID, this.contract.getScannableId$RabbitAndroidAccessPoints_release()).addAttribute(EventAttributes.FULFILLMENT_TYPE, this.contract.getFulfillmentType$RabbitAndroidAccessPoints_release().name());
        this.metricsHelper.record(rabbitMetric);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateViewDisconnected() {
        recordAppLoadedPageMetric(OpenELockerSlotMetricsConstants.OPEN_ELOCKER_SLOT_OFFLINE);
        this.commandsSubject.onNext(new OpenELockerSlotCommand.UpdateChild(PresentGenericContentContract.copy$default(this.contract.getResources$RabbitAndroidAccessPoints_release(), null, null, null, null, null, null, this.contract.getClosedLockerButtonTitle$RabbitAndroidAccessPoints_release(), false, null, false, null, false, null, 8127, null), getDisconnectedListener$RabbitAndroidAccessPoints_release()));
    }

    private final void updateViewInProgress() {
        PresentGenericContentContract inProgressResources$RabbitAndroidAccessPoints_release = this.contract.getInProgressResources$RabbitAndroidAccessPoints_release();
        if (inProgressResources$RabbitAndroidAccessPoints_release != null) {
            recordAppLoadedPageMetric(OpenELockerSlotMetricsConstants.OPEN_ELOCKER_SLOT_IN_PROGRESS);
            this.commandsSubject.onNext(new OpenELockerSlotCommand.UpdateChild(inProgressResources$RabbitAndroidAccessPoints_release, getDefaultListener$RabbitAndroidAccessPoints_release()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateViewPromptFulfillmentCompleted() {
        PresentGenericContentContract didCompleteResources$RabbitAndroidAccessPoints_release = this.contract.getDidCompleteResources$RabbitAndroidAccessPoints_release();
        if (didCompleteResources$RabbitAndroidAccessPoints_release != null) {
            recordAppLoadedPageMetric(OpenELockerSlotMetricsConstants.PROMPT_IF_FULFILLMENT_COMPLETED_AFTER_EARLY_DISCONNECT);
            this.commandsSubject.onNext(new OpenELockerSlotCommand.UpdateChild(didCompleteResources$RabbitAndroidAccessPoints_release, getPromptCompletionListener$RabbitAndroidAccessPoints_release()));
        }
    }

    private final void updateViewSlotOpen() {
        recordAppLoadedPageMetric(OpenELockerSlotMetricsConstants.OPEN_ELOCKER_SLOT);
        this.commandsSubject.onNext(new OpenELockerSlotCommand.UpdateChild(this.contract.getResources$RabbitAndroidAccessPoints_release(), getDefaultListener$RabbitAndroidAccessPoints_release()));
    }

    public final Observable<OpenELockerSlotCommand> getCommands$RabbitAndroidAccessPoints_release() {
        Observable<OpenELockerSlotCommand> observableHide = this.commandsSubject.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final TaskListener getDefaultListener$RabbitAndroidAccessPoints_release() {
        return (TaskListener) this.defaultListener.getValue();
    }

    public final TaskListener getDisconnectedListener$RabbitAndroidAccessPoints_release() {
        return (TaskListener) this.disconnectedListener.getValue();
    }

    public final TaskListener getPromptCompletionListener$RabbitAndroidAccessPoints_release() {
        return (TaskListener) this.promptCompletionListener.getValue();
    }

    @VisibleForTesting
    public final void monitorELockerConnection$RabbitAndroidAccessPoints_release() {
        this.connectionStatusDisposable = this.lockerManager.lockerStatus().subscribe(new Consumer() { // from class: com.amazon.rabbit.android.accesspoints.business.elockers.openslot.OpenELockerSlotInteractor$monitorELockerConnection$1
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(ELockerConnectionStatus status) {
                Intrinsics.checkNotNullParameter(status, "status");
                ELockerSlotStatus slotStatus = this.this$0.getSlotStatus();
                if (status != ELockerConnectionStatus.CONNECTED) {
                    if (slotStatus.isRequestInProgress() && this.this$0.weblabManager.isTreatment(Weblab.EVERYWHERE_LOCKERS_RECONNECT, "C")) {
                        RLog.i("OpenELockerSlotInteractor", "Disconnected while a request was in progress.", (Throwable) null);
                        this.this$0.updateViewPromptFulfillmentCompleted();
                    } else {
                        if (!slotStatus.isOpen() || this.this$0.weblabManager.isTreatment(Weblab.EVERYWHERE_LOCKERS_RECONNECT, "T2")) {
                            return;
                        }
                        RLog.i("OpenELockerSlotInteractor", "Disconnected while a slot was open.", (Throwable) null);
                        this.this$0.updateViewDisconnected();
                    }
                }
            }
        });
    }

    @Override // com.amazon.rabbit.brics.Interactor
    public void onAttach(Bundle savedState) {
        super.onAttach(savedState);
        monitorELockerConnection$RabbitAndroidAccessPoints_release();
        BuildersKt__Builders_commonKt.launch$default(DataStoreDelegateKt$$ExternalSyntheticOutline0.m(null, 1, null, Dispatchers.getDefault()), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.amazon.rabbit.brics.Interactor
    public void onDetach() {
        super.onDetach();
        cleanup();
    }

    public void openSlot$RabbitAndroidAccessPoints_release() {
        RLog.i("OpenELockerSlotInteractor", "ELocker scannableId: " + this.contract.getScannableId$RabbitAndroidAccessPoints_release() + ", reattemptReason: " + this.contract.getReattemptReason$RabbitAndroidAccessPoints_release(), (Throwable) null);
        ELockerReattemptOpenReason updatedReattemptReason = getUpdatedReattemptReason();
        this.metric.startTimer(EventMetrics.DURATION);
        this.openSlotDisposable = this.lockerManager.openSlot(this.contract.getScannableId$RabbitAndroidAccessPoints_release(), updatedReattemptReason).subscribe(new Consumer() { // from class: com.amazon.rabbit.android.accesspoints.business.elockers.openslot.OpenELockerSlotInteractor$openSlot$2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(ELockerSlotStatus p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.$tmp0.onSlotOpenResult(p0);
            }
        }, new Consumer() { // from class: com.amazon.rabbit.android.accesspoints.business.elockers.openslot.OpenELockerSlotInteractor$openSlot$3
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.$tmp0.onSlotOpenFailure(p0);
            }
        });
    }
}
