package com.withpersona.sdk2.inquiry.governmentid.cameraScreen;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.ScrollNode$$ExternalSyntheticLambda2;
import androidx.compose.foundation.ScrollNode$$ExternalSyntheticLambda3;
import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda1;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amazon.rabbit.android.presentation.modalmessage.ModalView$$ExternalSyntheticLambda0;
import com.amplifyframework.predictions.aws.operation.AWSTranslateTextOperation$$ExternalSyntheticLambda0;
import com.squareup.workflow1.ui.LayoutRunner;
import com.squareup.workflow1.ui.ViewEnvironment;
import com.withpersona.sdk2.camera.AutoCaptureRule;
import com.withpersona.sdk2.camera.CameraController;
import com.withpersona.sdk2.camera.CameraControllerKt;
import com.withpersona.sdk2.camera.CameraPropertiesKt;
import com.withpersona.sdk2.camera.CameraState;
import com.withpersona.sdk2.camera.GovernmentIdFeed;
import com.withpersona.sdk2.camera.NoActiveRecordingError;
import com.withpersona.sdk2.camera.ParsedIdSideOrNone;
import com.withpersona.sdk2.camera.RecordingInterrupted;
import com.withpersona.sdk2.camera.RecordingResult;
import com.withpersona.sdk2.camera.UnsupportedDevice;
import com.withpersona.sdk2.camera.analyzers.ComposableImageAnalyzer;
import com.withpersona.sdk2.camera.analyzers.LightConditionAnalyzer;
import com.withpersona.sdk2.camera.feed.CameraFeedKt;
import com.withpersona.sdk2.camera.video.VideoCaptureMethod;
import com.withpersona.sdk2.inquiry.governmentid.AssetConfigUtilsKt;
import com.withpersona.sdk2.inquiry.governmentid.DesignVersion;
import com.withpersona.sdk2.inquiry.governmentid.GovernmentIdState;
import com.withpersona.sdk2.inquiry.governmentid.GovernmentIdWorkflowUtilsKt;
import com.withpersona.sdk2.inquiry.governmentid.IdConfig;
import com.withpersona.sdk2.inquiry.governmentid.IdFrameHelperKt;
import com.withpersona.sdk2.inquiry.governmentid.OverlayAssets;
import com.withpersona.sdk2.inquiry.governmentid.Screen;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.resources.R$color;
import com.withpersona.sdk2.inquiry.shared.ContextUtilsKt;
import com.withpersona.sdk2.inquiry.shared.systemUiController.SystemUiControllerUtilsKt;
import com.withpersona.sdk2.inquiry.shared.ui.ViewUtilsKt;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureButtonType;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureState;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdButtonEventData;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdStateEventData;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt$$ExternalSyntheticLambda7;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: CameraScreenRunner.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CameraScreenRunner implements LayoutRunner<Screen.CameraScreen> {
    public final CameraController cameraController;
    public Job cameraStateListenerJob;
    public final Context context;
    public Job currentCaptureJob;
    public Function1<? super Throwable, Unit> currentErrorHandler;
    public boolean currentHolographicTorchEnabled;
    public final GovernmentIdFeed governmentIdFeed;
    public Integer lastAutoCaptureRulesId;
    public IdConfig.Side lastLoggedIdleSide;
    public Job maxRecordingLimitJob;
    public Function0<Unit> permissionChangedHandler;
    public final int statusBarColor;
    public final TrackingEventsLogger trackingEventsLogger;
    public final GovIdCaptureViewController viewController;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$1, reason: invalid class name */
    /* JADX INFO: compiled from: CameraScreenRunner.kt */
    public static final class AnonymousClass1 implements DefaultLifecycleObserver {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onResume$lambda$0(CameraScreenRunner cameraScreenRunner) {
            Function0 function0Access$getCurrentPermissionChangedHandler$p = CameraScreenRunner.access$getCurrentPermissionChangedHandler$p(cameraScreenRunner);
            if (function0Access$getCurrentPermissionChangedHandler$p != null) {
                function0Access$getCurrentPermissionChangedHandler$p.invoke();
            }
            cameraScreenRunner.registerCameraStateListener();
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onResume(LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            CameraScreenRunner cameraScreenRunner = CameraScreenRunner.this;
            cameraScreenRunner.viewController.getRoot().post(new AWSTranslateTextOperation$$ExternalSyntheticLambda0(cameraScreenRunner, 1));
        }
    }

    /* JADX INFO: compiled from: CameraScreenRunner.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DesignVersion.values().length];
            try {
                iArr[DesignVersion.K0000.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$registerCameraStateListener$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraScreenRunner.kt */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$registerCameraStateListener$1", f = "CameraScreenRunner.kt", i = {}, l = {378}, m = "invokeSuspend", n = {}, s = {})
    public static final class C32041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C32041(Continuation<? super C32041> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CameraScreenRunner.this.new C32041(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C32041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                final CameraScreenRunner cameraScreenRunner = CameraScreenRunner.this;
                Flow<CameraState> flowCompleteWhenClosed = CameraControllerKt.completeWhenClosed(cameraScreenRunner.cameraController.getCameraState());
                FlowCollector<? super CameraState> flowCollector = new FlowCollector() { // from class: com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner.registerCameraStateListener.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Function1 function1;
                        CameraState cameraState = (CameraState) obj2;
                        boolean z2 = cameraState instanceof CameraState.Ready;
                        CameraScreenRunner cameraScreenRunner2 = cameraScreenRunner;
                        if (z2) {
                            TrackingEventsLogger.logCameraInfoEvent$default(cameraScreenRunner2.trackingEventsLogger, CameraPropertiesKt.toCameraInfoEventData(cameraScreenRunner2.cameraController.getCameraProperties()), false, 2, null);
                        } else if (Intrinsics.areEqual(cameraState, CameraState.Error.INSTANCE)) {
                            Function1 function2 = cameraScreenRunner2.currentErrorHandler;
                            if (function2 != null) {
                                function2.invoke(new UnsupportedDevice());
                            }
                        } else if (cameraState instanceof CameraState.Closed) {
                            CameraState.Closed closed = (CameraState.Closed) cameraState;
                            if (closed.wasRecordingInterrupted && (function1 = cameraScreenRunner2.currentErrorHandler) != null) {
                                function1.invoke(new RecordingInterrupted(closed.isClosedDueToBadCameraConfiguration));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowCompleteWhenClosed.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$showRendering$6, reason: invalid class name */
    /* JADX INFO: compiled from: CameraScreenRunner.kt */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$showRendering$6", f = "CameraScreenRunner.kt", i = {0, 0, 1}, l = {ErrorCode.TE_GET_EARNINGS_ITEMIZED_GATEWAY, ErrorCode.TE_TCS_INITIATE_OTP_VERIFICATION}, m = "invokeSuspend", n = {"it", "$i$a$-List-CameraScreenRunner$showRendering$6$captures$1", "captures"}, s = {"I$2", "I$3", "L$0"})
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Screen.CameraScreen $rendering;
        public int I$0;
        public int I$1;
        public Object L$0;
        public ArrayList L$1;
        public ArrayList L$2;
        public int label;
        public final /* synthetic */ CameraScreenRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Screen.CameraScreen cameraScreen, CameraScreenRunner cameraScreenRunner, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$rendering = cameraScreen;
            this.this$0 = cameraScreenRunner;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$rendering, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0046  */
        /* JADX WARN: Code duplicated, block: B:15:0x005d  */
        /* JADX WARN: Code duplicated, block: B:18:0x0068  */
        /* JADX WARN: Code duplicated, block: B:19:0x006f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005d -> B:16:0x0062). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                com.withpersona.sdk2.inquiry.governmentid.Screen$CameraScreen r2 = r12.$rendering
                r3 = 2
                r4 = 0
                r5 = 1
                com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner r6 = r12.this$0
                if (r1 == 0) goto L38
                if (r1 == r5) goto L24
                if (r1 != r3) goto L1c
                java.lang.Object r12 = r12.L$0
                java.util.List r12 = (java.util.List) r12
                kotlin.ResultKt.throwOnFailure(r13)
                goto L95
            L1c:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L24:
                int r1 = r12.I$1
                int r7 = r12.I$0
                java.util.ArrayList r8 = r12.L$2
                java.util.ArrayList r9 = r12.L$1
                java.lang.Object r10 = r12.L$0
                com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner r10 = (com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner) r10
                kotlin.ResultKt.throwOnFailure(r13)
                kotlin.Result r13 = (kotlin.Result) r13
                java.lang.Object r13 = r13.value
                goto L62
            L38:
                kotlin.ResultKt.throwOnFailure(r13)
                int r13 = r2.remainingCaptureCount
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r13)
                r7 = 0
                r10 = r6
            L44:
                if (r7 >= r13) goto L7a
                com.withpersona.sdk2.camera.CameraController r8 = com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner.access$getCameraController$p(r10)
                r12.L$0 = r10
                r12.L$1 = r1
                r12.L$2 = r1
                r12.I$0 = r13
                r12.I$1 = r7
                r12.label = r5
                java.lang.Object r8 = r8.mo20841takePictureIoAF18A(r12)
                if (r8 != r0) goto L5d
                goto L93
            L5d:
                r9 = r1
                r1 = r7
                r7 = r13
                r13 = r8
                r8 = r9
            L62:
                java.lang.Throwable r11 = kotlin.Result.m21541exceptionOrNullimpl(r13)
                if (r11 != 0) goto L6f
                java.io.File r13 = (java.io.File) r13
                java.lang.String r13 = r13.getAbsolutePath()
                goto L70
            L6f:
                r13 = r4
            L70:
                r8.add(r13)
                int r13 = r1 + 1
                r1 = r7
                r7 = r13
                r13 = r1
                r1 = r9
                goto L44
            L7a:
                com.withpersona.sdk2.inquiry.governmentid.cameraScreen.GovIdCaptureViewController r13 = com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner.access$getViewController$p(r6)
                r13.performImageCaptureHapticFeedback()
                com.withpersona.sdk2.inquiry.governmentid.cameraScreen.GovIdCaptureViewController r13 = com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner.access$getViewController$p(r6)
                r12.L$0 = r1
                r12.L$1 = r4
                r12.L$2 = r4
                r12.label = r3
                java.lang.Object r12 = r13.awaitCaptureAnimations(r12)
                if (r12 != r0) goto L94
            L93:
                return r0
            L94:
                r12 = r1
            L95:
                kotlin.jvm.functions.Function2<java.util.List<java.lang.String>, com.withpersona.sdk2.camera.CameraProperties, kotlin.Unit> r13 = r2.autoCapture
                java.lang.Iterable r12 = (java.lang.Iterable) r12
                java.util.List r12 = kotlin.collections.CollectionsKt___CollectionsKt.filterNotNull(r12)
                com.withpersona.sdk2.camera.CameraController r0 = com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner.access$getCameraController$p(r6)
                com.withpersona.sdk2.camera.CameraProperties r0 = r0.getCameraProperties()
                r13.invoke(r12, r0)
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner.AnonymousClass6.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$showRendering$8, reason: invalid class name */
    /* JADX INFO: compiled from: CameraScreenRunner.kt */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$showRendering$8", f = "CameraScreenRunner.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Screen.CameraScreen $rendering;
        public int label;
        public final /* synthetic */ CameraScreenRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(Screen.CameraScreen cameraScreen, CameraScreenRunner cameraScreenRunner, Continuation continuation) {
            super(2, continuation);
            this.this$0 = cameraScreenRunner;
            this.$rendering = cameraScreen;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass8(this.$rendering, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo20840stopVideoIoAF18A;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            CameraScreenRunner cameraScreenRunner = this.this$0;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                CameraController cameraController = cameraScreenRunner.cameraController;
                this.label = 1;
                objMo20840stopVideoIoAF18A = cameraController.mo20840stopVideoIoAF18A(this);
                if (objMo20840stopVideoIoAF18A == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMo20840stopVideoIoAF18A = ((Result) obj).value;
            }
            boolean zM21545isSuccessimpl = Result.m21545isSuccessimpl(objMo20840stopVideoIoAF18A);
            Screen.CameraScreen cameraScreen = this.$rendering;
            if (zM21545isSuccessimpl) {
                cameraScreen.onLocalVideoFinalized.invoke((RecordingResult) objMo20840stopVideoIoAF18A, cameraScreenRunner.cameraController.getCameraProperties());
                TrackingEventsLogger.logVideoStopEvent$default(cameraScreenRunner.trackingEventsLogger, "government-id", cameraScreen.videoCaptureMethod.toString(), null, null, null, null, false, 124, null);
            }
            Throwable thM21541exceptionOrNullimpl = Result.m21541exceptionOrNullimpl(objMo20840stopVideoIoAF18A);
            if (thM21541exceptionOrNullimpl != null) {
                TrackingEventsLogger.logVideoErrorEvent$default(cameraScreenRunner.trackingEventsLogger, "government-id", cameraScreen.videoCaptureMethod.toString(), null, ExceptionsKt__ExceptionsKt.stackTraceToString(thM21541exceptionOrNullimpl), false, 20, null);
                if (!(thM21541exceptionOrNullimpl instanceof NoActiveRecordingError)) {
                    cameraScreen.onCameraError.invoke(thM21541exceptionOrNullimpl);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public CameraScreenRunner(Context context, GovIdCaptureViewController viewController, CameraController cameraController, GovernmentIdFeed governmentIdFeed, TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(governmentIdFeed, "governmentIdFeed");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.context = context;
        this.viewController = viewController;
        this.cameraController = cameraController;
        this.governmentIdFeed = governmentIdFeed;
        this.trackingEventsLogger = trackingEventsLogger;
        this.statusBarColor = ContextCompat.getColor(context, R$color.blackScreenStatusBarColor);
        viewController.onViewCreated();
        ContextUtilsKt.requireLifecycleOwner(context).getLifecycle().addObserver(new AnonymousClass1());
        registerCameraStateListener();
        viewController.getRoot().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner.2
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v2) {
                Intrinsics.checkNotNullParameter(v2, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v2) {
                Intrinsics.checkNotNullParameter(v2, "v");
                CameraScreenRunner cameraScreenRunner = CameraScreenRunner.this;
                Job job = cameraScreenRunner.maxRecordingLimitJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                cameraScreenRunner.maxRecordingLimitJob = null;
            }
        });
    }

    public static final /* synthetic */ Function0 access$getCurrentPermissionChangedHandler$p(CameraScreenRunner cameraScreenRunner) {
        cameraScreenRunner.getClass();
        return null;
    }

    public static final void access$setupMaxRecordingLimitJobIfNeeded(CameraScreenRunner cameraScreenRunner, Screen.CameraScreen cameraScreen, LifecycleCoroutineScope lifecycleCoroutineScope, long j2) {
        Job job = cameraScreenRunner.maxRecordingLimitJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        cameraScreenRunner.maxRecordingLimitJob = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, Dispatchers.getMain(), null, new CameraScreenRunner$setupMaxRecordingLimitJobIfNeeded$1(j2, cameraScreenRunner, cameraScreen, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showRendering$lambda$0(CameraScreenRunner cameraScreenRunner, boolean z2) {
        TrackingEventsLogger.logGovernmentIdButtonClickEvent$default(cameraScreenRunner.trackingEventsLogger, new GovernmentIdButtonEventData(GovIdCaptureButtonType.FLASH, null, 2, 0 == true ? 1 : 0), false, 2, null);
        cameraScreenRunner.cameraController.enableTorch(z2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showRendering$lambda$1(CameraScreenRunner cameraScreenRunner, Screen.CameraScreen cameraScreen, LifecycleCoroutineScope lifecycleCoroutineScope) {
        Job job = cameraScreenRunner.currentCaptureJob;
        boolean z2 = job != null && job.isActive();
        TrackingEventsLogger.logGovernmentIdButtonClickEvent$default(cameraScreenRunner.trackingEventsLogger, new GovernmentIdButtonEventData(GovIdCaptureButtonType.SHUTTER, null, 2, 0 == true ? 1 : 0), false, 2, null);
        if (!z2) {
            cameraScreen.manualCaptureClicked.invoke();
            cameraScreenRunner.currentCaptureJob = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, Dispatchers.getMain(), null, new CameraScreenRunner$showRendering$2$1(cameraScreen, cameraScreenRunner, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showRendering$lambda$2(CameraScreenRunner cameraScreenRunner) {
        TrackingEventsLogger.logGovernmentIdButtonClickEvent$default(cameraScreenRunner.trackingEventsLogger, new GovernmentIdButtonEventData(GovIdCaptureButtonType.CAPTURE_TIPS, null, 2, 0 == true ? 1 : 0), false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$3(CameraScreenRunner cameraScreenRunner) {
        cameraScreenRunner.cameraController.focus();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRendering$lambda$4(CameraScreenRunner cameraScreenRunner, View view) {
        cameraScreenRunner.cameraController.focus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$5(CameraScreenRunner cameraScreenRunner) {
        CameraFeedKt.updateViewfinderRect(cameraScreenRunner.governmentIdFeed, cameraScreenRunner.cameraController, cameraScreenRunner.viewController.getPointOfInterestView());
        return Unit.INSTANCE;
    }

    public final void registerCameraStateListener() {
        Job job = this.cameraStateListenerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.cameraStateListenerJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ContextUtilsKt.requireLifecycleOwner(this.context)), null, null, new C32041(null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:31:0x0102  */
    /* JADX WARN: Code duplicated, block: B:32:0x0104  */
    /* JADX WARN: Code duplicated, block: B:41:0x0140  */
    /* JADX WARN: Code duplicated, block: B:42:0x0149  */
    /* JADX WARN: Code duplicated, block: B:49:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x0201  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$$ExternalSyntheticLambda1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.squareup.workflow1.ui.LayoutRunner
    public final void showRendering(Screen.CameraScreen rendering, ViewEnvironment viewEnvironment) {
        final CameraScreenRunner cameraScreenRunner;
        Screen.CameraScreen cameraScreen;
        LifecycleCoroutineScope lifecycleCoroutineScope;
        CameraController cameraController;
        final LifecycleCoroutineScope lifecycleCoroutineScope2;
        final Screen.CameraScreen cameraScreen2;
        Integer num;
        boolean z2;
        Screen.CameraScreen.ManualCapture manualCapture;
        NextStep.GovernmentId.AssetConfig.CapturePage capturePage;
        RemoteImage asset;
        LifecycleCoroutineScope lifecycleCoroutineScope3;
        Job job;
        Continuation continuation;
        Job job2;
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        Context context = this.context;
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(ContextUtilsKt.requireLifecycleOwner(context));
        IdConfig.Side side = this.lastLoggedIdleSide;
        IdConfig.Side side2 = rendering.captureSide;
        boolean z3 = rendering.finalizeLocalVideo;
        int i2 = rendering.autoCaptureRulesId;
        GovernmentIdState governmentIdState = rendering.state;
        if (side != side2) {
            this.lastLoggedIdleSide = side2;
            TrackingEventsLogger.logGovernmentIdStateEvent$default(this.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.IDLE, null, GovernmentIdWorkflowUtilsKt.toGovIdCaptureSide(side2), null, 8, null), false, 2, null);
        }
        CameraController cameraController2 = this.cameraController;
        cameraController2.prepare();
        boolean z4 = rendering.holographicTorchEnabled;
        if (z4 != this.currentHolographicTorchEnabled) {
            this.currentHolographicTorchEnabled = z4;
            cameraController2.enableTorch(z4);
        }
        if (!GovIdCaptureViewControllerKt.getWebRtcCaptureInProgress(rendering)) {
            cameraScreenRunner = this;
            cameraScreen = rendering;
            lifecycleCoroutineScope = lifecycleScope;
            if (governmentIdState instanceof GovernmentIdState.WaitForAutocapture) {
                long j2 = cameraScreen.maxRecordingLengthMs;
                boolean z5 = cameraScreen.recordVideoInChunks;
                if (cameraScreen.videoCaptureMethod == VideoCaptureMethod.Upload && !cameraController2.isRecordingLocally()) {
                    LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(ContextUtilsKt.requireLifecycleOwner(context));
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    cameraController = cameraController2;
                    lifecycleCoroutineScope2 = lifecycleCoroutineScope;
                    CameraScreenRunner$startLocalVideoCaptureIfNeeded$1 cameraScreenRunner$startLocalVideoCaptureIfNeeded$1 = new CameraScreenRunner$startLocalVideoCaptureIfNeeded$1(cameraScreenRunner, z5, cameraScreen, lifecycleScope2, j2, null);
                    cameraScreenRunner = cameraScreenRunner;
                    cameraScreen2 = cameraScreen;
                    BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, main, null, cameraScreenRunner$startLocalVideoCaptureIfNeeded$1, 2, null);
                }
            }
            cameraController.setOnVideoChunkRecorded(cameraScreen2.onVideoChunkRecorded);
            cameraController.setAnalyzerEnabled(cameraScreen2.enableAnalyzer);
            SystemUiControllerUtilsKt.updateSystemUiColor(viewEnvironment, context, cameraScreenRunner.statusBarColor);
            num = cameraScreenRunner.lastAutoCaptureRulesId;
            if (num != null || num.intValue() != i2) {
                ParsedIdSideOrNone.Side parsedIdSideOrNone = CameraScreenRunnerKt.toParsedIdSideOrNone(side2);
                List<AutoCaptureRule> list = cameraScreen2.autoCaptureRules;
                List<? extends ComposableImageAnalyzer> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new LightConditionAnalyzer());
                if (WhenMappings.$EnumSwitchMapping$0[cameraScreen2.designVersion.ordinal()] == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                cameraScreenRunner.governmentIdFeed.applyRules(parsedIdSideOrNone, list, listListOf, z2);
                cameraScreenRunner.lastAutoCaptureRulesId = Integer.valueOf(i2);
            }
            cameraScreenRunner.currentErrorHandler = cameraScreen2.onCameraError;
            cameraScreenRunner.permissionChangedHandler = cameraScreen2.checkPermissions;
            String str = cameraScreen2.message;
            String str2 = cameraScreen2.scanInstructions;
            String str3 = cameraScreen2.disclaimer;
            String str4 = cameraScreen2.title;
            String str5 = cameraScreen2.description;
            String str6 = cameraScreen2.hintText;
            manualCapture = cameraScreen2.captureButtonState;
            if (manualCapture == Screen.CameraScreen.ManualCapture.Enabled && !cameraScreen2.isEnabled) {
                manualCapture = Screen.CameraScreen.ManualCapture.Disabled;
            }
            Screen.CameraScreen.ManualCapture manualCapture2 = manualCapture;
            IdConfig.Side side3 = cameraScreen2.captureSide;
            Screen.Overlay overlay = cameraScreen2.overlay;
            OverlayAssets overlayAssetsIdFrameAssetsFor = IdFrameHelperKt.idFrameAssetsFor(context, overlay, side3);
            capturePage = cameraScreen2.assetConfig;
            if (capturePage != null) {
                asset = AssetConfigUtilsKt.getAsset(capturePage, cameraScreen2.idClass, side2);
            } else {
                asset = null;
            }
            cameraScreenRunner.viewController.bind(str, str2, str3, str4, str5, str6, manualCapture2, side3, overlay, overlayAssetsIdFrameAssetsFor, asset, GovIdCaptureViewControllerKt.getWaitingOnWebRtcSetup(cameraScreen2), cameraScreen2.showFinalizeUi, cameraScreen2.navigationState, cameraScreen2.navBarTitle, cameraScreen2.captureTips, cameraScreen2.assetConfig, cameraScreen2.playSideTransition, cameraScreen2.back, cameraScreen2.close, new SequencesKt___SequencesKt$$ExternalSyntheticLambda7(cameraScreenRunner, 11), new Function0() { // from class: com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CameraScreenRunner.showRendering$lambda$1(this.f$0, cameraScreen2, lifecycleCoroutineScope2);
                }
            }, new ScrollNode$$ExternalSyntheticLambda2(cameraScreenRunner, 10), new ScrollNode$$ExternalSyntheticLambda3(cameraScreenRunner, 9), cameraScreen2.styles, cameraScreen2.watermarkText);
            cameraController.getPreviewView().setOnClickListener(new ModalView$$ExternalSyntheticLambda0(cameraScreenRunner, 6));
            if (cameraScreen2.autoCapturing || ((job2 = cameraScreenRunner.currentCaptureJob) != null && job2.isActive())) {
                lifecycleCoroutineScope3 = lifecycleCoroutineScope2;
            } else {
                lifecycleCoroutineScope3 = lifecycleCoroutineScope2;
                cameraScreenRunner.currentCaptureJob = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope3, Dispatchers.getMain(), null, new AnonymousClass6(cameraScreen2, cameraScreenRunner, null), 2, null);
            }
            ViewUtilsKt.addOneShotPreDrawListenerAndDiscardFrame(cameraController.getPreviewView(), new ScrollState$$ExternalSyntheticLambda1(cameraScreenRunner, 8));
            if ((!(governmentIdState instanceof GovernmentIdState.FinalizeWebRtc) || z3) && (job = cameraScreenRunner.maxRecordingLimitJob) != null) {
                continuation = null;
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            } else {
                continuation = null;
            }
            if (z3) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope3, Dispatchers.getMain(), null, new AnonymousClass8(cameraScreen2, cameraScreenRunner, continuation), 2, null);
            }
        }
        long j3 = rendering.maxRecordingLengthMs;
        Job job3 = this.maxRecordingLimitJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        cameraScreenRunner = this;
        lifecycleCoroutineScope = lifecycleScope;
        cameraScreen = rendering;
        cameraScreenRunner.maxRecordingLimitJob = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, Dispatchers.getMain(), null, new CameraScreenRunner$setupMaxRecordingLimitJobIfNeeded$1(j3, this, rendering, null), 2, null);
        cameraController = cameraController2;
        cameraScreen2 = cameraScreen;
        lifecycleCoroutineScope2 = lifecycleCoroutineScope;
        cameraController.setOnVideoChunkRecorded(cameraScreen2.onVideoChunkRecorded);
        cameraController.setAnalyzerEnabled(cameraScreen2.enableAnalyzer);
        SystemUiControllerUtilsKt.updateSystemUiColor(viewEnvironment, context, cameraScreenRunner.statusBarColor);
        num = cameraScreenRunner.lastAutoCaptureRulesId;
        if (num != null) {
            ParsedIdSideOrNone.Side parsedIdSideOrNone2 = CameraScreenRunnerKt.toParsedIdSideOrNone(side2);
            List<AutoCaptureRule> list2 = cameraScreen2.autoCaptureRules;
            List<? extends ComposableImageAnalyzer> listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(new LightConditionAnalyzer());
            if (WhenMappings.$EnumSwitchMapping$0[cameraScreen2.designVersion.ordinal()] == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            cameraScreenRunner.governmentIdFeed.applyRules(parsedIdSideOrNone2, list2, listListOf2, z2);
            cameraScreenRunner.lastAutoCaptureRulesId = Integer.valueOf(i2);
        } else {
            ParsedIdSideOrNone.Side parsedIdSideOrNone3 = CameraScreenRunnerKt.toParsedIdSideOrNone(side2);
            List<AutoCaptureRule> list3 = cameraScreen2.autoCaptureRules;
            List<? extends ComposableImageAnalyzer> listListOf3 = CollectionsKt__CollectionsJVMKt.listOf(new LightConditionAnalyzer());
            if (WhenMappings.$EnumSwitchMapping$0[cameraScreen2.designVersion.ordinal()] == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            cameraScreenRunner.governmentIdFeed.applyRules(parsedIdSideOrNone3, list3, listListOf3, z2);
            cameraScreenRunner.lastAutoCaptureRulesId = Integer.valueOf(i2);
        }
        cameraScreenRunner.currentErrorHandler = cameraScreen2.onCameraError;
        cameraScreenRunner.permissionChangedHandler = cameraScreen2.checkPermissions;
        String str7 = cameraScreen2.message;
        String str8 = cameraScreen2.scanInstructions;
        String str9 = cameraScreen2.disclaimer;
        String str10 = cameraScreen2.title;
        String str11 = cameraScreen2.description;
        String str12 = cameraScreen2.hintText;
        manualCapture = cameraScreen2.captureButtonState;
        if (manualCapture == Screen.CameraScreen.ManualCapture.Enabled) {
            manualCapture = Screen.CameraScreen.ManualCapture.Disabled;
        }
        Screen.CameraScreen.ManualCapture manualCapture3 = manualCapture;
        IdConfig.Side side4 = cameraScreen2.captureSide;
        Screen.Overlay overlay2 = cameraScreen2.overlay;
        OverlayAssets overlayAssetsIdFrameAssetsFor2 = IdFrameHelperKt.idFrameAssetsFor(context, overlay2, side4);
        capturePage = cameraScreen2.assetConfig;
        if (capturePage != null) {
            asset = AssetConfigUtilsKt.getAsset(capturePage, cameraScreen2.idClass, side2);
        } else {
            asset = null;
        }
        cameraScreenRunner.viewController.bind(str7, str8, str9, str10, str11, str12, manualCapture3, side4, overlay2, overlayAssetsIdFrameAssetsFor2, asset, GovIdCaptureViewControllerKt.getWaitingOnWebRtcSetup(cameraScreen2), cameraScreen2.showFinalizeUi, cameraScreen2.navigationState, cameraScreen2.navBarTitle, cameraScreen2.captureTips, cameraScreen2.assetConfig, cameraScreen2.playSideTransition, cameraScreen2.back, cameraScreen2.close, new SequencesKt___SequencesKt$$ExternalSyntheticLambda7(cameraScreenRunner, 11), new Function0() { // from class: com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CameraScreenRunner.showRendering$lambda$1(this.f$0, cameraScreen2, lifecycleCoroutineScope2);
            }
        }, new ScrollNode$$ExternalSyntheticLambda2(cameraScreenRunner, 10), new ScrollNode$$ExternalSyntheticLambda3(cameraScreenRunner, 9), cameraScreen2.styles, cameraScreen2.watermarkText);
        cameraController.getPreviewView().setOnClickListener(new ModalView$$ExternalSyntheticLambda0(cameraScreenRunner, 6));
        if (cameraScreen2.autoCapturing) {
            lifecycleCoroutineScope3 = lifecycleCoroutineScope2;
        } else {
            lifecycleCoroutineScope3 = lifecycleCoroutineScope2;
        }
        ViewUtilsKt.addOneShotPreDrawListenerAndDiscardFrame(cameraController.getPreviewView(), new ScrollState$$ExternalSyntheticLambda1(cameraScreenRunner, 8));
        if (governmentIdState instanceof GovernmentIdState.FinalizeWebRtc) {
            continuation = null;
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        } else {
            continuation = null;
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (z3) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope3, Dispatchers.getMain(), null, new AnonymousClass8(cameraScreen2, cameraScreenRunner, continuation), 2, null);
        }
    }
}
