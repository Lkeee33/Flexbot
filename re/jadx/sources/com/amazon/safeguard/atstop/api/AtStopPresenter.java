package com.amazon.safeguard.atstop.api;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: AtStopPresenter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/atstop/api/AtStopPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Model;", "Event", ExifInterface.TAG_MODEL, "at-stop-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AtStopPresenter extends MoleculePresenter<Unit, Model> {

    /* JADX INFO: compiled from: AtStopPresenter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event;", "", "Acknowledged", "Unacknowledged", "ReadAllEnforcements", "Continue", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event$Acknowledged;", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event$Continue;", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event$ReadAllEnforcements;", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event$Unacknowledged;", "at-stop-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: AtStopPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event$Acknowledged;", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "at-stop-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Acknowledged implements Event {
            public static final int $stable = 0;
            public static final Acknowledged INSTANCE = new Acknowledged();

            private Acknowledged() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Acknowledged);
            }

            public int hashCode() {
                return 1649694865;
            }

            public String toString() {
                return "Acknowledged";
            }
        }

        /* JADX INFO: compiled from: AtStopPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event$Continue;", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "at-stop-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Continue implements Event {
            public static final int $stable = 0;
            public static final Continue INSTANCE = new Continue();

            private Continue() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Continue);
            }

            public int hashCode() {
                return -1701175184;
            }

            public String toString() {
                return "Continue";
            }
        }

        /* JADX INFO: compiled from: AtStopPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event$ReadAllEnforcements;", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "at-stop-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ReadAllEnforcements implements Event {
            public static final int $stable = 0;
            public static final ReadAllEnforcements INSTANCE = new ReadAllEnforcements();

            private ReadAllEnforcements() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ReadAllEnforcements);
            }

            public int hashCode() {
                return 1028447381;
            }

            public String toString() {
                return "ReadAllEnforcements";
            }
        }

        /* JADX INFO: compiled from: AtStopPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event$Unacknowledged;", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "at-stop-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Unacknowledged implements Event {
            public static final int $stable = 0;
            public static final Unacknowledged INSTANCE = new Unacknowledged();

            private Unacknowledged() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Unacknowledged);
            }

            public int hashCode() {
                return 1184996202;
            }

            public String toString() {
                return "Unacknowledged";
            }
        }
    }

    /* JADX INFO: compiled from: AtStopPresenter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "Show", "Hide", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Model$Hide;", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Model$Show;", "at-stop-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Model extends BaseModel {

        /* JADX INFO: compiled from: AtStopPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Model$Hide;", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Model;", "<init>", "()V", "at-stop-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Hide implements Model {
            public static final int $stable = 0;
            public static final Hide INSTANCE = new Hide();

            private Hide() {
            }
        }

        /* JADX INFO: compiled from: AtStopPresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\tHÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Model$Show;", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Model;", "viewModel", "Lcom/amazon/safeguard/atstop/api/AtStopViewModel;", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/safeguard/atstop/api/AtStopPresenter$Event;", "", "isEvaAtStop", "", "<init>", "(Lcom/amazon/safeguard/atstop/api/AtStopViewModel;Lkotlin/jvm/functions/Function1;Z)V", "getViewModel", "()Lcom/amazon/safeguard/atstop/api/AtStopViewModel;", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "at-stop-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Show implements Model {
            public static final int $stable = 8;
            private final boolean isEvaAtStop;
            private final Function1<Event, Unit> onEvent;
            private final AtStopViewModel viewModel;

            /* JADX WARN: Multi-variable type inference failed */
            public Show(AtStopViewModel viewModel, Function1<? super Event, Unit> onEvent, boolean z2) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(onEvent, "onEvent");
                this.viewModel = viewModel;
                this.onEvent = onEvent;
                this.isEvaAtStop = z2;
            }

            public /* synthetic */ Show(AtStopViewModel atStopViewModel, Function1 function1, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(atStopViewModel, function1, (i2 & 4) != 0 ? false : z2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Show copy$default(Show show, AtStopViewModel atStopViewModel, Function1 function1, boolean z2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    atStopViewModel = show.viewModel;
                }
                if ((i2 & 2) != 0) {
                    function1 = show.onEvent;
                }
                if ((i2 & 4) != 0) {
                    z2 = show.isEvaAtStop;
                }
                return show.copy(atStopViewModel, function1, z2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final AtStopViewModel getViewModel() {
                return this.viewModel;
            }

            public final Function1<Event, Unit> component2() {
                return this.onEvent;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getIsEvaAtStop() {
                return this.isEvaAtStop;
            }

            public final Show copy(AtStopViewModel viewModel, Function1<? super Event, Unit> onEvent, boolean isEvaAtStop) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(onEvent, "onEvent");
                return new Show(viewModel, onEvent, isEvaAtStop);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Show)) {
                    return false;
                }
                Show show = (Show) other;
                return Intrinsics.areEqual(this.viewModel, show.viewModel) && Intrinsics.areEqual(this.onEvent, show.onEvent) && this.isEvaAtStop == show.isEvaAtStop;
            }

            public final Function1<Event, Unit> getOnEvent() {
                return this.onEvent;
            }

            public final AtStopViewModel getViewModel() {
                return this.viewModel;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isEvaAtStop) + ((this.onEvent.hashCode() + (this.viewModel.hashCode() * 31)) * 31);
            }

            public final boolean isEvaAtStop() {
                return this.isEvaAtStop;
            }

            public String toString() {
                AtStopViewModel atStopViewModel = this.viewModel;
                Function1<Event, Unit> function1 = this.onEvent;
                boolean z2 = this.isEvaAtStop;
                StringBuilder sb = new StringBuilder("Show(viewModel=");
                sb.append(atStopViewModel);
                sb.append(", onEvent=");
                sb.append(function1);
                sb.append(", isEvaAtStop=");
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Unit unit, Composer composer, int i2);
}
