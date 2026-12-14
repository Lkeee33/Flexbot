package com.amazon.lastmile.dangeralert.presentation;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: DangerAlertConfirmPresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "", "Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Model;", ExifInterface.TAG_MODEL, "Event", "danger-alert-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DangerAlertConfirmPresenter extends MoleculePresenter<Unit, Model> {

    /* JADX INFO: compiled from: DangerAlertConfirmPresenter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Event;", "", "ConfirmPressed", "CancelPressed", "Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Event$CancelPressed;", "Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Event$ConfirmPressed;", "danger-alert-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: DangerAlertConfirmPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Event$CancelPressed;", "Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "danger-alert-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class CancelPressed implements Event {
            public static final int $stable = 0;
            public static final CancelPressed INSTANCE = new CancelPressed();

            private CancelPressed() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof CancelPressed);
            }

            public int hashCode() {
                return 638776366;
            }

            public String toString() {
                return "CancelPressed";
            }
        }

        /* JADX INFO: compiled from: DangerAlertConfirmPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Event$ConfirmPressed;", "Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "danger-alert-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ConfirmPressed implements Event {
            public static final int $stable = 0;
            public static final ConfirmPressed INSTANCE = new ConfirmPressed();

            private ConfirmPressed() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ConfirmPressed);
            }

            public int hashCode() {
                return -2076408292;
            }

            public String toString() {
                return "ConfirmPressed";
            }
        }
    }

    /* JADX INFO: compiled from: DangerAlertConfirmPresenter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "Confirm", "Loading", "Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Model$Confirm;", "Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Model$Loading;", "danger-alert-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Model extends BaseModel {

        /* JADX INFO: compiled from: DangerAlertConfirmPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Model$Confirm;", "Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Model;", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Event;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "danger-alert-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Confirm implements Model {
            public static final int $stable = 0;
            private final Function1<Event, Unit> onEvent;

            /* JADX WARN: Multi-variable type inference failed */
            public Confirm(Function1<? super Event, Unit> onEvent) {
                Intrinsics.checkNotNullParameter(onEvent, "onEvent");
                this.onEvent = onEvent;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Confirm copy$default(Confirm confirm, Function1 function1, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    function1 = confirm.onEvent;
                }
                return confirm.copy(function1);
            }

            public final Function1<Event, Unit> component1() {
                return this.onEvent;
            }

            public final Confirm copy(Function1<? super Event, Unit> onEvent) {
                Intrinsics.checkNotNullParameter(onEvent, "onEvent");
                return new Confirm(onEvent);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Confirm) && Intrinsics.areEqual(this.onEvent, ((Confirm) other).onEvent);
            }

            public final Function1<Event, Unit> getOnEvent() {
                return this.onEvent;
            }

            public int hashCode() {
                return this.onEvent.hashCode();
            }

            public String toString() {
                return "Confirm(onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        /* JADX INFO: compiled from: DangerAlertConfirmPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Model$Loading;", "Lcom/amazon/lastmile/dangeralert/presentation/DangerAlertConfirmPresenter$Model;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "danger-alert-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Loading implements Model {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            private Loading() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Loading);
            }

            public int hashCode() {
                return -119928015;
            }

            public String toString() {
                return "Loading";
            }
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Unit unit, Composer composer, int i2);
}
