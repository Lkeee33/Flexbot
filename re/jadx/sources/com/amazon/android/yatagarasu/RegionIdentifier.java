package com.amazon.android.yatagarasu;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entrypoint.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \b2\u00020\u0001:\u0003\u0006\u0007\bJ\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/android/yatagarasu/RegionIdentifier;", "", "regionFrom", "Lcom/amazon/android/yatagarasu/Region;", "env", "Lcom/amazon/android/yatagarasu/Env;", StandardDeliveryMetrics.NAME, "CountryName", "Companion", "AndroidYatagarasu_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RegionIdentifier {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Entrypoint.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/android/yatagarasu/RegionIdentifier$Companion;", "", "<init>", "()V", "name", "Lcom/amazon/android/yatagarasu/RegionIdentifier$Name;", "", "countryName", "Lcom/amazon/android/yatagarasu/RegionIdentifier$CountryName;", "AndroidYatagarasu_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @JvmStatic
        public final CountryName countryName(String countryName) {
            Intrinsics.checkNotNullParameter(countryName, "countryName");
            return new CountryName(countryName);
        }

        @JvmStatic
        public final Name name(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Name(name);
        }
    }

    /* JADX INFO: compiled from: Entrypoint.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/android/yatagarasu/RegionIdentifier$CountryName;", "Lcom/amazon/android/yatagarasu/RegionIdentifier;", "countryName", "", "<init>", "(Ljava/lang/String;)V", "regionFrom", "Lcom/amazon/android/yatagarasu/Region;", "env", "Lcom/amazon/android/yatagarasu/Env;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidYatagarasu_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CountryName implements RegionIdentifier {
        private final String countryName;

        public CountryName(String countryName) {
            Intrinsics.checkNotNullParameter(countryName, "countryName");
            this.countryName = countryName;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final String getCountryName() {
            return this.countryName;
        }

        public static /* synthetic */ CountryName copy$default(CountryName countryName, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = countryName.countryName;
            }
            return countryName.copy(str);
        }

        public final CountryName copy(String countryName) {
            Intrinsics.checkNotNullParameter(countryName, "countryName");
            return new CountryName(countryName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CountryName) && Intrinsics.areEqual(this.countryName, ((CountryName) other).countryName);
        }

        public int hashCode() {
            return this.countryName.hashCode();
        }

        @Override // com.amazon.android.yatagarasu.RegionIdentifier
        public Region regionFrom(Env env) {
            Intrinsics.checkNotNullParameter(env, "env");
            return env.getRegionByCountry(this.countryName);
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("CountryName(countryName=", this.countryName, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: Entrypoint.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/android/yatagarasu/RegionIdentifier$Name;", "Lcom/amazon/android/yatagarasu/RegionIdentifier;", "name", "", "<init>", "(Ljava/lang/String;)V", "regionFrom", "Lcom/amazon/android/yatagarasu/Region;", "env", "Lcom/amazon/android/yatagarasu/Env;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidYatagarasu_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Name implements RegionIdentifier {
        private final String name;

        public Name(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final String getName() {
            return this.name;
        }

        public static /* synthetic */ Name copy$default(Name name, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = name.name;
            }
            return name.copy(str);
        }

        public final Name copy(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Name(name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Name) && Intrinsics.areEqual(this.name, ((Name) other).name);
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        @Override // com.amazon.android.yatagarasu.RegionIdentifier
        public Region regionFrom(Env env) {
            Intrinsics.checkNotNullParameter(env, "env");
            return env.getRegion(this.name);
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Name(name=", this.name, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    @JvmStatic
    static CountryName countryName(String str) {
        return INSTANCE.countryName(str);
    }

    @JvmStatic
    static Name name(String str) {
        return INSTANCE.name(str);
    }

    Region regionFrom(Env env);
}
