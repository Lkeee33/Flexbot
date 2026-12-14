package com.amazon.rabbit.dvic.kmp.impl.loadingscreen;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.dvic.kmp.contract.LoadingScreenContract;
import com.amazon.rabbit.dvic.kmp.contract.LoadingScreenPassBackResult;
import com.amazon.rabbit.dvic.kmp.presenter.Completed;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: LoadingScreenPresenter.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "Lcom/amazon/rabbit/dvic/kmp/contract/LoadingScreenContract;", "Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model;", ExifInterface.TAG_MODEL, "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LoadingScreenPresenter extends MoleculePresenter<LoadingScreenContract, Model> {

    /* JADX INFO: compiled from: LoadingScreenPresenter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "Show", "Complete", "Event", "Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model$Complete;", "Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model$Show;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Model extends BaseModel {

        /* JADX INFO: compiled from: LoadingScreenPresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model$Complete;", "Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model;", "Lcom/amazon/rabbit/dvic/kmp/presenter/Completed;", "Lcom/amazon/rabbit/dvic/kmp/contract/LoadingScreenPassBackResult;", "result", "<init>", "(Lcom/amazon/rabbit/dvic/kmp/contract/LoadingScreenPassBackResult;)V", "getResult", "()Lcom/amazon/rabbit/dvic/kmp/contract/LoadingScreenPassBackResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Complete implements Model, Completed<LoadingScreenPassBackResult> {
            public static final int $stable = LoadingScreenPassBackResult.$stable;
            private final LoadingScreenPassBackResult result;

            public Complete(LoadingScreenPassBackResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public static /* synthetic */ Complete copy$default(Complete complete, LoadingScreenPassBackResult loadingScreenPassBackResult, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    loadingScreenPassBackResult = complete.result;
                }
                return complete.copy(loadingScreenPassBackResult);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LoadingScreenPassBackResult getResult() {
                return this.result;
            }

            public final Complete copy(LoadingScreenPassBackResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return new Complete(result);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.amazon.rabbit.dvic.kmp.presenter.Completed
            public LoadingScreenPassBackResult getResult() {
                return this.result;
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            public String toString() {
                return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        /* JADX INFO: compiled from: LoadingScreenPresenter.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model$Event;", "", "CheckInternet", "Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model$Event$CheckInternet;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public interface Event {

            /* JADX INFO: compiled from: LoadingScreenPresenter.kt */
            @StabilityInferred(parameters = 1)
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model$Event$CheckInternet;", "Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
            public static final /* data */ class CheckInternet implements Event {
                public static final int $stable = 0;
                public static final CheckInternet INSTANCE = new CheckInternet();

                private CheckInternet() {
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof CheckInternet);
                }

                public int hashCode() {
                    return -2109944949;
                }

                public String toString() {
                    return "CheckInternet";
                }
            }
        }

        /* JADX INFO: compiled from: LoadingScreenPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ&\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model$Show;", "Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model;", "Lkotlin/Function1;", "Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model$Event;", "", "onEvent", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "component1", "()Lkotlin/jvm/functions/Function1;", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/rabbit/dvic/kmp/impl/loadingscreen/LoadingScreenPresenter$Model$Show;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function1;", "getOnEvent", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Show implements Model {
            public static final int $stable = 0;
            private final Function1<Event, Unit> onEvent;

            /* JADX WARN: Multi-variable type inference failed */
            public Show(Function1<? super Event, Unit> onEvent) {
                Intrinsics.checkNotNullParameter(onEvent, "onEvent");
                this.onEvent = onEvent;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Show copy$default(Show show, Function1 function1, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    function1 = show.onEvent;
                }
                return show.copy(function1);
            }

            public final Function1<Event, Unit> component1() {
                return this.onEvent;
            }

            public final Show copy(Function1<? super Event, Unit> onEvent) {
                Intrinsics.checkNotNullParameter(onEvent, "onEvent");
                return new Show(onEvent);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Show) && Intrinsics.areEqual(this.onEvent, ((Show) other).onEvent);
            }

            public final Function1<Event, Unit> getOnEvent() {
                return this.onEvent;
            }

            public int hashCode() {
                return this.onEvent.hashCode();
            }

            public String toString() {
                return "Show(onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(LoadingScreenContract loadingScreenContract, Composer composer, int i2);
}
