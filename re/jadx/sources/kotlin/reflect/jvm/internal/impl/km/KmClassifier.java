package kotlin.reflect.jvm.internal.impl.km;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes20.dex */
public abstract class KmClassifier {

    /* JADX INFO: compiled from: Nodes.kt */
    public static final class Class extends KmClassifier {
        public final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Class(String name) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Class) && Intrinsics.areEqual(this.name, ((Class) obj).name);
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        public String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.name, new StringBuilder("Class(name="));
        }
    }

    /* JADX INFO: compiled from: Nodes.kt */
    public static final class TypeAlias extends KmClassifier {
        public final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TypeAlias(String name) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TypeAlias) && Intrinsics.areEqual(this.name, ((TypeAlias) obj).name);
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        public String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.name, new StringBuilder("TypeAlias(name="));
        }
    }

    /* JADX INFO: compiled from: Nodes.kt */
    public static final class TypeParameter extends KmClassifier {
        public final int id;

        public TypeParameter(int i2) {
            super(null);
            this.id = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TypeParameter) && this.id == ((TypeParameter) obj).id;
        }

        public final int getId() {
            return this.id;
        }

        public int hashCode() {
            return Integer.hashCode(this.id);
        }

        public String toString() {
            return SieveCache$$ExternalSyntheticOutline0.m(new StringBuilder("TypeParameter(id="), this.id, ')');
        }
    }

    private KmClassifier() {
    }

    public /* synthetic */ KmClassifier(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
