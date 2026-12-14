package com.withpersona.sdk2.inquiry.document;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.FileProvider;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.squareup.workflow1.Worker;
import com.withpersona.sdk2.inquiry.launchers.PictureLauncherResult;
import com.withpersona.sdk2.inquiry.shared.files.SdkFilesManager;
import com.withpersona.sdk2.inquiry.workflows.WorkflowWorker;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: DocumentCameraWorker.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002\r\u000eB)\b\u0007\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/withpersona/sdk2/inquiry/document/DocumentCameraWorker;", "Lcom/squareup/workflow1/Worker;", "Lcom/withpersona/sdk2/inquiry/document/DocumentCameraWorker$Output;", "Lcom/withpersona/sdk2/inquiry/workflows/WorkflowWorker;", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/net/Uri;", "pictureLauncher", "Landroid/content/Context;", "context", "Lcom/withpersona/sdk2/inquiry/shared/files/SdkFilesManager;", "sdkFilesManager", "<init>", "(Landroidx/activity/result/ActivityResultLauncher;Landroid/content/Context;Lcom/withpersona/sdk2/inquiry/shared/files/SdkFilesManager;)V", "Companion", "Output", "document_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DocumentCameraWorker implements Worker<Output>, WorkflowWorker<Output> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public static final String TAKE_PICTURE_FILE_NAME = "document_camera_photo.jpg";
    public final Context context;
    public final ActivityResultLauncher<Uri> pictureLauncher;
    public final SdkFilesManager sdkFilesManager;

    /* JADX INFO: compiled from: DocumentCameraWorker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/inquiry/document/DocumentCameraWorker$Companion;", "", "<init>", "()V", "TAKE_PICTURE_FILE_NAME", "", "getTAKE_PICTURE_FILE_NAME$annotations", "document_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getTAKE_PICTURE_FILE_NAME$annotations() {
        }
    }

    /* JADX INFO: compiled from: DocumentCameraWorker.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/document/DocumentCameraWorker$Output;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Cancel", "Lcom/withpersona/sdk2/inquiry/document/DocumentCameraWorker$Output$Cancel;", "Lcom/withpersona/sdk2/inquiry/document/DocumentCameraWorker$Output$Success;", "document_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Output {

        /* JADX INFO: compiled from: DocumentCameraWorker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/document/DocumentCameraWorker$Output$Cancel;", "Lcom/withpersona/sdk2/inquiry/document/DocumentCameraWorker$Output;", "<init>", "()V", "document_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Cancel extends Output {
            public static final Cancel INSTANCE = new Cancel();

            private Cancel() {
                super(0);
            }
        }

        /* JADX INFO: compiled from: DocumentCameraWorker.kt */
        public static final class Success extends Output {
            public final String absoluteFilePath;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(String absoluteFilePath) {
                super(0);
                Intrinsics.checkNotNullParameter(absoluteFilePath, "absoluteFilePath");
                this.absoluteFilePath = absoluteFilePath;
            }
        }

        private Output() {
        }

        public /* synthetic */ Output(int i2) {
            this();
        }
    }

    @Inject
    public DocumentCameraWorker(ActivityResultLauncher<Uri> pictureLauncher, Context context, SdkFilesManager sdkFilesManager) {
        Intrinsics.checkNotNullParameter(pictureLauncher, "pictureLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        this.pictureLauncher = pictureLauncher;
        this.context = context;
        this.sdkFilesManager = sdkFilesManager;
    }

    @Override // com.squareup.workflow1.Worker
    public final boolean doesSameWorkAs(Worker<?> worker) {
        return Worker.DefaultImpls.doesSameWorkAs(this, worker);
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker
    public final boolean isOneShot() {
        return false;
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker
    public final boolean isSameWorkerAs(WorkflowWorker<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return Intrinsics.areEqual(this, otherWorker);
    }

    public final boolean launchTakePicture(String errorMessage) {
        Context context = this.context;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        try {
            String str = context.getPackageName() + ".persona.provider";
            SdkFilesManager sdkFilesManager = this.sdkFilesManager;
            sdkFilesManager.getClass();
            Intrinsics.checkNotNullParameter(TAKE_PICTURE_FILE_NAME, "fileName");
            File file = sdkFilesManager.sessionDir;
            SdkFilesManager.ensureFolder(file);
            Uri uriForFile = FileProvider.getUriForFile(context, str, new File(file, TAKE_PICTURE_FILE_NAME));
            ActivityResultLauncher<Uri> activityResultLauncher = this.pictureLauncher;
            Intrinsics.checkNotNull(uriForFile);
            activityResultLauncher.launch(uriForFile);
            return true;
        } catch (IllegalArgumentException unused) {
            Toast.makeText(context, errorMessage, 0).show();
            return false;
        }
    }

    @Override // com.squareup.workflow1.Worker
    public final Flow<Output> run() {
        final PictureLauncherResult pictureLauncherResult = new PictureLauncherResult();
        return new Flow<Output>() { // from class: com.withpersona.sdk2.inquiry.document.DocumentCameraWorker$run$$inlined$map$1

            /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.DocumentCameraWorker$run$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector $this_unsafeFlow;
                public final /* synthetic */ DocumentCameraWorker this$0;

                /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.DocumentCameraWorker$run$$inlined$map$1$2$1, reason: invalid class name */
                @DebugMetadata(c = "com.withpersona.sdk2.inquiry.document.DocumentCameraWorker$run$$inlined$map$1$2", f = "DocumentCameraWorker.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public Object L$2;
                    public Object L$3;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, DocumentCameraWorker documentCameraWorker) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = documentCameraWorker;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    DocumentCameraWorker.Output success;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i2 = anonymousClass1.label;
                        if ((i2 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i2 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i3 = anonymousClass1.label;
                    if (i3 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        if (((Boolean) obj).booleanValue()) {
                            DocumentCameraWorker documentCameraWorker = this.this$0;
                            SdkFilesManager sdkFilesManager = documentCameraWorker.sdkFilesManager;
                            sdkFilesManager.getClass();
                            Intrinsics.checkNotNullParameter(DocumentCameraWorker.TAKE_PICTURE_FILE_NAME, "fileName");
                            File file = sdkFilesManager.sessionDir;
                            SdkFilesManager.ensureFolder(file);
                            File file2 = new File(file, DocumentCameraWorker.TAKE_PICTURE_FILE_NAME);
                            File fileNewRandomSessionFile = documentCameraWorker.sdkFilesManager.newRandomSessionFile("jpg");
                            if (file2.renameTo(fileNewRandomSessionFile)) {
                                String absolutePath = fileNewRandomSessionFile.getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                success = new DocumentCameraWorker.Output.Success(absolutePath);
                            } else {
                                success = DocumentCameraWorker.Output.Cancel.INSTANCE;
                            }
                        } else {
                            success = DocumentCameraWorker.Output.Cancel.INSTANCE;
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(success, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super DocumentCameraWorker.Output> flowCollector, Continuation continuation) {
                Object objCollect = pictureLauncherResult.$$delegate_0.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }
}
