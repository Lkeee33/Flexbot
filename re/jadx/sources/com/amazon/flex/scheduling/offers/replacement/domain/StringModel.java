package com.amazon.flex.scheduling.offers.replacement.domain;

import a.D$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import androidx.annotation.PluralsRes;
import androidx.annotation.StringRes;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Incremental.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel;", "", "Static", "Localized", "Plural", "Concat", "Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel$Concat;", "Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel$Localized;", "Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel$Plural;", "Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel$Static;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StringModel {

    /* JADX INFO: compiled from: Incremental.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel$Concat;", "Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel;", "parts", "", "<init>", "(Ljava/util/List;)V", "getParts", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Concat implements StringModel {
        public static final int $stable = 8;
        private final List<StringModel> parts;

        /* JADX WARN: Multi-variable type inference failed */
        public Concat(List<? extends StringModel> parts) {
            Intrinsics.checkNotNullParameter(parts, "parts");
            this.parts = parts;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Concat copy$default(Concat concat, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = concat.parts;
            }
            return concat.copy(list);
        }

        public final List<StringModel> component1() {
            return this.parts;
        }

        public final Concat copy(List<? extends StringModel> parts) {
            Intrinsics.checkNotNullParameter(parts, "parts");
            return new Concat(parts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Concat) && Intrinsics.areEqual(this.parts, ((Concat) other).parts);
        }

        public final List<StringModel> getParts() {
            return this.parts;
        }

        public int hashCode() {
            return this.parts.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("Concat(parts=", CrashDetailKeys.CLOSED_PARENTHESIS, this.parts);
        }
    }

    /* JADX INFO: compiled from: Incremental.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel$Localized;", "Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel;", "stringId", "", "args", "", "<init>", "(ILjava/util/List;)V", "getStringId", "()I", "getArgs", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Localized implements StringModel {
        public static final int $stable = 8;
        private final List<StringModel> args;
        private final int stringId;

        /* JADX WARN: Multi-variable type inference failed */
        public Localized(@StringRes int i2, List<? extends StringModel> args) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.stringId = i2;
            this.args = args;
        }

        public /* synthetic */ Localized(int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, (i3 & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Localized copy$default(Localized localized, int i2, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = localized.stringId;
            }
            if ((i3 & 2) != 0) {
                list = localized.args;
            }
            return localized.copy(i2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStringId() {
            return this.stringId;
        }

        public final List<StringModel> component2() {
            return this.args;
        }

        public final Localized copy(@StringRes int stringId, List<? extends StringModel> args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return new Localized(stringId, args);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Localized)) {
                return false;
            }
            Localized localized = (Localized) other;
            return this.stringId == localized.stringId && Intrinsics.areEqual(this.args, localized.args);
        }

        public final List<StringModel> getArgs() {
            return this.args;
        }

        public final int getStringId() {
            return this.stringId;
        }

        public int hashCode() {
            return this.args.hashCode() + (Integer.hashCode(this.stringId) * 31);
        }

        public String toString() {
            return "Localized(stringId=" + this.stringId + ", args=" + this.args + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Incremental.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel$Plural;", "Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel;", "stringId", "", "count", "args", "", "<init>", "(IILjava/util/List;)V", "getStringId", "()I", "getCount", "getArgs", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Plural implements StringModel {
        public static final int $stable = 8;
        private final List<StringModel> args;
        private final int count;
        private final int stringId;

        /* JADX WARN: Multi-variable type inference failed */
        public Plural(@PluralsRes int i2, int i3, List<? extends StringModel> args) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.stringId = i2;
            this.count = i3;
            this.args = args;
        }

        public /* synthetic */ Plural(int i2, int i3, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, i3, (i4 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Plural copy$default(Plural plural, int i2, int i3, List list, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = plural.stringId;
            }
            if ((i4 & 2) != 0) {
                i3 = plural.count;
            }
            if ((i4 & 4) != 0) {
                list = plural.args;
            }
            return plural.copy(i2, i3, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStringId() {
            return this.stringId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        public final List<StringModel> component3() {
            return this.args;
        }

        public final Plural copy(@PluralsRes int stringId, int count, List<? extends StringModel> args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return new Plural(stringId, count, args);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Plural)) {
                return false;
            }
            Plural plural = (Plural) other;
            return this.stringId == plural.stringId && this.count == plural.count && Intrinsics.areEqual(this.args, plural.args);
        }

        public final List<StringModel> getArgs() {
            return this.args;
        }

        public final int getCount() {
            return this.count;
        }

        public final int getStringId() {
            return this.stringId;
        }

        public int hashCode() {
            return this.args.hashCode() + F$$ExternalSyntheticOutline0.m(this.count, Integer.hashCode(this.stringId) * 31, 31);
        }

        public String toString() {
            int i2 = this.stringId;
            int i3 = this.count;
            return D$$ExternalSyntheticOutline0.m(Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Plural(stringId=", i2, ", count=", i3, ", args="), this.args, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: Incremental.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel$Static;", "Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Static implements StringModel {
        public static final int $stable = 0;
        private final String value;

        public Static(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ Static copy$default(Static r0, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = r0.value;
            }
            return r0.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final Static copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Static(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Static) && Intrinsics.areEqual(this.value, ((Static) other).value);
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Static(value=", this.value, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}
