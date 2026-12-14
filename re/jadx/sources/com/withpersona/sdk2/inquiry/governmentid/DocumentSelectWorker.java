package com.withpersona.sdk2.inquiry.governmentid;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.activity.result.ActivityResultLauncher;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.squareup.workflow1.Worker;
import com.withpersona.sdk2.inquiry.launchers.DocumentSelectLauncherResult;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.shared.files.SdkFilesManager;
import com.withpersona.sdk2.inquiry.workflows.WorkflowWorker;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: DocumentSelectWorker.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u000eB/\b\u0007\u0012\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/DocumentSelectWorker;", "Lcom/squareup/workflow1/Worker;", "Lcom/withpersona/sdk2/inquiry/governmentid/DocumentSelectWorker$Output;", "Lcom/withpersona/sdk2/inquiry/workflows/WorkflowWorker;", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "openDocumentLauncher", "Landroid/content/Context;", "context", "Lcom/withpersona/sdk2/inquiry/shared/files/SdkFilesManager;", "sdkFilesManager", "<init>", "(Landroidx/activity/result/ActivityResultLauncher;Landroid/content/Context;Lcom/withpersona/sdk2/inquiry/shared/files/SdkFilesManager;)V", "Output", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DocumentSelectWorker implements Worker<Output>, WorkflowWorker<Output> {
    public final Context context;
    public final ActivityResultLauncher<String[]> openDocumentLauncher;
    public final SdkFilesManager sdkFilesManager;

    /* JADX INFO: compiled from: DocumentSelectWorker.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/DocumentSelectWorker$Output;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Errored", "Cancel", "Lcom/withpersona/sdk2/inquiry/governmentid/DocumentSelectWorker$Output$Cancel;", "Lcom/withpersona/sdk2/inquiry/governmentid/DocumentSelectWorker$Output$Errored;", "Lcom/withpersona/sdk2/inquiry/governmentid/DocumentSelectWorker$Output$Success;", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Output {

        /* JADX INFO: compiled from: DocumentSelectWorker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/DocumentSelectWorker$Output$Cancel;", "Lcom/withpersona/sdk2/inquiry/governmentid/DocumentSelectWorker$Output;", "<init>", "()V", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Cancel extends Output {
            public static final Cancel INSTANCE = new Cancel();

            private Cancel() {
                super(0);
            }
        }

        /* JADX INFO: compiled from: DocumentSelectWorker.kt */
        public static final class Errored extends Output {
            public final InternalErrorInfo.UnknownErrorInfo cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Errored(InternalErrorInfo.UnknownErrorInfo cause) {
                super(0);
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.cause = cause;
            }
        }

        /* JADX INFO: compiled from: DocumentSelectWorker.kt */
        public static final class Success extends Output {
            public final String absoluteFilePath;
            public final String fileName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(String absoluteFilePath, String str) {
                super(0);
                Intrinsics.checkNotNullParameter(absoluteFilePath, "absoluteFilePath");
                this.absoluteFilePath = absoluteFilePath;
                this.fileName = str;
            }
        }

        private Output() {
        }

        public /* synthetic */ Output(int i2) {
            this();
        }
    }

    @Inject
    public DocumentSelectWorker(ActivityResultLauncher<String[]> openDocumentLauncher, Context context, SdkFilesManager sdkFilesManager) {
        Intrinsics.checkNotNullParameter(openDocumentLauncher, "openDocumentLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        this.openDocumentLauncher = openDocumentLauncher;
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

    @Override // com.squareup.workflow1.Worker
    public final Flow<Output> run() {
        final DocumentSelectLauncherResult documentSelectLauncherResult = new DocumentSelectLauncherResult();
        return FlowKt.flowOn(new Flow<Output>() { // from class: com.withpersona.sdk2.inquiry.governmentid.DocumentSelectWorker$run$$inlined$map$1

            /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.governmentid.DocumentSelectWorker$run$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector $this_unsafeFlow;
                public final /* synthetic */ DocumentSelectWorker this$0;

                /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.governmentid.DocumentSelectWorker$run$$inlined$map$1$2$1, reason: invalid class name */
                @DebugMetadata(c = "com.withpersona.sdk2.inquiry.governmentid.DocumentSelectWorker$run$$inlined$map$1$2", f = "DocumentSelectWorker.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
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

                public AnonymousClass2(FlowCollector flowCollector, DocumentSelectWorker documentSelectWorker) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = documentSelectWorker;
                }

                /* JADX WARN: Code duplicated, block: B:8:0x0014  */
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
                    DocumentSelectWorker.Output errored;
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
                    AnonymousClass1 anonymousClass2 = anonymousClass1;
                    Object obj2 = anonymousClass2.result;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i3 = anonymousClass2.label;
                    if (i3 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        Uri file = (Uri) obj;
                        if (file != null) {
                            DocumentSelectWorker documentSelectWorker = this.this$0;
                            String type = documentSelectWorker.context.getContentResolver().getType(file);
                            Intrinsics.checkNotNullParameter(file, "file");
                            Cursor cursorQuery = documentSelectWorker.context.getContentResolver().query(file, null, null, null, null);
                            if (cursorQuery != null) {
                                cursorQuery.moveToFirst();
                            }
                            String string = cursorQuery != null ? cursorQuery.getString(Math.max(cursorQuery.getColumnIndex("_display_name"), 0)) : null;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type);
                            if (extensionFromMimeType == null) {
                                extensionFromMimeType = MimeTypeMap.getFileExtensionFromUrl(file.toString());
                            }
                            SdkFilesManager sdkFilesManager = documentSelectWorker.sdkFilesManager;
                            Intrinsics.checkNotNull(extensionFromMimeType);
                            File fileNewRandomSessionFile = sdkFilesManager.newRandomSessionFile(extensionFromMimeType);
                            try {
                                InputStream inputStreamOpenInputStream = documentSelectWorker.context.getContentResolver().openInputStream(file);
                                if (inputStreamOpenInputStream == null) {
                                    errored = new DocumentSelectWorker.Output.Errored(new InternalErrorInfo.UnknownErrorInfo("ContentProvider has recently crashed."));
                                } else {
                                    FileOutputStream fileOutputStream = new FileOutputStream(fileNewRandomSessionFile);
                                    try {
                                        try {
                                            ByteStreamsKt.copyTo$default(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                                            CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                                            CloseableKt.closeFinally(fileOutputStream, null);
                                            String absolutePath = fileNewRandomSessionFile.getAbsolutePath();
                                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                            errored = new DocumentSelectWorker.Output.Success(absolutePath, string);
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                CloseableKt.closeFinally(inputStreamOpenInputStream, th);
                                                throw th2;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        try {
                                            throw th3;
                                        } catch (Throwable th4) {
                                            CloseableKt.closeFinally(fileOutputStream, th3);
                                            throw th4;
                                        }
                                    }
                                }
                            } catch (FileNotFoundException unused) {
                                errored = new DocumentSelectWorker.Output.Errored(new InternalErrorInfo.UnknownErrorInfo("Selected document file not found."));
                            }
                        } else {
                            errored = DocumentSelectWorker.Output.Cancel.INSTANCE;
                        }
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass2);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass2.label = 1;
                        if (flowCollector.emit(errored, anonymousClass2) == coroutine_suspended) {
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
            public final Object collect(FlowCollector<? super DocumentSelectWorker.Output> flowCollector, Continuation continuation) {
                Object objCollect = documentSelectLauncherResult.$$delegate_0.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, Dispatchers.getIO());
    }
}
