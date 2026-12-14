package com.amazon.rabbit.android.data.location;

import android.content.Context;
import com.amazon.rabbit.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DistanceUnit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB#\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/data/location/DistanceUnit;", "", "unit", "", "pluralRes", "", "meters", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;ID)V", "MILES", "KILOMETERS", "METERS", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DistanceUnit {
    MILES("mi", R.plurals.distance_unit_mile, 1609.344d),
    KILOMETERS("km", R.plurals.distance_unit_km, 1000.0d),
    METERS("m", R.plurals.distance_unit_m, 1.0d);

    public final double meters;
    public final int pluralRes;
    public final String unit;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: DistanceUnit.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/data/location/DistanceUnit$Companion;", "", "<init>", "()V", "forValue", "Lcom/amazon/rabbit/android/data/location/DistanceUnit;", "strValue", "", "getDefault", "context", "Landroid/content/Context;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
        
            if (r2.equals("km") != false) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
        
            if (r2.equals("m") != false) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
        
            if (r2.equals("KILOMETERS") != false) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
        
            return com.amazon.rabbit.android.data.location.DistanceUnit.KILOMETERS;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0061, code lost:
        
            if (r2.equals("METERS") != false) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:
        
            return com.amazon.rabbit.android.data.location.DistanceUnit.METERS;
         */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.amazon.rabbit.android.data.location.DistanceUnit forValue(java.lang.String r2) {
            /*
                r1 = this;
                java.lang.String r1 = "strValue"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
                r0 = 0
                java.lang.Object[] r0 = new java.lang.Object[r0]
                com.google.common.base.Preconditions.checkNotNull(r2, r1, r0)
                int r1 = r2.hashCode()
                r0 = -2024228342(0xffffffff8758ba0a, float:-1.6304706E-34)
                if (r1 == r0) goto L5b
                r0 = -1975115605(0xffffffff8a4620ab, float:-9.5394974E-33)
                if (r1 == r0) goto L50
                r0 = 109(0x6d, float:1.53E-43)
                if (r1 == r0) goto L47
                r0 = 3426(0xd62, float:4.801E-42)
                if (r1 == r0) goto L3e
                r0 = 3484(0xd9c, float:4.882E-42)
                if (r1 == r0) goto L33
                r0 = 73361118(0x45f66de, float:2.6260758E-36)
                if (r1 != r0) goto L66
                java.lang.String r1 = "MILES"
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L66
                goto L3b
            L33:
                java.lang.String r1 = "mi"
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L66
            L3b:
                com.amazon.rabbit.android.data.location.DistanceUnit r1 = com.amazon.rabbit.android.data.location.DistanceUnit.MILES
                return r1
            L3e:
                java.lang.String r1 = "km"
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L66
                goto L58
            L47:
                java.lang.String r1 = "m"
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L66
                goto L63
            L50:
                java.lang.String r1 = "KILOMETERS"
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L66
            L58:
                com.amazon.rabbit.android.data.location.DistanceUnit r1 = com.amazon.rabbit.android.data.location.DistanceUnit.KILOMETERS
                return r1
            L5b:
                java.lang.String r1 = "METERS"
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L66
            L63:
                com.amazon.rabbit.android.data.location.DistanceUnit r1 = com.amazon.rabbit.android.data.location.DistanceUnit.METERS
                return r1
            L66:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Unknown enum value: "
                java.lang.String r2 = r0.concat(r2)
                r1.<init>(r2)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazon.rabbit.android.data.location.DistanceUnit.Companion.forValue(java.lang.String):com.amazon.rabbit.android.data.location.DistanceUnit");
        }

        @JvmStatic
        public final DistanceUnit getDefault(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getResources().getString(R.string.distance_unit);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return forValue(string);
        }
    }

    DistanceUnit(String str, int i2, double d2) {
        this.unit = str;
        this.pluralRes = i2;
        this.meters = d2;
    }

    @JvmStatic
    public static final DistanceUnit forValue(String str) {
        return INSTANCE.forValue(str);
    }

    @JvmStatic
    public static final DistanceUnit getDefault(Context context) {
        return INSTANCE.getDefault(context);
    }

    public static EnumEntries<DistanceUnit> getEntries() {
        return $ENTRIES;
    }
}
