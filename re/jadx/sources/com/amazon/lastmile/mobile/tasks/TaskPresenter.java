package com.amazon.lastmile.mobile.tasks;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import software.amazon.app.platform.presenter.BaseModel;

/* JADX INFO: compiled from: TaskPresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0001\tJ$\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/tasks/TaskPresenter;", "InputT", "", "execute", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/lastmile/mobile/tasks/TaskPresenter$Model;", "scope", "Lkotlinx/coroutines/CoroutineScope;", HistoryManagerImpl.INPUT_KEY, ExifInterface.TAG_MODEL, "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TaskPresenter<InputT> {

    /* JADX INFO: compiled from: TaskPresenter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/tasks/TaskPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "Running", "Complete", "Lcom/amazon/lastmile/mobile/tasks/TaskPresenter$Model$Complete;", "Lcom/amazon/lastmile/mobile/tasks/TaskPresenter$Model$Running;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Model extends BaseModel {

        /* JADX INFO: compiled from: TaskPresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/lastmile/mobile/tasks/TaskPresenter$Model$Complete;", "Lcom/amazon/lastmile/mobile/tasks/TaskPresenter$Model;", "output", "", "<init>", "(Ljava/lang/Object;)V", "getOutput", "()Ljava/lang/Object;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Complete implements Model {
            public static final int $stable = 8;
            private final Object output;

            public Complete(Object output) {
                Intrinsics.checkNotNullParameter(output, "output");
                this.output = output;
            }

            public static /* synthetic */ Complete copy$default(Complete complete, Object obj, int i2, Object obj2) {
                if ((i2 & 1) != 0) {
                    obj = complete.output;
                }
                return complete.copy(obj);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Object getOutput() {
                return this.output;
            }

            public final Complete copy(Object output) {
                Intrinsics.checkNotNullParameter(output, "output");
                return new Complete(output);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Complete) && Intrinsics.areEqual(this.output, ((Complete) other).output);
            }

            public final Object getOutput() {
                return this.output;
            }

            public int hashCode() {
                return this.output.hashCode();
            }

            public String toString() {
                return AesCmacKeyManager$$ExternalSyntheticLambda0.m(this.output, "Complete(output=", CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: TaskPresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/mobile/tasks/TaskPresenter$Model$Running;", "Lcom/amazon/lastmile/mobile/tasks/TaskPresenter$Model;", "model", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "<init>", "(Lsoftware/amazon/app/platform/presenter/BaseModel;)V", "getModel", "()Lsoftware/amazon/app/platform/presenter/BaseModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Running implements Model {
            public static final int $stable = 8;
            private final BaseModel model;

            public Running(BaseModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                this.model = model;
            }

            public static /* synthetic */ Running copy$default(Running running, BaseModel baseModel, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    baseModel = running.model;
                }
                return running.copy(baseModel);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final BaseModel getModel() {
                return this.model;
            }

            public final Running copy(BaseModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return new Running(model);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Running) && Intrinsics.areEqual(this.model, ((Running) other).model);
            }

            public final BaseModel getModel() {
                return this.model;
            }

            public int hashCode() {
                return this.model.hashCode();
            }

            public String toString() {
                return "Running(model=" + this.model + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }
    }

    StateFlow<Model> execute(CoroutineScope scope, StateFlow<? extends InputT> input);
}
