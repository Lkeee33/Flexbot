package androidx.core.view;

import android.graphics.Point;
import android.view.RoundedCorner;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes13.dex */
public final class RoundedCornerCompat {
    public static final int POSITION_BOTTOM_LEFT = 3;
    public static final int POSITION_BOTTOM_RIGHT = 2;
    public static final int POSITION_TOP_LEFT = 0;
    public static final int POSITION_TOP_RIGHT = 1;
    private final Point mCenter;
    private final int mPosition;
    private final int mRadius;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface Position {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public RoundedCornerCompat(int i2, int i3, int i4, int i5) {
        this.mPosition = i2;
        this.mRadius = i3;
        this.mCenter = new Point(i4, i5);
    }

    private RoundedCornerCompat(int i2, int i3, Point point) {
        this(i2, i3, point.x, point.y);
    }

    private String getPositionString(int i2) {
        if (i2 == 0) {
            return "TopLeft";
        }
        if (i2 == 1) {
            return "TopRight";
        }
        if (i2 != 2) {
            return i2 != 3 ? "Invalid" : "BottomLeft";
        }
        return "BottomRight";
    }

    private static int toCompatPosition(int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                if (i2 == 3) {
                    return 3;
                }
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid position: "));
            }
        }
        return i3;
    }

    public static int toPlatformPosition(int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                if (i2 == 3) {
                    return 3;
                }
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid position: "));
            }
        }
        return i3;
    }

    @RequiresApi(31)
    public static RoundedCorner toPlatformRoundedCorner(RoundedCornerCompat roundedCornerCompat) {
        if (roundedCornerCompat != null) {
            return new RoundedCorner(toPlatformPosition(roundedCornerCompat.getPosition()), roundedCornerCompat.getRadius(), roundedCornerCompat.getCenterX(), roundedCornerCompat.getCenterY());
        }
        return null;
    }

    @RequiresApi(31)
    public static RoundedCornerCompat toRoundedCornerCompat(RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            return new RoundedCornerCompat(toCompatPosition(roundedCorner.getPosition()), roundedCorner.getRadius(), roundedCorner.getCenter());
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RoundedCornerCompat) {
            RoundedCornerCompat roundedCornerCompat = (RoundedCornerCompat) obj;
            if (this.mPosition == roundedCornerCompat.mPosition && this.mRadius == roundedCornerCompat.mRadius && this.mCenter.equals(roundedCornerCompat.mCenter)) {
                return true;
            }
        }
        return false;
    }

    public Point getCenter() {
        return new Point(this.mCenter);
    }

    public int getCenterX() {
        return this.mCenter.x;
    }

    public int getCenterY() {
        return this.mCenter.y;
    }

    public int getPosition() {
        return this.mPosition;
    }

    public int getRadius() {
        return this.mRadius;
    }

    public int hashCode() {
        return this.mCenter.hashCode() + (((this.mPosition * 31) + this.mRadius) * 31);
    }

    public String toString() {
        return "RoundedCornerCompat{position=" + getPositionString(this.mPosition) + ", radius=" + this.mRadius + ", center=" + this.mCenter + AbstractJsonLexerKt.END_OBJ;
    }
}
