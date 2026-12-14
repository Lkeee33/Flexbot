package com.amazon.rabbit.android.onroad.presentation.selectpackages;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.Footer;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectPackagesInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesViewState;", "", "<init>", "()V", "subtitle", "", "getSubtitle", "()Ljava/lang/String;", "Setup", "DisplayFooter", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesViewState$DisplayFooter;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesViewState$Setup;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectPackagesViewState {

    /* JADX INFO: compiled from: SelectPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000e\u0010\r\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000eJ\u001f\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesViewState$DisplayFooter;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesViewState;", "subtitle", "", Footer.type, "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesFooter;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesFooter;)V", "getSubtitle", "()Ljava/lang/String;", "getFooter$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesFooter;", "component1", "component2", "component2$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayFooter extends SelectPackagesViewState {
        private final SelectPackagesFooter footer;
        private final String subtitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayFooter(String str, SelectPackagesFooter footer) {
            super(null);
            Intrinsics.checkNotNullParameter(footer, "footer");
            this.subtitle = str;
            this.footer = footer;
        }

        public static /* synthetic */ DisplayFooter copy$default(DisplayFooter displayFooter, String str, SelectPackagesFooter selectPackagesFooter, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = displayFooter.subtitle;
            }
            if ((i2 & 2) != 0) {
                selectPackagesFooter = displayFooter.footer;
            }
            return displayFooter.copy(str, selectPackagesFooter);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
        public final SelectPackagesFooter getFooter() {
            return this.footer;
        }

        public final DisplayFooter copy(String subtitle, SelectPackagesFooter footer) {
            Intrinsics.checkNotNullParameter(footer, "footer");
            return new DisplayFooter(subtitle, footer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayFooter)) {
                return false;
            }
            DisplayFooter displayFooter = (DisplayFooter) other;
            return Intrinsics.areEqual(this.subtitle, displayFooter.subtitle) && Intrinsics.areEqual(this.footer, displayFooter.footer);
        }

        public final SelectPackagesFooter getFooter$RabbitAndroidOnRoad_release() {
            return this.footer;
        }

        @Override // com.amazon.rabbit.android.onroad.presentation.selectpackages.SelectPackagesViewState
        public String getSubtitle() {
            return this.subtitle;
        }

        public int hashCode() {
            String str = this.subtitle;
            return this.footer.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return "DisplayFooter(subtitle=" + this.subtitle + ", footer=" + this.footer + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesViewState$Setup;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesViewState;", "subtitle", "", "<init>", "(Ljava/lang/String;)V", "getSubtitle", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends SelectPackagesViewState {
        private final String subtitle;

        public Setup(String str) {
            super(null);
            this.subtitle = str;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.subtitle;
            }
            return setup.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        public final Setup copy(String subtitle) {
            return new Setup(subtitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.subtitle, ((Setup) other).subtitle);
        }

        @Override // com.amazon.rabbit.android.onroad.presentation.selectpackages.SelectPackagesViewState
        public String getSubtitle() {
            return this.subtitle;
        }

        public int hashCode() {
            String str = this.subtitle;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Setup(subtitle=", this.subtitle, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private SelectPackagesViewState() {
    }

    public /* synthetic */ SelectPackagesViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getSubtitle();
}
