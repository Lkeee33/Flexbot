package com.amazon.driversafety.telematics.math;

import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.amazon.driversafety.telematics.CircularArray;
import com.amazon.driversafety.telematics.ExtensionsKt;
import com.amazon.driversafety.telematics.ReferenceFrame;
import com.amazon.driversafety.telematics.positioning.Coordinate;
import com.amazon.geo.mapsv2.internal.ActionJournalCrashListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.math3.analysis.interpolation.SplineInterpolator;
import org.apache.commons.math3.analysis.polynomials.PolynomialFunction;
import org.apache.commons.math3.analysis.polynomials.PolynomialSplineFunction;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.NumberIsTooSmallException;
import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.euclidean.threed.Vector3D;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import org.apache.commons.math3.util.MathArrays;

/* JADX INFO: compiled from: VectorOperations.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0007\u001a\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b\u001a\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t\u001a\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n\u001a\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0000¢\u0006\u0002\u0010\u000e\u001a\n\u0010\u000f\u001a\u00020\u0010*\u00020\u0006\u001a\n\u0010\u0011\u001a\u00020\u0012*\u00020\u0007\u001a\n\u0010\u0013\u001a\u00020\u0006*\u00020\u0010\u001a\n\u0010\u0014\u001a\u00020\u0007*\u00020\u0012\u001a\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\r*\b\u0012\u0004\u0012\u00020\u00060\r\u001a\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\r*\b\u0012\u0004\u0012\u00020\u00070\r\u001a$\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0002\u001a*\u0010\u001b\u001a\u00020\u00012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\u0006\u0010\u001e\u001a\u00020\u0001\u001a*\u0010\u001f\u001a\u00020\u00102\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\u0006\u0010\u001e\u001a\u00020\u0001\u001a*\u0010 \u001a\u00020\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u0006\u0010\u001e\u001a\u00020\u0001\u001a4\u0010!\u001a\u00020\u00012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\"2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&H\u0000\u001a4\u0010!\u001a\u00020\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\"2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&H\u0000\u001a4\u0010!\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\"2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"EPSILON", "", "approximatelyEquals", "", "lhs", "rhs", "Lcom/amazon/driversafety/telematics/math/Double2;", "Lcom/amazon/driversafety/telematics/math/Double3;", "Lcom/amazon/driversafety/telematics/positioning/Coordinate;", "Lcom/amazon/driversafety/telematics/math/Quaternion;", "Lcom/amazon/driversafety/telematics/ReferenceFrame;", "variance", "data", "", "(Ljava/util/List;)Ljava/lang/Double;", "asVector2D", "Lorg/apache/commons/math3/geometry/euclidean/twod/Vector2D;", "asVector3D", "Lorg/apache/commons/math3/geometry/euclidean/threed/Vector3D;", "asDouble2", "asDouble3", "toVector2DList", "toVector3DList", "createSpline", "Lorg/apache/commons/math3/analysis/polynomials/PolynomialSplineFunction;", "axis1", "axis2", "interpolateFromSpline", "fixedAxis", "values", "onFixedAxis", "interpolateFromSpline2", "interpolateFromSpline3", "computeSpline", "Lcom/amazon/driversafety/telematics/CircularArray;", "times", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "index", "", "DriverSafetyTelemetryAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VectorOperationsKt {
    public static final double EPSILON = 1.0E-4d;

    public static final boolean approximatelyEquals(double d2, double d3) {
        return Math.abs(d2 - d3) < 1.0E-4d;
    }

    public static final boolean approximatelyEquals(ReferenceFrame lhs, ReferenceFrame rhs) {
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return approximatelyEquals(lhs.getUp(), rhs.getUp()) && approximatelyEquals(lhs.getForward(), rhs.getForward()) && approximatelyEquals(lhs.getRight(), rhs.getRight());
    }

    public static final boolean approximatelyEquals(Double2 lhs, Double2 rhs) {
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return approximatelyEquals(lhs.getX(), rhs.getX()) && approximatelyEquals(lhs.getY(), rhs.getY());
    }

    public static final boolean approximatelyEquals(Double3 lhs, Double3 rhs) {
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return approximatelyEquals(lhs.getX(), rhs.getX()) && approximatelyEquals(lhs.getY(), rhs.getY()) && approximatelyEquals(lhs.getZ(), rhs.getZ());
    }

    public static final boolean approximatelyEquals(Quaternion lhs, Quaternion rhs) {
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return approximatelyEquals(lhs.getX(), rhs.getX()) && approximatelyEquals(lhs.getY(), rhs.getY()) && approximatelyEquals(lhs.getZ(), rhs.getZ()) && approximatelyEquals(lhs.getW(), rhs.getW());
    }

    public static final boolean approximatelyEquals(Coordinate lhs, Coordinate rhs) {
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return approximatelyEquals(lhs.getLatitude(), rhs.getLatitude()) && approximatelyEquals(lhs.getLongitude(), rhs.getLongitude()) && approximatelyEquals(lhs.getAltitude(), rhs.getAltitude());
    }

    public static final Double2 asDouble2(Vector2D vector2D) {
        Intrinsics.checkNotNullParameter(vector2D, "<this>");
        return new Double2(vector2D.f9039x, vector2D.f9040y);
    }

    public static final Double3 asDouble3(Vector3D vector3D) {
        Intrinsics.checkNotNullParameter(vector3D, "<this>");
        return new Double3(vector3D.f9036x, vector3D.f9037y, vector3D.f9038z);
    }

    public static final Vector2D asVector2D(Double2 double2) {
        Intrinsics.checkNotNullParameter(double2, "<this>");
        return new Vector2D(double2.getX(), double2.getY());
    }

    public static final Vector3D asVector3D(Double3 double3) {
        Intrinsics.checkNotNullParameter(double3, "<this>");
        return new Vector3D(double3.getX(), double3.getY(), double3.getZ());
    }

    public static final double computeSpline(CircularArray<Double> values, CircularArray<Double> times, double d2, int i2) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(times, "times");
        int i3 = i2 - 1;
        Double d3 = times.get(i3);
        Intrinsics.checkNotNullExpressionValue(d3, "get(...)");
        double dDoubleValue = d2 - d3.doubleValue();
        double dDoubleValue2 = times.get(i2).doubleValue();
        Double d4 = times.get(i3);
        Intrinsics.checkNotNullExpressionValue(d4, "get(...)");
        double dDoubleValue3 = dDoubleValue / (dDoubleValue2 - d4.doubleValue());
        double d5 = dDoubleValue3 * dDoubleValue3;
        double d6 = d5 * dDoubleValue3;
        if (i2 == 1) {
            double d7 = 3.0d * d5;
            double d8 = ((d6 * 2.0d) - d7) + 1.0d;
            double d9 = ((d6 - (d5 * 2.0d)) + dDoubleValue3) * 0.5d;
            double d10 = (d6 - d5) * 2.0d;
            int i4 = i2 + 1;
            double dDoubleValue4 = times.get(i4).doubleValue();
            Double d11 = times.get(i2);
            Intrinsics.checkNotNullExpressionValue(d11, "get(...)");
            double dDoubleValue5 = (dDoubleValue4 - d11.doubleValue()) * d10;
            double dDoubleValue6 = times.get(i4).doubleValue();
            Double d12 = times.get(i3);
            Intrinsics.checkNotNullExpressionValue(d12, "get(...)");
            double dDoubleValue7 = (dDoubleValue5 / (dDoubleValue6 - d12.doubleValue())) * 0.5d;
            double d13 = (d6 * (-2.0d)) + d7;
            double dDoubleValue8 = values.get(i3).doubleValue() * d8;
            double dDoubleValue9 = values.get(i2).doubleValue();
            Double d14 = values.get(i3);
            Intrinsics.checkNotNullExpressionValue(d14, "get(...)");
            double dDoubleValue10 = (dDoubleValue9 - d14.doubleValue()) * d9;
            double dDoubleValue11 = values.get(i4).doubleValue();
            Double d15 = values.get(i3);
            Intrinsics.checkNotNullExpressionValue(d15, "get(...)");
            return dDoubleValue8 + dDoubleValue10 + ((dDoubleValue11 - d15.doubleValue()) * dDoubleValue7) + (values.get(i2).doubleValue() * d13);
        }
        if (i2 == times.size() - 1) {
            double d16 = 3.0d * d5;
            double d17 = ((d6 * 2.0d) - d16) + 1.0d;
            double d18 = ((d6 - (d5 * 2.0d)) + dDoubleValue3) * 2.0d;
            double dDoubleValue12 = times.get(i3).doubleValue();
            int i5 = i2 - 2;
            Double d19 = times.get(i5);
            Intrinsics.checkNotNullExpressionValue(d19, "get(...)");
            double dDoubleValue13 = (dDoubleValue12 - d19.doubleValue()) * d18;
            double dDoubleValue14 = times.get(i2).doubleValue();
            Double d20 = times.get(i5);
            Intrinsics.checkNotNullExpressionValue(d20, "get(...)");
            double dDoubleValue15 = (dDoubleValue13 / (dDoubleValue14 - d20.doubleValue())) * 0.5d;
            double d21 = (d6 - d5) * 0.5d;
            double d22 = (d6 * (-2.0d)) + d16;
            double dDoubleValue16 = values.get(i3).doubleValue() * d17;
            double dDoubleValue17 = values.get(i2).doubleValue();
            Double d23 = values.get(i5);
            Intrinsics.checkNotNullExpressionValue(d23, "get(...)");
            double dDoubleValue18 = (dDoubleValue17 - d23.doubleValue()) * dDoubleValue15;
            double dDoubleValue19 = values.get(i2).doubleValue();
            Double d24 = values.get(i3);
            Intrinsics.checkNotNullExpressionValue(d24, "get(...)");
            return dDoubleValue16 + dDoubleValue18 + ((dDoubleValue19 - d24.doubleValue()) * d21) + (values.get(i2).doubleValue() * d22);
        }
        double d25 = 3.0d * d5;
        double d26 = ((d6 - (d5 * 2.0d)) + dDoubleValue3) * 2.0d;
        double dDoubleValue20 = times.get(i3).doubleValue();
        int i6 = i2 - 2;
        Double d27 = times.get(i6);
        Intrinsics.checkNotNullExpressionValue(d27, "get(...)");
        double dDoubleValue21 = (dDoubleValue20 - d27.doubleValue()) * d26;
        double dDoubleValue22 = times.get(i2).doubleValue();
        Double d28 = times.get(i6);
        Intrinsics.checkNotNullExpressionValue(d28, "get(...)");
        double dDoubleValue23 = (dDoubleValue21 / (dDoubleValue22 - d28.doubleValue())) * 0.5d;
        int i7 = i2 + 1;
        double dDoubleValue24 = times.get(i7).doubleValue();
        Double d29 = times.get(i2);
        Intrinsics.checkNotNullExpressionValue(d29, "get(...)");
        double dDoubleValue25 = (dDoubleValue24 - d29.doubleValue()) * (d6 - d5) * 2.0d;
        double dDoubleValue26 = times.get(i7).doubleValue();
        Double d30 = times.get(i3);
        Intrinsics.checkNotNullExpressionValue(d30, "get(...)");
        double dDoubleValue27 = (dDoubleValue25 / (dDoubleValue26 - d30.doubleValue())) * 0.5d;
        double dDoubleValue28 = values.get(i3).doubleValue() * (((d6 * 2.0d) - d25) + 1.0d);
        double dDoubleValue29 = values.get(i2).doubleValue();
        Double d31 = values.get(i6);
        Intrinsics.checkNotNullExpressionValue(d31, "get(...)");
        double dDoubleValue30 = (dDoubleValue29 - d31.doubleValue()) * dDoubleValue23;
        double dDoubleValue31 = values.get(i7).doubleValue();
        Double d32 = values.get(i3);
        Intrinsics.checkNotNullExpressionValue(d32, "get(...)");
        return dDoubleValue28 + dDoubleValue30 + ((dDoubleValue31 - d32.doubleValue()) * dDoubleValue27) + (values.get(i2).doubleValue() * ((d6 * (-2.0d)) + d25));
    }

    /* JADX INFO: renamed from: computeSpline, reason: collision with other method in class */
    public static final Double2 m11575computeSpline(CircularArray<Double2> values, CircularArray<Double> times, double d2, int i2) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(times, "times");
        int i3 = i2 - 1;
        Double d3 = times.get(i3);
        Intrinsics.checkNotNullExpressionValue(d3, "get(...)");
        double dDoubleValue = d2 - d3.doubleValue();
        double dDoubleValue2 = times.get(i2).doubleValue();
        Double d4 = times.get(i3);
        Intrinsics.checkNotNullExpressionValue(d4, "get(...)");
        double dDoubleValue3 = dDoubleValue / (dDoubleValue2 - d4.doubleValue());
        double d5 = dDoubleValue3 * dDoubleValue3;
        double d6 = d5 * dDoubleValue3;
        if (i2 == 1) {
            double d7 = 3.0d * d5;
            double d8 = ((d6 * 2.0d) - d7) + 1.0d;
            double d9 = ((d6 - (d5 * 2.0d)) + dDoubleValue3) * 0.5d;
            double d10 = (d6 - d5) * 2.0d;
            int i4 = i2 + 1;
            double dDoubleValue4 = times.get(i4).doubleValue();
            Double d11 = times.get(i2);
            Intrinsics.checkNotNullExpressionValue(d11, "get(...)");
            double dDoubleValue5 = (dDoubleValue4 - d11.doubleValue()) * d10;
            double dDoubleValue6 = times.get(i4).doubleValue();
            Double d12 = times.get(i3);
            Intrinsics.checkNotNullExpressionValue(d12, "get(...)");
            double dDoubleValue7 = (dDoubleValue5 / (dDoubleValue6 - d12.doubleValue())) * 0.5d;
            double d13 = (d6 * (-2.0d)) + d7;
            Double2 double2 = values.get(i3);
            Double2 double3 = new Double2(double2.getX() * d8, double2.getY() * d8);
            Double2 double4 = values.get(i2);
            Double2 double5 = values.get(i3);
            Intrinsics.checkNotNullExpressionValue(double5, "get(...)");
            Double2 double6 = double5;
            Double2 double7 = new Double2(double4.getX() - double6.getX(), double4.getY() - double6.getY());
            Double2 double8 = new Double2(double7.getX() * d9, double7.getY() * d9);
            Double2 double9 = values.get(i4);
            Double2 double10 = values.get(i3);
            Intrinsics.checkNotNullExpressionValue(double10, "get(...)");
            Double2 double11 = double10;
            Double2 double12 = new Double2(double9.getX() - double11.getX(), double9.getY() - double11.getY());
            Double2 double13 = new Double2(double12.getX() * dDoubleValue7, double12.getY() * dDoubleValue7);
            Double2 double14 = values.get(i2);
            Double2 double15 = new Double2(double14.getX() * d13, double14.getY() * d13);
            Double2 double16 = new Double2(double8.getX() + double3.getX(), double8.getY() + double3.getY());
            Double2 double17 = new Double2(double13.getX() + double16.getX(), double13.getY() + double16.getY());
            return new Double2(double15.getX() + double17.getX(), double15.getY() + double17.getY());
        }
        if (i2 == times.size() - 1) {
            double d14 = 3.0d * d5;
            double d15 = ((d6 * 2.0d) - d14) + 1.0d;
            double d16 = ((d6 - (d5 * 2.0d)) + dDoubleValue3) * 2.0d;
            double dDoubleValue8 = times.get(i3).doubleValue();
            int i5 = i2 - 2;
            Double d17 = times.get(i5);
            Intrinsics.checkNotNullExpressionValue(d17, "get(...)");
            double dDoubleValue9 = (dDoubleValue8 - d17.doubleValue()) * d16;
            double dDoubleValue10 = times.get(i2).doubleValue();
            Double d18 = times.get(i5);
            Intrinsics.checkNotNullExpressionValue(d18, "get(...)");
            double dDoubleValue11 = (dDoubleValue9 / (dDoubleValue10 - d18.doubleValue())) * 0.5d;
            double d19 = (d6 - d5) * 0.5d;
            double d20 = (d6 * (-2.0d)) + d14;
            Double2 double18 = values.get(i3);
            Double2 double19 = new Double2(double18.getX() * d15, d15 * double18.getY());
            Double2 double20 = values.get(i2);
            Double2 double21 = values.get(i5);
            Intrinsics.checkNotNullExpressionValue(double21, "get(...)");
            Double2 double22 = double21;
            Double2 double23 = new Double2(double20.getX() - double22.getX(), double20.getY() - double22.getY());
            Double2 double24 = new Double2(double23.getX() * dDoubleValue11, double23.getY() * dDoubleValue11);
            Double2 double25 = values.get(i2);
            Double2 double26 = values.get(i3);
            Intrinsics.checkNotNullExpressionValue(double26, "get(...)");
            Double2 double27 = double26;
            Double2 double28 = new Double2(double25.getX() - double27.getX(), double25.getY() - double27.getY());
            Double2 double29 = new Double2(double28.getX() * d19, double28.getY() * d19);
            Double2 double30 = values.get(i2);
            Double2 double31 = new Double2(double30.getX() * d20, double30.getY() * d20);
            Double2 double32 = new Double2(double24.getX() + double19.getX(), double24.getY() + double19.getY());
            Double2 double33 = new Double2(double29.getX() + double32.getX(), double29.getY() + double32.getY());
            return new Double2(double31.getX() + double33.getX(), double31.getY() + double33.getY());
        }
        double d21 = 3.0d * d5;
        double d22 = ((d6 * 2.0d) - d21) + 1.0d;
        double d23 = ((d6 - (d5 * 2.0d)) + dDoubleValue3) * 2.0d;
        double dDoubleValue12 = times.get(i3).doubleValue();
        int i6 = i2 - 2;
        Double d24 = times.get(i6);
        Intrinsics.checkNotNullExpressionValue(d24, "get(...)");
        double dDoubleValue13 = (dDoubleValue12 - d24.doubleValue()) * d23;
        double dDoubleValue14 = times.get(i2).doubleValue();
        Double d25 = times.get(i6);
        Intrinsics.checkNotNullExpressionValue(d25, "get(...)");
        double dDoubleValue15 = (dDoubleValue13 / (dDoubleValue14 - d25.doubleValue())) * 0.5d;
        int i7 = i2 + 1;
        double dDoubleValue16 = times.get(i7).doubleValue();
        Double d26 = times.get(i2);
        Intrinsics.checkNotNullExpressionValue(d26, "get(...)");
        double dDoubleValue17 = (dDoubleValue16 - d26.doubleValue()) * (d6 - d5) * 2.0d;
        double dDoubleValue18 = times.get(i7).doubleValue();
        Double d27 = times.get(i3);
        Intrinsics.checkNotNullExpressionValue(d27, "get(...)");
        double dDoubleValue19 = (dDoubleValue17 / (dDoubleValue18 - d27.doubleValue())) * 0.5d;
        double d28 = (d6 * (-2.0d)) + d21;
        Double2 double34 = values.get(i3);
        Double2 double35 = new Double2(double34.getX() * d22, d22 * double34.getY());
        Double2 double36 = values.get(i2);
        Double2 double37 = values.get(i6);
        Intrinsics.checkNotNullExpressionValue(double37, "get(...)");
        Double2 double38 = double37;
        Double2 double39 = new Double2(double36.getX() - double38.getX(), double36.getY() - double38.getY());
        Double2 double40 = new Double2(double39.getX() * dDoubleValue15, double39.getY() * dDoubleValue15);
        Double2 double41 = values.get(i7);
        Double2 double42 = values.get(i3);
        Intrinsics.checkNotNullExpressionValue(double42, "get(...)");
        Double2 double43 = double42;
        Double2 double44 = new Double2(double41.getX() - double43.getX(), double41.getY() - double43.getY());
        Double2 double45 = new Double2(double44.getX() * dDoubleValue19, double44.getY() * dDoubleValue19);
        Double2 double46 = values.get(i2);
        Double2 double47 = new Double2(double46.getX() * d28, double46.getY() * d28);
        Double2 double48 = new Double2(double40.getX() + double35.getX(), double40.getY() + double35.getY());
        Double2 double49 = new Double2(double45.getX() + double48.getX(), double45.getY() + double48.getY());
        return new Double2(double47.getX() + double49.getX(), double47.getY() + double49.getY());
    }

    /* JADX INFO: renamed from: computeSpline, reason: collision with other method in class */
    public static final Double3 m11576computeSpline(CircularArray<Double3> values, CircularArray<Double> times, double d2, int i2) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(times, "times");
        int i3 = i2 - 1;
        Double d3 = times.get(i3);
        Intrinsics.checkNotNullExpressionValue(d3, "get(...)");
        double dDoubleValue = d2 - d3.doubleValue();
        double dDoubleValue2 = times.get(i2).doubleValue();
        Double d4 = times.get(i3);
        Intrinsics.checkNotNullExpressionValue(d4, "get(...)");
        double dDoubleValue3 = dDoubleValue / (dDoubleValue2 - d4.doubleValue());
        double d5 = dDoubleValue3 * dDoubleValue3;
        double d6 = d5 * dDoubleValue3;
        if (i2 == 1) {
            double d7 = 3.0d * d5;
            double d8 = ((d6 * 2.0d) - d7) + 1.0d;
            double d9 = ((d6 - (d5 * 2.0d)) + dDoubleValue3) * 0.5d;
            double d10 = (d6 - d5) * 2.0d;
            int i4 = i2 + 1;
            double dDoubleValue4 = times.get(i4).doubleValue();
            Double d11 = times.get(i2);
            Intrinsics.checkNotNullExpressionValue(d11, "get(...)");
            double dDoubleValue5 = (dDoubleValue4 - d11.doubleValue()) * d10;
            double dDoubleValue6 = times.get(i4).doubleValue();
            Double d12 = times.get(i3);
            Intrinsics.checkNotNullExpressionValue(d12, "get(...)");
            double dDoubleValue7 = (dDoubleValue5 / (dDoubleValue6 - d12.doubleValue())) * 0.5d;
            double d13 = (d6 * (-2.0d)) + d7;
            Double3 double3 = values.get(i3);
            Double3 double4 = new Double3(double3.getX() * d8, double3.getY() * d8, double3.getZ() * d8);
            Double3 double5 = values.get(i2);
            Double3 double6 = values.get(i3);
            Intrinsics.checkNotNullExpressionValue(double6, "get(...)");
            Double3 double7 = double6;
            Double3 double8 = new Double3(double5.getX() - double7.getX(), double5.getY() - double7.getY(), double5.getZ() - double7.getZ());
            Double3 double9 = new Double3(double8.getX() * d9, double8.getY() * d9, double8.getZ() * d9);
            Double3 double10 = values.get(i4);
            Double3 double11 = values.get(i3);
            Intrinsics.checkNotNullExpressionValue(double11, "get(...)");
            Double3 double12 = double11;
            Double3 double13 = new Double3(double10.getX() - double12.getX(), double10.getY() - double12.getY(), double10.getZ() - double12.getZ());
            Double3 double14 = new Double3(double13.getX() * dDoubleValue7, double13.getY() * dDoubleValue7, double13.getZ() * dDoubleValue7);
            Double3 double15 = values.get(i2);
            Double3 double16 = new Double3(double15.getX() * d13, double15.getY() * d13, double15.getZ() * d13);
            Double3 double17 = new Double3(double4.getX() + double9.getX(), double4.getY() + double9.getY(), double4.getZ() + double9.getZ());
            Double3 double18 = new Double3(double17.getX() + double14.getX(), double17.getY() + double14.getY(), double17.getZ() + double14.getZ());
            return new Double3(double18.getX() + double16.getX(), double18.getY() + double16.getY(), double16.getZ() + double18.getZ());
        }
        if (i2 == times.size() - 1) {
            double d14 = 3.0d * d5;
            double d15 = ((d6 * 2.0d) - d14) + 1.0d;
            double d16 = ((d6 - (d5 * 2.0d)) + dDoubleValue3) * 2.0d;
            double dDoubleValue8 = times.get(i3).doubleValue();
            int i5 = i2 - 2;
            Double d17 = times.get(i5);
            Intrinsics.checkNotNullExpressionValue(d17, "get(...)");
            double dDoubleValue9 = (dDoubleValue8 - d17.doubleValue()) * d16;
            double dDoubleValue10 = times.get(i2).doubleValue();
            Double d18 = times.get(i5);
            Intrinsics.checkNotNullExpressionValue(d18, "get(...)");
            double dDoubleValue11 = (dDoubleValue9 / (dDoubleValue10 - d18.doubleValue())) * 0.5d;
            double d19 = (d6 - d5) * 0.5d;
            double d20 = (d6 * (-2.0d)) + d14;
            Double3 double19 = values.get(i3);
            Double3 double20 = new Double3(double19.getX() * d15, double19.getY() * d15, double19.getZ() * d15);
            Double3 double21 = values.get(i2);
            Double3 double22 = values.get(i5);
            Intrinsics.checkNotNullExpressionValue(double22, "get(...)");
            Double3 double23 = double22;
            Double3 double24 = new Double3(double21.getX() - double23.getX(), double21.getY() - double23.getY(), double21.getZ() - double23.getZ());
            Double3 double25 = new Double3(double24.getX() * dDoubleValue11, double24.getY() * dDoubleValue11, double24.getZ() * dDoubleValue11);
            Double3 double26 = values.get(i2);
            Double3 double27 = values.get(i3);
            Intrinsics.checkNotNullExpressionValue(double27, "get(...)");
            Double3 double28 = double27;
            Double3 double29 = new Double3(double26.getX() - double28.getX(), double26.getY() - double28.getY(), double26.getZ() - double28.getZ());
            Double3 double30 = new Double3(double29.getX() * d19, double29.getY() * d19, double29.getZ() * d19);
            Double3 double31 = values.get(i2);
            Double3 double32 = new Double3(double31.getX() * d20, double31.getY() * d20, double31.getZ() * d20);
            Double3 double33 = new Double3(double20.getX() + double25.getX(), double20.getY() + double25.getY(), double20.getZ() + double25.getZ());
            Double3 double34 = new Double3(double33.getX() + double30.getX(), double33.getY() + double30.getY(), double33.getZ() + double30.getZ());
            return new Double3(double34.getX() + double32.getX(), double34.getY() + double32.getY(), double32.getZ() + double34.getZ());
        }
        double d21 = 3.0d * d5;
        double d22 = ((d6 * 2.0d) - d21) + 1.0d;
        double d23 = ((d6 - (d5 * 2.0d)) + dDoubleValue3) * 2.0d;
        double dDoubleValue12 = times.get(i3).doubleValue();
        int i6 = i2 - 2;
        Double d24 = times.get(i6);
        Intrinsics.checkNotNullExpressionValue(d24, "get(...)");
        double dDoubleValue13 = (dDoubleValue12 - d24.doubleValue()) * d23;
        double dDoubleValue14 = times.get(i2).doubleValue();
        Double d25 = times.get(i6);
        Intrinsics.checkNotNullExpressionValue(d25, "get(...)");
        double dDoubleValue15 = (dDoubleValue13 / (dDoubleValue14 - d25.doubleValue())) * 0.5d;
        int i7 = i2 + 1;
        double dDoubleValue16 = times.get(i7).doubleValue();
        Double d26 = times.get(i2);
        Intrinsics.checkNotNullExpressionValue(d26, "get(...)");
        double dDoubleValue17 = (dDoubleValue16 - d26.doubleValue()) * (d6 - d5) * 2.0d;
        double dDoubleValue18 = times.get(i7).doubleValue();
        Double d27 = times.get(i3);
        Intrinsics.checkNotNullExpressionValue(d27, "get(...)");
        double dDoubleValue19 = (dDoubleValue17 / (dDoubleValue18 - d27.doubleValue())) * 0.5d;
        double d28 = (d6 * (-2.0d)) + d21;
        Double3 double35 = values.get(i3);
        Double3 double36 = new Double3(double35.getX() * d22, double35.getY() * d22, double35.getZ() * d22);
        Double3 double37 = values.get(i2);
        Double3 double38 = values.get(i6);
        Intrinsics.checkNotNullExpressionValue(double38, "get(...)");
        Double3 double39 = double38;
        Double3 double40 = new Double3(double37.getX() - double39.getX(), double37.getY() - double39.getY(), double37.getZ() - double39.getZ());
        Double3 double41 = new Double3(double40.getX() * dDoubleValue15, double40.getY() * dDoubleValue15, double40.getZ() * dDoubleValue15);
        Double3 double42 = values.get(i7);
        Double3 double43 = values.get(i3);
        Intrinsics.checkNotNullExpressionValue(double43, "get(...)");
        Double3 double44 = double43;
        Double3 double45 = new Double3(double42.getX() - double44.getX(), double42.getY() - double44.getY(), double42.getZ() - double44.getZ());
        Double3 double46 = new Double3(double45.getX() * dDoubleValue19, double45.getY() * dDoubleValue19, double45.getZ() * dDoubleValue19);
        Double3 double47 = values.get(i2);
        Double3 double48 = new Double3(double47.getX() * d28, double47.getY() * d28, double47.getZ() * d28);
        Double3 double49 = new Double3(double41.getX() + double36.getX(), double41.getY() + double36.getY(), double41.getZ() + double36.getZ());
        Double3 double50 = new Double3(double46.getX() + double49.getX(), double46.getY() + double49.getY(), double46.getZ() + double49.getZ());
        return new Double3(double48.getX() + double50.getX(), double48.getY() + double50.getY(), double48.getZ() + double50.getZ());
    }

    private static final PolynomialSplineFunction createSpline(List<Double> list, List<Double> list2) {
        new SplineInterpolator();
        double[] doubleArray = CollectionsKt___CollectionsKt.toDoubleArray(list);
        double[] doubleArray2 = CollectionsKt___CollectionsKt.toDoubleArray(list2);
        if (doubleArray.length != doubleArray2.length) {
            throw new DimensionMismatchException(doubleArray.length, doubleArray2.length);
        }
        if (doubleArray.length < 3) {
            throw new NumberIsTooSmallException((Localizable) LocalizedFormats.NUMBER_OF_POINTS, (Number) Integer.valueOf(doubleArray.length), (Number) 3);
        }
        int length = doubleArray.length;
        int i2 = length - 1;
        MathArrays.checkOrder(doubleArray);
        double[] dArr = new double[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i3 + 1;
            dArr[i3] = doubleArray[i4] - doubleArray[i3];
            i3 = i4;
        }
        double[] dArr2 = new double[i2];
        double[] dArr3 = new double[length];
        dArr2[0] = 0.0d;
        dArr3[0] = 0.0d;
        int i5 = 1;
        while (i5 < i2) {
            int i6 = i5 + 1;
            int i7 = i5 - 1;
            double d2 = ((doubleArray[i6] - doubleArray[i7]) * 2.0d) - (dArr[i7] * dArr2[i7]);
            dArr2[i5] = dArr[i5] / d2;
            double d3 = doubleArray2[i6];
            double d4 = dArr[i7];
            double d5 = (d3 * d4) - ((doubleArray[i6] - doubleArray[i7]) * doubleArray2[i5]);
            double d6 = doubleArray2[i7];
            double d7 = dArr[i5];
            dArr3[i5] = CanvasKt$$ExternalSyntheticOutline0.m(d4, dArr3[i7], (((d6 * d7) + d5) * 3.0d) / (d7 * d4), d2);
            i5 = i6;
        }
        double[] dArr4 = new double[i2];
        double[] dArr5 = new double[length];
        double[] dArr6 = new double[i2];
        dArr3[i2] = 0.0d;
        dArr5[i2] = 0.0d;
        for (int i8 = length - 2; i8 >= 0; i8--) {
            int i9 = i8 + 1;
            double d8 = dArr3[i8] - (dArr2[i8] * dArr5[i9]);
            dArr5[i8] = d8;
            double d9 = doubleArray2[i9] - doubleArray2[i8];
            double d10 = dArr[i8];
            dArr4[i8] = (d9 / d10) - ((((d8 * 2.0d) + dArr5[i9]) * d10) / 3.0d);
            dArr6[i8] = (dArr5[i9] - dArr5[i8]) / (dArr[i8] * 3.0d);
        }
        PolynomialFunction[] polynomialFunctionArr = new PolynomialFunction[i2];
        for (int i10 = 0; i10 < i2; i10++) {
            polynomialFunctionArr[i10] = new PolynomialFunction(new double[]{doubleArray2[i10], dArr4[i10], dArr5[i10], dArr6[i10]});
        }
        PolynomialSplineFunction polynomialSplineFunction = new PolynomialSplineFunction(doubleArray, polynomialFunctionArr);
        Intrinsics.checkNotNullExpressionValue(polynomialSplineFunction, "interpolate(...)");
        return polynomialSplineFunction;
    }

    public static final double interpolateFromSpline(List<Double> fixedAxis, List<Double> values, double d2) {
        Intrinsics.checkNotNullParameter(fixedAxis, "fixedAxis");
        Intrinsics.checkNotNullParameter(values, "values");
        return createSpline(fixedAxis, values).value(d2);
    }

    public static final Vector2D interpolateFromSpline2(List<Double> fixedAxis, List<? extends Vector2D> values, double d2) {
        Intrinsics.checkNotNullParameter(fixedAxis, "fixedAxis");
        Intrinsics.checkNotNullParameter(values, "values");
        List<? extends Vector2D> list = values;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Vector2D) it.next()).f9039x));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Double.valueOf(((Vector2D) it2.next()).f9040y));
        }
        return new Vector2D(createSpline(fixedAxis, arrayList).value(d2), createSpline(fixedAxis, arrayList2).value(d2));
    }

    public static final Vector3D interpolateFromSpline3(List<Double> fixedAxis, List<? extends Vector3D> values, double d2) {
        Intrinsics.checkNotNullParameter(fixedAxis, "fixedAxis");
        Intrinsics.checkNotNullParameter(values, "values");
        List<? extends Vector3D> list = values;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Vector3D) it.next()).f9036x));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Double.valueOf(((Vector3D) it2.next()).f9037y));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Double.valueOf(((Vector3D) it3.next()).f9038z));
        }
        return new Vector3D(createSpline(fixedAxis, arrayList).value(d2), createSpline(fixedAxis, arrayList2).value(d2), createSpline(fixedAxis, arrayList3).value(d2));
    }

    public static final List<Vector2D> toVector2DList(List<Double2> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Double2> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(asVector2D((Double2) it.next()));
        }
        return arrayList;
    }

    public static final List<Vector3D> toVector3DList(List<Double3> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Double3> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(asVector3D((Double3) it.next()));
        }
        return arrayList;
    }

    public static final Double variance(List<Double> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.size() < 2) {
            return null;
        }
        List<Double> list = data;
        double dAverageOfDouble = CollectionsKt___CollectionsKt.averageOfDouble(list);
        Iterator<T> it = list.iterator();
        double dPow = 0.0d;
        while (it.hasNext()) {
            dPow += Math.pow(((Number) it.next()).doubleValue() - dAverageOfDouble, 2);
        }
        return Double.valueOf(ExtensionsKt.rounded(dPow / (((double) data.size()) - 1.0d), 1));
    }
}
