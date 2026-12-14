package com.withpersona.sdk2.inquiry.selfie.cameraScreen;

import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.MagnifierNode$$ExternalSyntheticLambda0;
import androidx.compose.foundation.MagnifierNode$$ExternalSyntheticLambda1;
import androidx.compose.material.DrawerKt$$ExternalSyntheticLambda15;
import androidx.compose.material.SnackbarHostKt$$ExternalSyntheticLambda0;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import coil3.svg.SvgDecoder$$ExternalSyntheticLambda0;
import com.amazon.eva.core.ConsumerImpl$$ExternalSyntheticLambda7;
import com.amazon.eva.core.ConsumerImpl$$ExternalSyntheticLambda9;
import com.amazon.maps.visualnav.poi.PoiManagerImpl$$ExternalSyntheticLambda11;
import com.amazon.maps.visualnav.poi.PoiManagerImpl$$ExternalSyntheticLambda20;
import com.amazon.meridian.textarea.MeridianTextArea$$ExternalSyntheticLambda5;
import com.amazon.rabbit.android.error.ErrorCode;
import com.squareup.workflow1.ui.LayoutRunner;
import com.squareup.workflow1.ui.ViewEnvironment;
import com.withpersona.sdk2.camera.CameraCaptureConfig;
import com.withpersona.sdk2.camera.CameraController;
import com.withpersona.sdk2.camera.CameraControllerKt;
import com.withpersona.sdk2.camera.CameraPreview;
import com.withpersona.sdk2.camera.CameraProperties;
import com.withpersona.sdk2.camera.CameraState;
import com.withpersona.sdk2.camera.NoActiveRecordingError;
import com.withpersona.sdk2.camera.NoOpCameraController;
import com.withpersona.sdk2.camera.NoSuitableCameraError;
import com.withpersona.sdk2.camera.RecordingInterrupted;
import com.withpersona.sdk2.camera.RecordingResult;
import com.withpersona.sdk2.camera.RecordingTooLongError;
import com.withpersona.sdk2.camera.SelfieDirectionFeed;
import com.withpersona.sdk2.camera.SelfieProcessor;
import com.withpersona.sdk2.camera.UnsupportedDevice;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.camera.camera2.Camera2UtilsKt;
import com.withpersona.sdk2.camera.camera2.CameraChoice;
import com.withpersona.sdk2.camera.camera2.CameraChoices;
import com.withpersona.sdk2.camera.camera2.CameraDirection;
import com.withpersona.sdk2.camera.feed.CameraFeedKt;
import com.withpersona.sdk2.camera.selfie.Pose;
import com.withpersona.sdk2.camera.video.VideoCaptureMethod;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.StepStyles$SelfieStepStyle;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.resources.R$string;
import com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow;
import com.withpersona.sdk2.inquiry.selfie.view.SelfieOverlayView;
import com.withpersona.sdk2.inquiry.shared.ContextUtilsKt;
import com.withpersona.sdk2.inquiry.shared.navigation.NavigationState;
import com.withpersona.sdk2.inquiry.shared.systemUiController.SystemUiController;
import com.withpersona.sdk2.inquiry.shared.systemUiController.SystemUiControllerUtilsKt;
import com.withpersona.sdk2.inquiry.shared.ui.ViewUtilsKt;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureButtonEventData;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureButtonType;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureState;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureStateEventData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.unsigned.UArraysKt___UArraysKt$$ExternalSyntheticLambda1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: CameraScreenRunner.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CameraScreenRunner implements LayoutRunner<SelfieWorkflow.Screen.CameraScreen> {
    public CameraController cameraController;
    public List<? extends CameraProperties.FacingMode> cameraFacingDirections;
    public final CameraPreview cameraPreview;
    public Job cameraStateListenerJob;
    public final Context context;
    public Function1<? super Throwable, Unit> currentErrorHandler;
    public CameraProperties.FacingMode currentFacingMode;
    public final LifecycleCoroutineScope lifecycleScope;
    public Job manualCaptureJob;
    public Job maxRecordingLimitJob;
    public Function0<Unit> permissionChangedHandler;
    public final SelfieDirectionFeed selfieDirectionFeed;
    public boolean takingManualCapture;
    public final TrackingEventsLogger trackingEventsLogger;
    public final boolean useCameraXForVideo;
    public final SelfieCaptureViewController viewController;

    /* JADX INFO: compiled from: CameraScreenRunner.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[Pose.values().length];
            try {
                iArr[Pose.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Pose.Left.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Pose.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Pose.Up.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Pose.Down.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SelfieWorkflow.Screen.CameraScreen.Overlay.values().length];
            try {
                iArr2[SelfieWorkflow.Screen.CameraScreen.Overlay.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SelfieWorkflow.Screen.CameraScreen.Overlay.FINALIZING.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SelfieWorkflow.Screen.CameraScreen.Overlay.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[SelfieWorkflow.Screen.CameraScreen.Overlay.LOOK_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[SelfieWorkflow.Screen.CameraScreen.Overlay.LOOK_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[SelfieWorkflow.Screen.CameraScreen.Overlay.LOOK_UP.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[SelfieWorkflow.Screen.CameraScreen.Overlay.LOOK_DOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[CameraProperties.FacingMode.values().length];
            try {
                iArr3[CameraProperties.FacingMode.User.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[CameraProperties.FacingMode.Environment.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[CameraProperties.FacingMode.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[VideoCaptureMethod.values().length];
            try {
                iArr4[VideoCaptureMethod.Stream.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[VideoCaptureMethod.Upload.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[VideoCaptureMethod.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$registerCameraStateListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: CameraScreenRunner.kt */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$registerCameraStateListener$1", f = "CameraScreenRunner.kt", i = {}, l = {652}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CameraController $cameraController;
        public int label;
        public final /* synthetic */ CameraScreenRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CameraController cameraController, CameraScreenRunner cameraScreenRunner, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cameraController = cameraController;
            this.this$0 = cameraScreenRunner;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$cameraController, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<CameraState> flowCompleteWhenClosed = CameraControllerKt.completeWhenClosed(this.$cameraController.getCameraState());
                final CameraScreenRunner cameraScreenRunner = this.this$0;
                FlowCollector<? super CameraState> flowCollector = new FlowCollector() { // from class: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner.registerCameraStateListener.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Function1 function1;
                        CameraState cameraState = (CameraState) obj2;
                        boolean zAreEqual = Intrinsics.areEqual(cameraState, CameraState.Error.INSTANCE);
                        CameraScreenRunner cameraScreenRunner2 = cameraScreenRunner;
                        if (zAreEqual) {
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

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$12, reason: invalid class name */
    /* JADX INFO: compiled from: CameraScreenRunner.kt */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$12", f = "CameraScreenRunner.kt", i = {}, l = {401}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass12 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CameraController $cameraController;
        public final /* synthetic */ SelfieWorkflow.Screen.CameraScreen.Mode $mode;
        public final /* synthetic */ SelfieWorkflow.Screen.CameraScreen $rendering;
        public int label;
        public final /* synthetic */ CameraScreenRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(CameraController cameraController, SelfieWorkflow.Screen.CameraScreen.Mode mode, SelfieWorkflow.Screen.CameraScreen cameraScreen, CameraScreenRunner cameraScreenRunner, Continuation continuation) {
            super(2, continuation);
            this.$cameraController = cameraController;
            this.this$0 = cameraScreenRunner;
            this.$rendering = cameraScreen;
            this.$mode = mode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            SelfieWorkflow.Screen.CameraScreen cameraScreen = this.$rendering;
            return new AnonymousClass12(this.$cameraController, this.$mode, cameraScreen, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass12) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo20840stopVideoIoAF18A;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objMo20840stopVideoIoAF18A = this.$cameraController.mo20840stopVideoIoAF18A(this);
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
            SelfieWorkflow.Screen.CameraScreen.Mode mode = this.$mode;
            SelfieWorkflow.Screen.CameraScreen cameraScreen = this.$rendering;
            CameraScreenRunner cameraScreenRunner = this.this$0;
            if (zM21545isSuccessimpl) {
                TrackingEventsLogger.logVideoStopEvent$default(cameraScreenRunner.trackingEventsLogger, "selfie", cameraScreen.videoCaptureMethod.name(), null, null, null, null, false, 124, null);
                SelfieWorkflow.Screen.CameraScreen.Mode.FinalizeLocalVideoCapture finalizeLocalVideoCapture = (SelfieWorkflow.Screen.CameraScreen.Mode.FinalizeLocalVideoCapture) mode;
                finalizeLocalVideoCapture.finalizeVideo.invoke((RecordingResult) objMo20840stopVideoIoAF18A);
                finalizeLocalVideoCapture.onAnimationComplete.invoke();
            }
            Throwable thM21541exceptionOrNullimpl = Result.m21541exceptionOrNullimpl(objMo20840stopVideoIoAF18A);
            if (thM21541exceptionOrNullimpl != null) {
                TrackingEventsLogger.logVideoErrorEvent$default(cameraScreenRunner.trackingEventsLogger, "selfie", cameraScreen.videoCaptureMethod.name(), null, ExceptionsKt__ExceptionsKt.stackTraceToString(thM21541exceptionOrNullimpl), false, 20, null);
                if (!(thM21541exceptionOrNullimpl instanceof NoActiveRecordingError)) {
                    cameraScreen.onCameraError.invoke(thM21541exceptionOrNullimpl);
                    ((SelfieWorkflow.Screen.CameraScreen.Mode.FinalizeLocalVideoCapture) mode).onAnimationComplete.invoke();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2, reason: invalid class name */
    /* JADX INFO: compiled from: CameraScreenRunner.kt */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2", f = "CameraScreenRunner.kt", i = {}, l = {201, 203}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CameraController $cameraController;
        public final /* synthetic */ SelfieWorkflow.Screen.CameraScreen.Mode $mode;
        public final /* synthetic */ SelfieWorkflow.Screen.CameraScreen $rendering;
        public int label;
        public final /* synthetic */ CameraScreenRunner this$0;

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: CameraScreenRunner.kt */
        @DebugMetadata(c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2$1", f = "CameraScreenRunner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CameraState, Continuation<? super Boolean>, Object> {
            public /* synthetic */ Object L$0;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CameraState cameraState, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(cameraState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CameraState cameraState = (CameraState) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!(cameraState instanceof CameraState.Ready));
            }
        }

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: CameraScreenRunner.kt */
        @DebugMetadata(c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2$2", f = "CameraScreenRunner.kt", i = {}, l = {204, ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06872 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ CameraController $cameraController;
            public final /* synthetic */ SelfieWorkflow.Screen.CameraScreen.Mode $mode;
            public final /* synthetic */ SelfieWorkflow.Screen.CameraScreen $rendering;
            public int label;
            public final /* synthetic */ CameraScreenRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06872(CameraController cameraController, SelfieWorkflow.Screen.CameraScreen.Mode mode, SelfieWorkflow.Screen.CameraScreen cameraScreen, CameraScreenRunner cameraScreenRunner, Continuation continuation) {
                super(2, continuation);
                this.$cameraController = cameraController;
                this.this$0 = cameraScreenRunner;
                this.$mode = mode;
                this.$rendering = cameraScreen;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C06872(this.$cameraController, this.$mode, this.$rendering, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06872) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
            
                if (r0 == r1) goto L20;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                /*
                    Method dump skipped, instruction units count: 231
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner.AnonymousClass2.C06872.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CameraController cameraController, SelfieWorkflow.Screen.CameraScreen.Mode mode, SelfieWorkflow.Screen.CameraScreen cameraScreen, CameraScreenRunner cameraScreenRunner, Continuation continuation) {
            super(2, continuation);
            this.$cameraController = cameraController;
            this.this$0 = cameraScreenRunner;
            this.$mode = mode;
            this.$rendering = cameraScreen;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$cameraController, this.$mode, this.$rendering, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r10, r2, r9) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                com.withpersona.sdk2.camera.CameraController r3 = r9.$cameraController
                r2 = 1
                r8 = 2
                if (r1 == 0) goto L20
                if (r1 == r2) goto L1c
                if (r1 != r8) goto L14
                kotlin.ResultKt.throwOnFailure(r10)
                goto L53
            L14:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1c:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L3a
            L20:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.MutableStateFlow r10 = r3.getCameraState()
                com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2$1 r1 = new com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2$1
                r4 = 0
                r1.<init>(r8, r4)
                kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.takeWhile(r10, r1)
                r9.label = r2
                java.lang.Object r10 = kotlinx.coroutines.flow.FlowKt.collect(r10, r9)
                if (r10 != r0) goto L3a
                goto L52
            L3a:
                kotlinx.coroutines.MainCoroutineDispatcher r10 = kotlinx.coroutines.Dispatchers.getMain()
                com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2$2 r2 = new com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2$2
                com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow$Screen$CameraScreen r5 = r9.$rendering
                r7 = 0
                com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow$Screen$CameraScreen$Mode r4 = r9.$mode
                com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner r6 = r9.this$0
                r2.<init>(r3, r4, r5, r6, r7)
                r9.label = r8
                java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r10, r2, r9)
                if (r9 != r0) goto L53
            L52:
                return r0
            L53:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$3, reason: invalid class name */
    /* JADX INFO: compiled from: CameraScreenRunner.kt */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$3", f = "CameraScreenRunner.kt", i = {}, l = {ErrorCode.TE_TCS_INITIATE_OTP_VERIFICATION}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CameraController $cameraController;
        public final /* synthetic */ SelfieWorkflow.Screen.CameraScreen $rendering;
        public int label;
        public final /* synthetic */ CameraScreenRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(SelfieWorkflow.Screen.CameraScreen cameraScreen, CameraController cameraController, CameraScreenRunner cameraScreenRunner, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$rendering = cameraScreen;
            this.$cameraController = cameraController;
            this.this$0 = cameraScreenRunner;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$rendering, this.$cameraController, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Duration.Companion companion = Duration.Companion;
                long duration = DurationKt.toDuration(this.$rendering.cameraCaptureConfig.videoCaptureConfig.maxDurationMs, DurationUnit.MILLISECONDS);
                this.label = 1;
                if (DelayKt.m22874delayVtjQ1oo(duration, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.$cameraController.getCameraState().getValue() instanceof CameraState.Closed) {
                return Unit.INSTANCE;
            }
            CameraScreenRunner cameraScreenRunner = this.this$0;
            TrackingEventsLogger.logSelfieCaptureStateEvent$default(cameraScreenRunner.trackingEventsLogger, new SelfieCaptureStateEventData(SelfieCaptureState.RECORDING_TIMED_OUT, null, null, null, null, 24, null), false, 2, null);
            Function1 function1 = cameraScreenRunner.currentErrorHandler;
            if (function1 != null) {
                function1.invoke(new RecordingTooLongError());
            }
            return Unit.INSTANCE;
        }
    }

    public CameraScreenRunner(Context context, SelfieCaptureViewController viewController, CameraPreview cameraPreview, SelfieDirectionFeed selfieDirectionFeed, TrackingEventsLogger trackingEventsLogger, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        Intrinsics.checkNotNullParameter(cameraPreview, "cameraPreview");
        Intrinsics.checkNotNullParameter(selfieDirectionFeed, "selfieDirectionFeed");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.context = context;
        this.viewController = viewController;
        this.cameraPreview = cameraPreview;
        this.selfieDirectionFeed = selfieDirectionFeed;
        this.trackingEventsLogger = trackingEventsLogger;
        this.useCameraXForVideo = z2;
        this.lifecycleScope = LifecycleOwnerKt.getLifecycleScope(ContextUtilsKt.requireLifecycleOwner(context));
        viewController.onViewCreated();
    }

    public static final CameraPreview.CameraDirection access$toCameraXDirection(CameraScreenRunner cameraScreenRunner, CameraProperties.FacingMode facingMode) {
        cameraScreenRunner.getClass();
        int i2 = WhenMappings.$EnumSwitchMapping$2[facingMode.ordinal()];
        if (i2 == 1) {
            return CameraPreview.CameraDirection.FRONT;
        }
        if (i2 == 2) {
            return CameraPreview.CameraDirection.BACK;
        }
        if (i2 == 3) {
            return CameraPreview.CameraDirection.EXTERNAL;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$10(CameraScreenRunner cameraScreenRunner, SelfieWorkflow.Screen.CameraScreen cameraScreen, CameraController cameraController, SelfieWorkflow.Screen.CameraScreen.Mode mode) {
        showRendering$takePhoto(cameraScreenRunner, cameraScreen, cameraController, mode);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$11(SelfieWorkflow.Screen.CameraScreen.Mode mode) {
        ((SelfieWorkflow.Screen.CameraScreen.Mode.ManualCaptureWithCountDown) mode).onCaptureClicked.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showRendering$lambda$12(CameraScreenRunner cameraScreenRunner, SelfieWorkflow.Screen.CameraScreen cameraScreen, List list, int i2) {
        TrackingEventsLogger.logSelfieCaptureButtonClickedEvent$default(cameraScreenRunner.trackingEventsLogger, new SelfieCaptureButtonEventData(SelfieCaptureButtonType.SWITCH_CAMERA, null, 2, 0 == true ? 1 : 0), false, 2, null);
        cameraScreen.onCameraFacingModeSelected.invoke((CameraProperties.FacingMode) list.get(i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showRendering$lambda$13(SelfieWorkflow.Screen.CameraScreen cameraScreen, CameraScreenRunner cameraScreenRunner) {
        boolean z2 = !cameraScreen.isFlashEnabled;
        TrackingEventsLogger.logSelfieCaptureButtonClickedEvent$default(cameraScreenRunner.trackingEventsLogger, new SelfieCaptureButtonEventData(SelfieCaptureButtonType.FLASH, null, 2, 0 == true ? 1 : 0), false, 2, null);
        cameraScreen.onFlashSet.invoke(Boolean.valueOf(z2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$14(SelfieWorkflow.Screen.CameraScreen cameraScreen) {
        cameraScreen.onBack.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$15(SelfieWorkflow.Screen.CameraScreen cameraScreen) {
        cameraScreen.onCancel.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showRendering$lambda$16(CameraScreenRunner cameraScreenRunner, Ref$ObjectRef ref$ObjectRef) {
        TrackingEventsLogger.logSelfieCaptureButtonClickedEvent$default(cameraScreenRunner.trackingEventsLogger, new SelfieCaptureButtonEventData(SelfieCaptureButtonType.SHUTTER, null, 2, 0 == true ? 1 : 0), false, 2, null);
        Function0 function0 = (Function0) ref$ObjectRef.element;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$17(CameraScreenRunner cameraScreenRunner, CameraController cameraController) {
        CameraFeedKt.updateViewfinderRect(cameraScreenRunner.selfieDirectionFeed, cameraController, cameraScreenRunner.viewController.getPointOfInterestView$1());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$4(SelfieWorkflow.Screen.CameraScreen.Mode mode) {
        ((SelfieWorkflow.Screen.CameraScreen.Mode.PlayPoseHint) mode).poseHintComplete.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$5(SelfieWorkflow.Screen.CameraScreen.Mode mode) {
        ((SelfieWorkflow.Screen.CameraScreen.Mode.PlayPoseHint) mode).poseHintComplete.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$6(SelfieWorkflow.Screen.CameraScreen.Mode mode) {
        ((SelfieWorkflow.Screen.CameraScreen.Mode.PlayPoseHint) mode).poseHintComplete.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$7(SelfieWorkflow.Screen.CameraScreen.Mode mode) {
        ((SelfieWorkflow.Screen.CameraScreen.Mode.PlayPoseHint) mode).poseHintComplete.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$8(SelfieWorkflow.Screen.CameraScreen.Mode mode) {
        ((SelfieWorkflow.Screen.CameraScreen.Mode.PlayPoseHint) mode).poseHintComplete.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$9(SelfieWorkflow.Screen.CameraScreen.Mode mode) {
        ((SelfieWorkflow.Screen.CameraScreen.Mode.Transition) mode).onComplete.invoke();
        return Unit.INSTANCE;
    }

    private static final void showRendering$takePhoto(CameraScreenRunner cameraScreenRunner, SelfieWorkflow.Screen.CameraScreen cameraScreen, CameraController cameraController, SelfieWorkflow.Screen.CameraScreen.Mode mode) {
        if (cameraScreenRunner.takingManualCapture) {
            return;
        }
        Job job = cameraScreenRunner.manualCaptureJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        cameraScreenRunner.manualCaptureJob = BuildersKt__Builders_commonKt.launch$default(cameraScreenRunner.lifecycleScope, Dispatchers.getMain(), null, new CameraScreenRunner$showRendering$takePhoto$1(cameraController, mode, cameraScreen, cameraScreenRunner, null), 2, null);
    }

    public final void registerCameraStateListener(CameraController cameraController) {
        Job job = this.cameraStateListenerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.cameraStateListenerJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ContextUtilsKt.requireLifecycleOwner(this.context)), null, null, new AnonymousClass1(cameraController, this, null), 3, null);
    }

    public final void setFlash(boolean z2) {
        Window window;
        Window window2;
        CameraController cameraController = this.cameraController;
        if (cameraController == null) {
            return;
        }
        CameraProperties.FacingMode facingMode = cameraController.getCameraProperties().facingMode;
        Context context = this.context;
        SelfieCaptureViewController selfieCaptureViewController = this.viewController;
        if (z2) {
            if (facingMode != CameraProperties.FacingMode.User) {
                cameraController.enableTorch(true);
                return;
            }
            selfieCaptureViewController.showFlashView();
            AppCompatActivity activity = ContextUtilsKt.getActivity(context);
            if (activity == null || (window2 = activity.getWindow()) == null) {
                return;
            }
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.screenBrightness = 1.0f;
            window2.setAttributes(attributes);
            return;
        }
        if (facingMode != CameraProperties.FacingMode.User) {
            cameraController.enableTorch(false);
            return;
        }
        selfieCaptureViewController.hideFlashView();
        AppCompatActivity activity2 = ContextUtilsKt.getActivity(context);
        if (activity2 == null || (window = activity2.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes2 = window.getAttributes();
        attributes2.screenBrightness = -1.0f;
        window.setAttributes(attributes2);
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0343  */
    /* JADX WARN: Code duplicated, block: B:159:0x0346  */
    /* JADX WARN: Code duplicated, block: B:167:0x0359  */
    /* JADX WARN: Code duplicated, block: B:170:0x036a  */
    /* JADX WARN: Code duplicated, block: B:172:0x037a  */
    /* JADX WARN: Code duplicated, block: B:174:0x037d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0380  */
    /* JADX WARN: Code duplicated, block: B:178:0x038a  */
    /* JADX WARN: Code duplicated, block: B:180:0x0390  */
    /* JADX WARN: Code duplicated, block: B:181:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:182:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:196:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:200:0x0403 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:204:0x040c  */
    /* JADX WARN: Code duplicated, block: B:207:0x0414  */
    /* JADX WARN: Code duplicated, block: B:208:0x041b  */
    /* JADX WARN: Code duplicated, block: B:211:0x042c  */
    /* JADX WARN: Code duplicated, block: B:213:0x0432  */
    /* JADX WARN: Code duplicated, block: B:215:0x0437  */
    /* JADX WARN: Code duplicated, block: B:216:0x043a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x043c  */
    /* JADX WARN: Code duplicated, block: B:218:0x043f  */
    /* JADX WARN: Code duplicated, block: B:219:0x0442 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x0444  */
    /* JADX WARN: Code duplicated, block: B:221:0x0447  */
    /* JADX WARN: Code duplicated, block: B:222:0x044a  */
    /* JADX WARN: Code duplicated, block: B:223:0x044d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0450  */
    /* JADX WARN: Code duplicated, block: B:27:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    /* JADX WARN: Code duplicated, block: B:32:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v109, types: [com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$$ExternalSyntheticLambda12] */
    /* JADX WARN: Type inference failed for: r0v52, types: [T, com.amazon.maps.visualnav.poi.PoiManagerImpl$$ExternalSyntheticLambda11] */
    /* JADX WARN: Type inference failed for: r0v54, types: [T, com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$$ExternalSyntheticLambda10] */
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
    public final void showRendering(final SelfieWorkflow.Screen.CameraScreen rendering, SystemUiController systemUiController) {
        Camera2PreviewView camera2PreviewView;
        VideoCaptureMethod videoCaptureMethod;
        int i2;
        int i3;
        CameraDirection cameraDirection;
        CameraChoices bestCameraChoices;
        CameraController cameraControllerCreate;
        boolean z2;
        int i4;
        SelfieProcessor.TargetPose pose;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        final int iIndexOf;
        String str;
        boolean z9;
        boolean z10;
        SelfieWorkflow.Screen.CameraScreen.Mode mode;
        boolean z11;
        TextBasedComponentStyle navBarTitleStyleValue;
        SelfieOverlayView.State state;
        int i5;
        String string;
        Function1<? super Throwable, Unit> function1;
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Function1<Throwable, Unit> function2 = rendering.onCameraError;
        CameraCaptureConfig cameraCaptureConfig = rendering.cameraCaptureConfig;
        final SelfieWorkflow.Screen.CameraScreen.Mode mode2 = rendering.mode;
        CameraProperties.FacingMode facingMode = rendering.facingMode;
        this.currentErrorHandler = function2;
        this.permissionChangedHandler = rendering.onPermissionChanged;
        StepStyles$SelfieStepStyle stepStyles$SelfieStepStyle = rendering.styles;
        SelfieCaptureViewController selfieCaptureViewController = this.viewController;
        if (stepStyles$SelfieStepStyle != null) {
            selfieCaptureViewController.applyStyles(stepStyles$SelfieStepStyle, systemUiController);
            Unit unit = Unit.INSTANCE;
        }
        if (rendering.requestingPermissions) {
            return;
        }
        List list = this.cameraFacingDirections;
        Context context = this.context;
        if (list == null) {
            List<CameraChoice> allCameraChoices = Camera2UtilsKt.getAllCameraChoices(context, cameraCaptureConfig);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allCameraChoices, 10));
            Iterator<T> it = allCameraChoices.iterator();
            while (it.hasNext()) {
                arrayList.add(((CameraChoice) it.next()).facingMode);
            }
            List listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
            if (listDistinct.isEmpty()) {
                listDistinct = CollectionsKt__CollectionsJVMKt.listOf(facingMode);
            }
            list = listDistinct;
            this.cameraFacingDirections = list;
        }
        final List<? extends CameraProperties.FacingMode> list2 = list;
        CameraController cameraControllerCreate2 = this.cameraController;
        if (cameraControllerCreate2 == null) {
            camera2PreviewView = selfieCaptureViewController.getCamera2PreviewView();
            videoCaptureMethod = rendering.videoCaptureMethod;
            i2 = WhenMappings.$EnumSwitchMapping$3[videoCaptureMethod.ordinal()];
            if (i2 == 1) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                i3 = WhenMappings.$EnumSwitchMapping$2[facingMode.ordinal()];
                if (i3 != 1) {
                    cameraDirection = CameraDirection.FRONT;
                } else if (i3 != 2) {
                    cameraDirection = CameraDirection.BACK;
                } else {
                    if (i3 == 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    cameraDirection = CameraDirection.EXTERNAL;
                }
                bestCameraChoices = Camera2UtilsKt.getBestCameraChoices(applicationContext, cameraDirection, cameraCaptureConfig);
                if (bestCameraChoices == null) {
                    rendering.onCameraError.invoke(new NoSuitableCameraError());
                    cameraControllerCreate = new NoOpCameraController(camera2PreviewView);
                } else {
                    cameraControllerCreate = rendering.camera2ControllerFactory.create(bestCameraChoices, camera2PreviewView, this.selfieDirectionFeed, VideoCaptureMethod.valueOf(videoCaptureMethod.toString()), rendering.webRtcManager, rendering.isAudioRequired, rendering.cameraCaptureConfig);
                }
                cameraControllerCreate2 = cameraControllerCreate;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!this.useCameraXForVideo) {
                    Context applicationContext2 = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    i3 = WhenMappings.$EnumSwitchMapping$2[facingMode.ordinal()];
                    if (i3 != 1) {
                        cameraDirection = CameraDirection.FRONT;
                    } else if (i3 != 2) {
                        cameraDirection = CameraDirection.BACK;
                    } else {
                        if (i3 == 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        cameraDirection = CameraDirection.EXTERNAL;
                    }
                    bestCameraChoices = Camera2UtilsKt.getBestCameraChoices(applicationContext2, cameraDirection, cameraCaptureConfig);
                    if (bestCameraChoices == null) {
                        rendering.onCameraError.invoke(new NoSuitableCameraError());
                        cameraControllerCreate = new NoOpCameraController(camera2PreviewView);
                    } else {
                        cameraControllerCreate = rendering.camera2ControllerFactory.create(bestCameraChoices, camera2PreviewView, this.selfieDirectionFeed, VideoCaptureMethod.valueOf(videoCaptureMethod.toString()), rendering.webRtcManager, rendering.isAudioRequired, rendering.cameraCaptureConfig);
                    }
                    cameraControllerCreate2 = cameraControllerCreate;
                }
                if (videoCaptureMethod == VideoCaptureMethod.Upload) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                cameraControllerCreate2 = rendering.cameraXControllerFactory.create(this.cameraPreview, selfieCaptureViewController.getCameraXPreviewView(), new CameraScreenRunner$buildCameraXController$1(this, rendering, z2), rendering.isAudioRequired);
            }
            ContextUtilsKt.requireLifecycleOwner(context).getLifecycle().addObserver(new CameraScreenRunner$getOrCreateCameraController$2(this, cameraControllerCreate2));
            registerCameraStateListener(cameraControllerCreate2);
            cameraControllerCreate2.prepare();
            this.cameraController = cameraControllerCreate2;
            this.currentFacingMode = facingMode;
        } else if (this.currentFacingMode == facingMode) {
            cameraControllerCreate2.prepare();
        } else {
            cameraControllerCreate2.destroy();
            camera2PreviewView = selfieCaptureViewController.getCamera2PreviewView();
            videoCaptureMethod = rendering.videoCaptureMethod;
            i2 = WhenMappings.$EnumSwitchMapping$3[videoCaptureMethod.ordinal()];
            if (i2 == 1) {
                Context applicationContext3 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                i3 = WhenMappings.$EnumSwitchMapping$2[facingMode.ordinal()];
                if (i3 != 1) {
                    cameraDirection = CameraDirection.FRONT;
                } else if (i3 != 2) {
                    cameraDirection = CameraDirection.BACK;
                } else {
                    if (i3 == 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    cameraDirection = CameraDirection.EXTERNAL;
                }
                bestCameraChoices = Camera2UtilsKt.getBestCameraChoices(applicationContext3, cameraDirection, cameraCaptureConfig);
                if (bestCameraChoices == null) {
                    rendering.onCameraError.invoke(new NoSuitableCameraError());
                    cameraControllerCreate = new NoOpCameraController(camera2PreviewView);
                } else {
                    cameraControllerCreate = rendering.camera2ControllerFactory.create(bestCameraChoices, camera2PreviewView, this.selfieDirectionFeed, VideoCaptureMethod.valueOf(videoCaptureMethod.toString()), rendering.webRtcManager, rendering.isAudioRequired, rendering.cameraCaptureConfig);
                }
                cameraControllerCreate2 = cameraControllerCreate;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!this.useCameraXForVideo) {
                    Context applicationContext4 = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
                    i3 = WhenMappings.$EnumSwitchMapping$2[facingMode.ordinal()];
                    if (i3 != 1) {
                        cameraDirection = CameraDirection.FRONT;
                    } else if (i3 != 2) {
                        cameraDirection = CameraDirection.BACK;
                    } else {
                        if (i3 == 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        cameraDirection = CameraDirection.EXTERNAL;
                    }
                    bestCameraChoices = Camera2UtilsKt.getBestCameraChoices(applicationContext4, cameraDirection, cameraCaptureConfig);
                    if (bestCameraChoices == null) {
                        rendering.onCameraError.invoke(new NoSuitableCameraError());
                        cameraControllerCreate = new NoOpCameraController(camera2PreviewView);
                    } else {
                        cameraControllerCreate = rendering.camera2ControllerFactory.create(bestCameraChoices, camera2PreviewView, this.selfieDirectionFeed, VideoCaptureMethod.valueOf(videoCaptureMethod.toString()), rendering.webRtcManager, rendering.isAudioRequired, rendering.cameraCaptureConfig);
                    }
                    cameraControllerCreate2 = cameraControllerCreate;
                }
                if (videoCaptureMethod == VideoCaptureMethod.Upload) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                cameraControllerCreate2 = rendering.cameraXControllerFactory.create(this.cameraPreview, selfieCaptureViewController.getCameraXPreviewView(), new CameraScreenRunner$buildCameraXController$1(this, rendering, z2), rendering.isAudioRequired);
            }
            ContextUtilsKt.requireLifecycleOwner(context).getLifecycle().addObserver(new CameraScreenRunner$getOrCreateCameraController$2(this, cameraControllerCreate2));
            registerCameraStateListener(cameraControllerCreate2);
            cameraControllerCreate2.prepare();
            this.cameraController = cameraControllerCreate2;
            this.currentFacingMode = facingMode;
        }
        final CameraController cameraController = cameraControllerCreate2;
        if (!rendering.recordingLocallyRequired || cameraController.isRecordingLocally() || (function1 = this.currentErrorHandler) == null) {
            i4 = 0;
        } else {
            i4 = 0;
            function1.invoke(new RecordingInterrupted(false));
            Unit unit2 = Unit.INSTANCE;
        }
        cameraController.getPreviewView().setVisibility(i4);
        cameraController.setOnVideoChunkRecorded(rendering.onVideoChunkRecorded);
        double d2 = selfieCaptureViewController.getSelfieProcessorConfig(rendering.requireStrictSelfieCapture).minFaceRatio;
        boolean z12 = rendering.isAutoFlashOnManualCaptureEnabled;
        SelfieDirectionFeed selfieDirectionFeed = this.selfieDirectionFeed;
        SelfieProcessor selfieProcessor = selfieDirectionFeed.selfieProcessor;
        selfieProcessor.minFaceRatio = d2;
        selfieProcessor.maxFaceRatio = 0.8d;
        selfieProcessor.analyzeLightConditions = z12;
        Pose pose2 = rendering.pose;
        int i6 = pose2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[pose2.ordinal()];
        if (i6 == -1) {
            pose = SelfieProcessor.TargetPose.None;
        } else if (i6 == 1) {
            pose = SelfieProcessor.TargetPose.Center;
        } else if (i6 == 2) {
            pose = SelfieProcessor.TargetPose.Left;
        } else if (i6 == 3) {
            pose = SelfieProcessor.TargetPose.Right;
        } else if (i6 == 4) {
            pose = SelfieProcessor.TargetPose.Up;
        } else {
            if (i6 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            pose = SelfieProcessor.TargetPose.Down;
        }
        selfieDirectionFeed.getClass();
        Intrinsics.checkNotNullParameter(pose, "pose");
        SelfieProcessor selfieProcessor2 = selfieDirectionFeed.selfieProcessor;
        selfieProcessor2.getClass();
        Intrinsics.checkNotNullParameter(pose, "pose");
        selfieProcessor2.targetPose = pose;
        if (!this.takingManualCapture) {
            setFlash(rendering.isFlashOn);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        boolean z13 = mode2 instanceof SelfieWorkflow.Screen.CameraScreen.Mode.PreviewUnavailable;
        int i7 = 8;
        if (!z13) {
            if (mode2 instanceof SelfieWorkflow.Screen.CameraScreen.Mode.WaitingOnWebRtcSetup) {
                Job job = this.maxRecordingLimitJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    Unit unit3 = Unit.INSTANCE;
                }
                this.maxRecordingLimitJob = BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, Dispatchers.getIO(), null, new AnonymousClass3(rendering, cameraController, this, null), 2, null);
                Unit unit4 = Unit.INSTANCE;
            } else {
                int i8 = 11;
                int i9 = 12;
                if (mode2 instanceof SelfieWorkflow.Screen.CameraScreen.Mode.PlayPoseHint) {
                    SelfieWorkflow.Screen.CameraScreen.Mode.PlayPoseHint playPoseHint = (SelfieWorkflow.Screen.CameraScreen.Mode.PlayPoseHint) mode2;
                    switch (WhenMappings.$EnumSwitchMapping$1[playPoseHint.overlay.ordinal()]) {
                        case 1:
                        case 2:
                            playPoseHint.poseHintComplete.invoke();
                            Unit unit5 = Unit.INSTANCE;
                            break;
                        case 3:
                            selfieCaptureViewController.playLookFrontHint(new MeridianTextArea$$ExternalSyntheticLambda5(mode2, i7));
                            Unit unit6 = Unit.INSTANCE;
                            break;
                        case 4:
                            selfieCaptureViewController.playLookLeftHint(new ConsumerImpl$$ExternalSyntheticLambda9(mode2, i8));
                            Unit unit7 = Unit.INSTANCE;
                            break;
                        case 5:
                            selfieCaptureViewController.playLookRightHint(new UArraysKt___UArraysKt$$ExternalSyntheticLambda1(mode2, 9));
                            Unit unit8 = Unit.INSTANCE;
                            break;
                        case 6:
                            selfieCaptureViewController.playLookUpHint(new SvgDecoder$$ExternalSyntheticLambda0(mode2, i9));
                            Unit unit9 = Unit.INSTANCE;
                            break;
                        case 7:
                            selfieCaptureViewController.playLookDownHint(new PoiManagerImpl$$ExternalSyntheticLambda20(mode2, 13));
                            Unit unit10 = Unit.INSTANCE;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    if (mode2 instanceof SelfieWorkflow.Screen.CameraScreen.Mode.CountDown) {
                        selfieCaptureViewController.playCountdownAnimation(((SelfieWorkflow.Screen.CameraScreen.Mode.CountDown) mode2).countDown);
                        Unit unit11 = Unit.INSTANCE;
                    } else {
                        if (mode2 instanceof SelfieWorkflow.Screen.CameraScreen.Mode.Transition) {
                            SelfieWorkflow.Screen.CameraScreen.Mode.Transition transition = (SelfieWorkflow.Screen.CameraScreen.Mode.Transition) mode2;
                            if (transition.imageCaptured) {
                                selfieCaptureViewController.playCaptureAnimation(rendering.message, rendering.description, new SnackbarHostKt$$ExternalSyntheticLambda0(mode2, i8));
                            } else {
                                transition.onComplete.invoke();
                            }
                            Unit unit12 = Unit.INSTANCE;
                            z3 = true;
                            z4 = false;
                        } else if (mode2 instanceof SelfieWorkflow.Screen.CameraScreen.Mode.AcquireNextPose) {
                            Unit unit13 = Unit.INSTANCE;
                            z3 = true;
                            z4 = true;
                        } else {
                            if (mode2 instanceof SelfieWorkflow.Screen.CameraScreen.Mode.ManualCapture) {
                                ref$ObjectRef.element = new Function0() { // from class: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CameraScreenRunner.showRendering$lambda$10(this.f$0, rendering, cameraController, mode2);
                                    }
                                };
                                if (((SelfieWorkflow.Screen.CameraScreen.Mode.ManualCapture) mode2).forceCapture) {
                                    showRendering$takePhoto(this, rendering, cameraController, mode2);
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                if (this.takingManualCapture) {
                                    z3 = false;
                                }
                                Unit unit14 = Unit.INSTANCE;
                                z4 = false;
                                z5 = false;
                            } else if (mode2 instanceof SelfieWorkflow.Screen.CameraScreen.Mode.ManualCaptureWithCountDown) {
                                ref$ObjectRef.element = new PoiManagerImpl$$ExternalSyntheticLambda11(mode2, i9);
                                Unit unit15 = Unit.INSTANCE;
                            } else if (mode2 instanceof SelfieWorkflow.Screen.CameraScreen.Mode.AutoCapture) {
                                Unit unit16 = Unit.INSTANCE;
                            } else {
                                if (!(mode2 instanceof SelfieWorkflow.Screen.CameraScreen.Mode.FinalizeLocalVideoCapture)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                Job job2 = this.maxRecordingLimitJob;
                                if (job2 != null) {
                                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                                    Unit unit17 = Unit.INSTANCE;
                                }
                                SelfieWorkflow.Screen.CameraScreen.Mode.FinalizeLocalVideoCapture finalizeLocalVideoCapture = (SelfieWorkflow.Screen.CameraScreen.Mode.FinalizeLocalVideoCapture) mode2;
                                if (finalizeLocalVideoCapture.startFinalize && !finalizeLocalVideoCapture.isFinalizeComplete) {
                                    BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, Dispatchers.getMain(), null, new AnonymousClass12(cameraController, mode2, rendering, this, null), 2, null);
                                }
                                Unit unit18 = Unit.INSTANCE;
                                z3 = true;
                                z4 = true;
                                z5 = true;
                            }
                            z6 = true;
                        }
                        z5 = false;
                        z6 = false;
                    }
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    z6 = true;
                }
                z3 = true;
                z4 = false;
                z5 = false;
                z6 = true;
            }
            if (facingMode == CameraProperties.FacingMode.User) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z4 && list2.size() >= 2 && rendering.allowSwitchCamera) {
                z8 = true;
            } else {
                z8 = false;
            }
            iIndexOf = (list2.indexOf(facingMode) + 1) % list2.size();
            if (z8) {
                i5 = WhenMappings.$EnumSwitchMapping$2[list2.get(iIndexOf).ordinal()];
                if (i5 != 1) {
                    string = context.getString(R$string.pi2_switch_to_next_camera_with_label, context.getString(R$string.pi2_camera_label_front));
                } else if (i5 != 2) {
                    string = context.getString(R$string.pi2_switch_to_next_camera_with_label, context.getString(R$string.pi2_camera_label_back));
                } else {
                    if (i5 == 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    string = context.getString(R$string.pi2_switch_to_next_camera_without_label);
                }
                str = string;
            } else {
                str = null;
            }
            String str2 = rendering.title;
            String str3 = rendering.autoCaptureText;
            String str4 = rendering.realTimeHint;
            String str5 = rendering.message;
            String str6 = rendering.description;
            String str7 = rendering.captureSuccessText;
            String str8 = rendering.disclaimerText;
            boolean z14 = z3;
            boolean z15 = rendering.isAutoCaptureOn;
            boolean z16 = rendering.isFlashEnabled;
            z9 = mode2 instanceof SelfieWorkflow.Screen.CameraScreen.Mode.WaitingOnWebRtcSetup;
            if (z9 && !z13) {
                z10 = z9;
                T value = cameraController.getCameraState().getValue();
                mode = mode2;
                CameraState.Ready ready = value instanceof CameraState.Ready ? (CameraState.Ready) value : null;
                boolean z17 = (ready == null || ready.firstFrameReceived) ? false : true;
                boolean z18 = !z4;
                if (z6 || !z14 || ref$ObjectRef.element == 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                NavigationState navigationState = rendering.navigationState;
                String str9 = rendering.navBarTitle;
                if (stepStyles$SelfieStepStyle != null) {
                    navBarTitleStyleValue = stepStyles$SelfieStepStyle.getNavBarTitleStyleValue();
                } else {
                    navBarTitleStyleValue = null;
                }
                switch (WhenMappings.$EnumSwitchMapping$1[mode.getOverlay().ordinal()]) {
                    case 1:
                        state = SelfieOverlayView.State.None;
                        break;
                    case 2:
                        state = SelfieOverlayView.State.Finalizing;
                        break;
                    case 3:
                        state = SelfieOverlayView.State.Center;
                        break;
                    case 4:
                        if (!z7) {
                            state = SelfieOverlayView.State.Right;
                        } else {
                            state = SelfieOverlayView.State.Left;
                        }
                        break;
                    case 5:
                        if (!z7) {
                            state = SelfieOverlayView.State.Left;
                        } else {
                            state = SelfieOverlayView.State.Right;
                        }
                        break;
                    case 6:
                        state = SelfieOverlayView.State.Up;
                        break;
                    case 7:
                        state = SelfieOverlayView.State.Down;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                selfieCaptureViewController.bind(str2, str3, str4, str5, str6, str7, str8, z15, z16, z7, z10, z17, z5, str, z8, z6, z18, z6, z18, z11, navigationState, str9, navBarTitleStyleValue, state, rendering.poseScore, rendering.brightnessInfo, rendering.watermarkText, rendering.styles, new Function0() { // from class: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CameraScreenRunner.showRendering$lambda$12(this.f$0, rendering, list2, iIndexOf);
                    }
                }, new DrawerKt$$ExternalSyntheticLambda15(6, rendering, this), new MagnifierNode$$ExternalSyntheticLambda0(rendering, 14), new MagnifierNode$$ExternalSyntheticLambda1(rendering, 8), new ConsumerImpl$$ExternalSyntheticLambda7(2, this, ref$ObjectRef));
                ViewUtilsKt.addOneShotPreDrawListenerAndDiscardFrame(cameraController.getPreviewView(), new CameraScreenRunner$$ExternalSyntheticLambda4(0, this, cameraController));
            }
            z10 = z9;
            mode = mode2;
            boolean z19 = !z4;
            if (z6) {
                z11 = false;
            } else {
                z11 = false;
            }
            NavigationState navigationState2 = rendering.navigationState;
            String str10 = rendering.navBarTitle;
            if (stepStyles$SelfieStepStyle != null) {
                navBarTitleStyleValue = stepStyles$SelfieStepStyle.getNavBarTitleStyleValue();
            } else {
                navBarTitleStyleValue = null;
            }
            switch (WhenMappings.$EnumSwitchMapping$1[mode.getOverlay().ordinal()]) {
                case 1:
                    state = SelfieOverlayView.State.None;
                    break;
                case 2:
                    state = SelfieOverlayView.State.Finalizing;
                    break;
                case 3:
                    state = SelfieOverlayView.State.Center;
                    break;
                case 4:
                    if (!z7) {
                        state = SelfieOverlayView.State.Right;
                    } else {
                        state = SelfieOverlayView.State.Left;
                    }
                    break;
                case 5:
                    if (!z7) {
                        state = SelfieOverlayView.State.Left;
                    } else {
                        state = SelfieOverlayView.State.Right;
                    }
                    break;
                case 6:
                    state = SelfieOverlayView.State.Up;
                    break;
                case 7:
                    state = SelfieOverlayView.State.Down;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            selfieCaptureViewController.bind(str2, str3, str4, str5, str6, str7, str8, z15, z16, z7, z10, z17, z5, str, z8, z6, z19, z6, z19, z11, navigationState2, str10, navBarTitleStyleValue, state, rendering.poseScore, rendering.brightnessInfo, rendering.watermarkText, rendering.styles, new Function0() { // from class: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CameraScreenRunner.showRendering$lambda$12(this.f$0, rendering, list2, iIndexOf);
                }
            }, new DrawerKt$$ExternalSyntheticLambda15(6, rendering, this), new MagnifierNode$$ExternalSyntheticLambda0(rendering, 14), new MagnifierNode$$ExternalSyntheticLambda1(rendering, 8), new ConsumerImpl$$ExternalSyntheticLambda7(2, this, ref$ObjectRef));
            ViewUtilsKt.addOneShotPreDrawListenerAndDiscardFrame(cameraController.getPreviewView(), new CameraScreenRunner$$ExternalSyntheticLambda4(0, this, cameraController));
        }
        BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, Dispatchers.getDefault(), null, new AnonymousClass2(cameraController, mode2, rendering, this, null), 2, null);
        z3 = true;
        z4 = true;
        z6 = true;
        z5 = false;
        if (facingMode == CameraProperties.FacingMode.User) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z4) {
            z8 = false;
        } else {
            z8 = false;
        }
        iIndexOf = (list2.indexOf(facingMode) + 1) % list2.size();
        if (z8) {
            i5 = WhenMappings.$EnumSwitchMapping$2[list2.get(iIndexOf).ordinal()];
            if (i5 != 1) {
                string = context.getString(R$string.pi2_switch_to_next_camera_with_label, context.getString(R$string.pi2_camera_label_front));
            } else if (i5 != 2) {
                string = context.getString(R$string.pi2_switch_to_next_camera_with_label, context.getString(R$string.pi2_camera_label_back));
            } else {
                if (i5 == 3) {
                    throw new NoWhenBranchMatchedException();
                }
                string = context.getString(R$string.pi2_switch_to_next_camera_without_label);
            }
            str = string;
        } else {
            str = null;
        }
        String str11 = rendering.title;
        String str12 = rendering.autoCaptureText;
        String str13 = rendering.realTimeHint;
        String str14 = rendering.message;
        String str15 = rendering.description;
        String str16 = rendering.captureSuccessText;
        String str17 = rendering.disclaimerText;
        boolean z110 = z3;
        boolean z111 = rendering.isAutoCaptureOn;
        boolean z112 = rendering.isFlashEnabled;
        z9 = mode2 instanceof SelfieWorkflow.Screen.CameraScreen.Mode.WaitingOnWebRtcSetup;
        if (z9) {
            z10 = z9;
            mode = mode2;
        } else {
            z10 = z9;
            mode = mode2;
        }
        boolean z113 = !z4;
        if (z6) {
            z11 = false;
        } else {
            z11 = false;
        }
        NavigationState navigationState3 = rendering.navigationState;
        String str18 = rendering.navBarTitle;
        if (stepStyles$SelfieStepStyle != null) {
            navBarTitleStyleValue = stepStyles$SelfieStepStyle.getNavBarTitleStyleValue();
        } else {
            navBarTitleStyleValue = null;
        }
        switch (WhenMappings.$EnumSwitchMapping$1[mode.getOverlay().ordinal()]) {
            case 1:
                state = SelfieOverlayView.State.None;
                break;
            case 2:
                state = SelfieOverlayView.State.Finalizing;
                break;
            case 3:
                state = SelfieOverlayView.State.Center;
                break;
            case 4:
                if (!z7) {
                    state = SelfieOverlayView.State.Right;
                } else {
                    state = SelfieOverlayView.State.Left;
                }
                break;
            case 5:
                if (!z7) {
                    state = SelfieOverlayView.State.Left;
                } else {
                    state = SelfieOverlayView.State.Right;
                }
                break;
            case 6:
                state = SelfieOverlayView.State.Up;
                break;
            case 7:
                state = SelfieOverlayView.State.Down;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        selfieCaptureViewController.bind(str11, str12, str13, str14, str15, str16, str17, z111, z112, z7, z10, z17, z5, str, z8, z6, z113, z6, z113, z11, navigationState3, str18, navBarTitleStyleValue, state, rendering.poseScore, rendering.brightnessInfo, rendering.watermarkText, rendering.styles, new Function0() { // from class: com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CameraScreenRunner.showRendering$lambda$12(this.f$0, rendering, list2, iIndexOf);
            }
        }, new DrawerKt$$ExternalSyntheticLambda15(6, rendering, this), new MagnifierNode$$ExternalSyntheticLambda0(rendering, 14), new MagnifierNode$$ExternalSyntheticLambda1(rendering, 8), new ConsumerImpl$$ExternalSyntheticLambda7(2, this, ref$ObjectRef));
        ViewUtilsKt.addOneShotPreDrawListenerAndDiscardFrame(cameraController.getPreviewView(), new CameraScreenRunner$$ExternalSyntheticLambda4(0, this, cameraController));
    }

    @Override // com.squareup.workflow1.ui.LayoutRunner
    public final void showRendering(SelfieWorkflow.Screen.CameraScreen cameraScreen, ViewEnvironment viewEnvironment) {
        SelfieWorkflow.Screen.CameraScreen rendering = cameraScreen;
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        showRendering(rendering, SystemUiControllerUtilsKt.getSystemUiController(viewEnvironment));
    }
}
