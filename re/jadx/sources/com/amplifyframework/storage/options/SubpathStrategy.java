package com.amplifyframework.storage.options;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubpathStrategy.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amplifyframework/storage/options/SubpathStrategy;", "", "<init>", "()V", "Include", "Exclude", "Lcom/amplifyframework/storage/options/SubpathStrategy$Exclude;", "Lcom/amplifyframework/storage/options/SubpathStrategy$Include;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SubpathStrategy {

    /* JADX INFO: compiled from: SubpathStrategy.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amplifyframework/storage/options/SubpathStrategy$Exclude;", "Lcom/amplifyframework/storage/options/SubpathStrategy;", "delimiter", "", "<init>", "(Ljava/lang/String;)V", "getDelimiter", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Exclude extends SubpathStrategy {
        private final String delimiter;

        /* JADX WARN: Multi-variable type inference failed */
        public Exclude() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Exclude(String delimiter) {
            super(null);
            Intrinsics.checkNotNullParameter(delimiter, "delimiter");
            this.delimiter = delimiter;
        }

        public /* synthetic */ Exclude(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "/" : str);
        }

        public static /* synthetic */ Exclude copy$default(Exclude exclude, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = exclude.delimiter;
            }
            return exclude.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDelimiter() {
            return this.delimiter;
        }

        public final Exclude copy(String delimiter) {
            Intrinsics.checkNotNullParameter(delimiter, "delimiter");
            return new Exclude(delimiter);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Exclude) && Intrinsics.areEqual(this.delimiter, ((Exclude) other).delimiter);
        }

        public final String getDelimiter() {
            return this.delimiter;
        }

        public int hashCode() {
            return this.delimiter.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Exclude(delimiter=", this.delimiter, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: SubpathStrategy.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amplifyframework/storage/options/SubpathStrategy$Include;", "Lcom/amplifyframework/storage/options/SubpathStrategy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Include extends SubpathStrategy {
        public static final Include INSTANCE = new Include();

        private Include() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Include);
        }

        public int hashCode() {
            return 12676664;
        }

        public String toString() {
            return "Include";
        }
    }

    private SubpathStrategy() {
    }

    public /* synthetic */ SubpathStrategy(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
