package com.amazon.lastmile.incidentreport.presentation;

import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.lastmile.incidentreport.models.SelectionQuestionInput;
import com.amazon.lastmile.incidentreport.models.SelectionQuestionOption;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Model$Show$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: SelectionQuestionPresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0004\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Input;", "Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Model;", "Input", ExifInterface.TAG_MODEL, "Event", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SelectionQuestionPresenter extends MoleculePresenter<Input, Model> {

    /* JADX INFO: compiled from: SelectionQuestionPresenter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Event;", "", "ButtonClicked", "OptionsChanged", "Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Event$ButtonClicked;", "Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Event$OptionsChanged;", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: SelectionQuestionPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Event$ButtonClicked;", "Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ButtonClicked implements Event {
            public static final int $stable = 0;
            public static final ButtonClicked INSTANCE = new ButtonClicked();

            private ButtonClicked() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ButtonClicked);
            }

            public int hashCode() {
                return 1213728539;
            }

            public String toString() {
                return "ButtonClicked";
            }
        }

        /* JADX INFO: compiled from: SelectionQuestionPresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Event$OptionsChanged;", "Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Event;", "selectedOptions", "", "Lcom/amazon/lastmile/incidentreport/models/SelectionQuestionOption;", "<init>", "(Ljava/util/List;)V", "getSelectedOptions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class OptionsChanged implements Event {
            public static final int $stable = 8;
            private final List<SelectionQuestionOption> selectedOptions;

            public OptionsChanged(List<SelectionQuestionOption> selectedOptions) {
                Intrinsics.checkNotNullParameter(selectedOptions, "selectedOptions");
                this.selectedOptions = selectedOptions;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OptionsChanged copy$default(OptionsChanged optionsChanged, List list, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    list = optionsChanged.selectedOptions;
                }
                return optionsChanged.copy(list);
            }

            public final List<SelectionQuestionOption> component1() {
                return this.selectedOptions;
            }

            public final OptionsChanged copy(List<SelectionQuestionOption> selectedOptions) {
                Intrinsics.checkNotNullParameter(selectedOptions, "selectedOptions");
                return new OptionsChanged(selectedOptions);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OptionsChanged) && Intrinsics.areEqual(this.selectedOptions, ((OptionsChanged) other).selectedOptions);
            }

            public final List<SelectionQuestionOption> getSelectedOptions() {
                return this.selectedOptions;
            }

            public int hashCode() {
                return this.selectedOptions.hashCode();
            }

            public String toString() {
                return j$a$$ExternalSyntheticOutline1.m("OptionsChanged(selectedOptions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.selectedOptions);
            }
        }
    }

    /* JADX INFO: compiled from: SelectionQuestionPresenter.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Input;", "", "selectionQuestionInput", "Lcom/amazon/lastmile/incidentreport/models/SelectionQuestionInput;", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Event;", "", "<init>", "(Lcom/amazon/lastmile/incidentreport/models/SelectionQuestionInput;Lkotlin/jvm/functions/Function1;)V", "getSelectionQuestionInput", "()Lcom/amazon/lastmile/incidentreport/models/SelectionQuestionInput;", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Input {
        public static final int $stable = 8;
        private final Function1<Event, Unit> onEvent;
        private final SelectionQuestionInput selectionQuestionInput;

        /* JADX WARN: Multi-variable type inference failed */
        public Input(SelectionQuestionInput selectionQuestionInput, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(selectionQuestionInput, "selectionQuestionInput");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            this.selectionQuestionInput = selectionQuestionInput;
            this.onEvent = onEvent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Input copy$default(Input input, SelectionQuestionInput selectionQuestionInput, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectionQuestionInput = input.selectionQuestionInput;
            }
            if ((i2 & 2) != 0) {
                function1 = input.onEvent;
            }
            return input.copy(selectionQuestionInput, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SelectionQuestionInput getSelectionQuestionInput() {
            return this.selectionQuestionInput;
        }

        public final Function1<Event, Unit> component2() {
            return this.onEvent;
        }

        public final Input copy(SelectionQuestionInput selectionQuestionInput, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(selectionQuestionInput, "selectionQuestionInput");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            return new Input(selectionQuestionInput, onEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.selectionQuestionInput, input.selectionQuestionInput) && Intrinsics.areEqual(this.onEvent, input.onEvent);
        }

        public final Function1<Event, Unit> getOnEvent() {
            return this.onEvent;
        }

        public final SelectionQuestionInput getSelectionQuestionInput() {
            return this.selectionQuestionInput;
        }

        public int hashCode() {
            return this.onEvent.hashCode() + (this.selectionQuestionInput.hashCode() * 31);
        }

        public String toString() {
            return "Input(selectionQuestionInput=" + this.selectionQuestionInput + ", onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectionQuestionPresenter.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "selectionQuestionInput", "Lcom/amazon/lastmile/incidentreport/models/SelectionQuestionInput;", "buttonEnabled", "", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/incidentreport/presentation/SelectionQuestionPresenter$Event;", "", "<init>", "(Lcom/amazon/lastmile/incidentreport/models/SelectionQuestionInput;ZLkotlin/jvm/functions/Function1;)V", "getSelectionQuestionInput", "()Lcom/amazon/lastmile/incidentreport/models/SelectionQuestionInput;", "getButtonEnabled", "()Z", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Model implements BaseModel {
        public static final int $stable = 8;
        private final boolean buttonEnabled;
        private final Function1<Event, Unit> onEvent;
        private final SelectionQuestionInput selectionQuestionInput;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(SelectionQuestionInput selectionQuestionInput, boolean z2, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(selectionQuestionInput, "selectionQuestionInput");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            this.selectionQuestionInput = selectionQuestionInput;
            this.buttonEnabled = z2;
            this.onEvent = onEvent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, SelectionQuestionInput selectionQuestionInput, boolean z2, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectionQuestionInput = model.selectionQuestionInput;
            }
            if ((i2 & 2) != 0) {
                z2 = model.buttonEnabled;
            }
            if ((i2 & 4) != 0) {
                function1 = model.onEvent;
            }
            return model.copy(selectionQuestionInput, z2, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SelectionQuestionInput getSelectionQuestionInput() {
            return this.selectionQuestionInput;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getButtonEnabled() {
            return this.buttonEnabled;
        }

        public final Function1<Event, Unit> component3() {
            return this.onEvent;
        }

        public final Model copy(SelectionQuestionInput selectionQuestionInput, boolean buttonEnabled, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(selectionQuestionInput, "selectionQuestionInput");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            return new Model(selectionQuestionInput, buttonEnabled, onEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.selectionQuestionInput, model.selectionQuestionInput) && this.buttonEnabled == model.buttonEnabled && Intrinsics.areEqual(this.onEvent, model.onEvent);
        }

        public final boolean getButtonEnabled() {
            return this.buttonEnabled;
        }

        public final Function1<Event, Unit> getOnEvent() {
            return this.onEvent;
        }

        public final SelectionQuestionInput getSelectionQuestionInput() {
            return this.selectionQuestionInput;
        }

        public int hashCode() {
            return this.onEvent.hashCode() + J$$ExternalSyntheticOutline0.m(this.selectionQuestionInput.hashCode() * 31, 31, this.buttonEnabled);
        }

        public String toString() {
            SelectionQuestionInput selectionQuestionInput = this.selectionQuestionInput;
            boolean z2 = this.buttonEnabled;
            Function1<Event, Unit> function1 = this.onEvent;
            StringBuilder sb = new StringBuilder("Model(selectionQuestionInput=");
            sb.append(selectionQuestionInput);
            sb.append(", buttonEnabled=");
            sb.append(z2);
            sb.append(", onEvent=");
            return GalleryPresenter$Model$Show$$ExternalSyntheticOutline0.m(sb, function1, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Input input, Composer composer, int i2);
}
