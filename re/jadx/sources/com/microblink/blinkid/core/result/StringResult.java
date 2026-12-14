package com.microblink.blinkid.core.result;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class StringResult {
    public static final Companion Companion = new Companion(0);
    public final Rectangle[] locations;
    public final ScanningSide[] sides;
    public final String[] values;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0082 ¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/microblink/blinkid/core/result/StringResult$Companion;", "", "<init>", "()V", "", "nativePointer", "", "sides", "", "locations", "", "filled", "", "", "nativeGetStringResult", "(J[I[F[Z)[Ljava/lang/String;", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native String[] nativeGetStringResult(long nativePointer, int[] sides, float[] locations, boolean[] filled);

        public final StringResult fromStringResultPointer$blinkid_core_distribute(long j2) {
            int[] iArr;
            boolean[] zArr;
            float[] fArr;
            String[] strArrNativeGetStringResult;
            Rectangle rectangle;
            if (j2 == 0 || (strArrNativeGetStringResult = nativeGetStringResult(j2, (iArr = new int[4]), (fArr = new float[16]), (zArr = new boolean[4]))) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(4);
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = iArr[i2];
                arrayList.add(i3 != -1 ? ScanningSide.getEntries().get(i3) : null);
            }
            ScanningSide[] scanningSideArr = (ScanningSide[]) arrayList.toArray(new ScanningSide[0]);
            Rectangle[] rectangleArr = new Rectangle[4];
            for (int i4 = 0; i4 < 4; i4++) {
                if (zArr[i4]) {
                    int i5 = i4 * 4;
                    rectangle = new Rectangle(fArr[i5], fArr[i5 + 1], fArr[i5 + 2], fArr[i5 + 3]);
                } else {
                    rectangle = null;
                }
                rectangleArr[i4] = rectangle;
            }
            return new StringResult(strArrNativeGetStringResult, rectangleArr, scanningSideArr);
        }
    }

    public StringResult(String[] values, Rectangle[] locations, ScanningSide[] sides) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(locations, "locations");
        Intrinsics.checkNotNullParameter(sides, "sides");
        this.values = values;
        this.locations = locations;
        this.sides = sides;
    }

    public static StringResult copy$default(StringResult stringResult, String[] values, Rectangle[] locations, ScanningSide[] sides, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            values = stringResult.values;
        }
        if ((i2 & 2) != 0) {
            locations = stringResult.locations;
        }
        if ((i2 & 4) != 0) {
            sides = stringResult.sides;
        }
        stringResult.getClass();
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(locations, "locations");
        Intrinsics.checkNotNullParameter(sides, "sides");
        return new StringResult(values, locations, sides);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StringResult)) {
            return false;
        }
        StringResult stringResult = (StringResult) obj;
        return Intrinsics.areEqual(this.values, stringResult.values) && Intrinsics.areEqual(this.locations, stringResult.locations) && Intrinsics.areEqual(this.sides, stringResult.sides);
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.locations) + (Arrays.hashCode(this.values) * 31)) * 31) + Arrays.hashCode(this.sides);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StringResult(values=");
        sb.append(Arrays.toString(this.values));
        sb.append(", locations=");
        sb.append(Arrays.toString(this.locations));
        sb.append(", sides=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', Arrays.toString(this.sides), sb);
    }
}
