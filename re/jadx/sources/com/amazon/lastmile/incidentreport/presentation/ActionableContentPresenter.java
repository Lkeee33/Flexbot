package com.amazon.lastmile.incidentreport.presentation;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.lastmile.incidentreport.models.ActionableContentInput;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: ActionableContentPresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0004\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Input;", "Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Model;", "Input", ExifInterface.TAG_MODEL, "Event", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ActionableContentPresenter extends MoleculePresenter<Input, Model> {

    /* JADX INFO: compiled from: ActionableContentPresenter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Event;", "", "PrimaryButtonClicked", "SecondaryButtonClicked", "Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Event$PrimaryButtonClicked;", "Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Event$SecondaryButtonClicked;", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: ActionableContentPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Event$PrimaryButtonClicked;", "Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PrimaryButtonClicked implements Event {
            public static final int $stable = 0;
            public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

            private PrimaryButtonClicked() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof PrimaryButtonClicked);
            }

            public int hashCode() {
                return -1824775900;
            }

            public String toString() {
                return "PrimaryButtonClicked";
            }
        }

        /* JADX INFO: compiled from: ActionableContentPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Event$SecondaryButtonClicked;", "Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class SecondaryButtonClicked implements Event {
            public static final int $stable = 0;
            public static final SecondaryButtonClicked INSTANCE = new SecondaryButtonClicked();

            private SecondaryButtonClicked() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof SecondaryButtonClicked);
            }

            public int hashCode() {
                return 872238770;
            }

            public String toString() {
                return "SecondaryButtonClicked";
            }
        }
    }

    /* JADX INFO: compiled from: ActionableContentPresenter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Input;", "", "actionableContentInput", "Lcom/amazon/lastmile/incidentreport/models/ActionableContentInput;", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Event;", "", "<init>", "(Lcom/amazon/lastmile/incidentreport/models/ActionableContentInput;Lkotlin/jvm/functions/Function1;)V", "getActionableContentInput", "()Lcom/amazon/lastmile/incidentreport/models/ActionableContentInput;", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Input {
        public static final int $stable = 0;
        private final ActionableContentInput actionableContentInput;
        private final Function1<Event, Unit> onEvent;

        /* JADX WARN: Multi-variable type inference failed */
        public Input(ActionableContentInput actionableContentInput, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(actionableContentInput, "actionableContentInput");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            this.actionableContentInput = actionableContentInput;
            this.onEvent = onEvent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Input copy$default(Input input, ActionableContentInput actionableContentInput, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                actionableContentInput = input.actionableContentInput;
            }
            if ((i2 & 2) != 0) {
                function1 = input.onEvent;
            }
            return input.copy(actionableContentInput, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ActionableContentInput getActionableContentInput() {
            return this.actionableContentInput;
        }

        public final Function1<Event, Unit> component2() {
            return this.onEvent;
        }

        public final Input copy(ActionableContentInput actionableContentInput, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(actionableContentInput, "actionableContentInput");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            return new Input(actionableContentInput, onEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.actionableContentInput, input.actionableContentInput) && Intrinsics.areEqual(this.onEvent, input.onEvent);
        }

        public final ActionableContentInput getActionableContentInput() {
            return this.actionableContentInput;
        }

        public final Function1<Event, Unit> getOnEvent() {
            return this.onEvent;
        }

        public int hashCode() {
            return this.onEvent.hashCode() + (this.actionableContentInput.hashCode() * 31);
        }

        public String toString() {
            return "Input(actionableContentInput=" + this.actionableContentInput + ", onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ActionableContentPresenter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "actionableContentInput", "Lcom/amazon/lastmile/incidentreport/models/ActionableContentInput;", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/incidentreport/presentation/ActionableContentPresenter$Event;", "", "<init>", "(Lcom/amazon/lastmile/incidentreport/models/ActionableContentInput;Lkotlin/jvm/functions/Function1;)V", "getActionableContentInput", "()Lcom/amazon/lastmile/incidentreport/models/ActionableContentInput;", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Model implements BaseModel {
        public static final int $stable = 0;
        private final ActionableContentInput actionableContentInput;
        private final Function1<Event, Unit> onEvent;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(ActionableContentInput actionableContentInput, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(actionableContentInput, "actionableContentInput");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            this.actionableContentInput = actionableContentInput;
            this.onEvent = onEvent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, ActionableContentInput actionableContentInput, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                actionableContentInput = model.actionableContentInput;
            }
            if ((i2 & 2) != 0) {
                function1 = model.onEvent;
            }
            return model.copy(actionableContentInput, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ActionableContentInput getActionableContentInput() {
            return this.actionableContentInput;
        }

        public final Function1<Event, Unit> component2() {
            return this.onEvent;
        }

        public final Model copy(ActionableContentInput actionableContentInput, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(actionableContentInput, "actionableContentInput");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            return new Model(actionableContentInput, onEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.actionableContentInput, model.actionableContentInput) && Intrinsics.areEqual(this.onEvent, model.onEvent);
        }

        public final ActionableContentInput getActionableContentInput() {
            return this.actionableContentInput;
        }

        public final Function1<Event, Unit> getOnEvent() {
            return this.onEvent;
        }

        public int hashCode() {
            return this.onEvent.hashCode() + (this.actionableContentInput.hashCode() * 31);
        }

        public String toString() {
            return "Model(actionableContentInput=" + this.actionableContentInput + ", onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Input input, Composer composer, int i2);
}
