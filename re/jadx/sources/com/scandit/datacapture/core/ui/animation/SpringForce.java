package com.scandit.datacapture.core.ui.animation;

/* JADX INFO: loaded from: classes19.dex */
public final class SpringForce {
    public static final float DAMPING_RATIO_HIGH_BOUNCY = 0.2f;
    public static final float DAMPING_RATIO_LOW_BOUNCY = 0.75f;
    public static final float DAMPING_RATIO_MEDIUM_BOUNCY = 0.5f;
    public static final float DAMPING_RATIO_NO_BOUNCY = 1.0f;
    public static final float STIFFNESS_HIGH = 10000.0f;
    public static final float STIFFNESS_LOW = 200.0f;
    public static final float STIFFNESS_MEDIUM = 1500.0f;
    public static final float STIFFNESS_VERY_LOW = 50.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f7431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f7432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f7434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f7435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f7436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f7437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f7438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f7439i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f7440j;

    public SpringForce() {
        this.f7431a = Math.sqrt(1500.0d);
        this.f7432b = 1.0d;
        this.f7433c = false;
        this.f7439i = Double.MAX_VALUE;
        this.f7440j = new t();
    }

    public SpringForce(float f2) {
        this.f7431a = Math.sqrt(1500.0d);
        this.f7432b = 1.0d;
        this.f7433c = false;
        this.f7440j = new t();
        this.f7439i = f2;
    }

    public final t a(double d2, double d3, long j2) {
        double dSin;
        double dCos;
        if (!this.f7433c) {
            if (this.f7439i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d4 = this.f7432b;
            if (d4 > 1.0d) {
                double d5 = this.f7431a;
                this.f7436f = (Math.sqrt((d4 * d4) - 1.0d) * d5) + ((-d4) * d5);
                double d6 = this.f7432b;
                double d7 = this.f7431a;
                this.f7437g = ((-d6) * d7) - (Math.sqrt((d6 * d6) - 1.0d) * d7);
            } else if (d4 >= 0.0d && d4 < 1.0d) {
                this.f7438h = Math.sqrt(1.0d - (d4 * d4)) * this.f7431a;
            }
            this.f7433c = true;
        }
        double d8 = j2 / 1000.0d;
        double d9 = d2 - this.f7439i;
        double d10 = this.f7432b;
        if (d10 > 1.0d) {
            double d11 = this.f7437g;
            double d12 = ((d11 * d9) - d3) / (d11 - this.f7436f);
            double d13 = d9 - d12;
            dSin = (Math.pow(2.718281828459045d, this.f7436f * d8) * d12) + (Math.pow(2.718281828459045d, d11 * d8) * d13);
            double d14 = this.f7437g;
            double dPow = Math.pow(2.718281828459045d, d14 * d8) * d13 * d14;
            double d15 = this.f7436f;
            dCos = (Math.pow(2.718281828459045d, d15 * d8) * d12 * d15) + dPow;
        } else if (d10 == 1.0d) {
            double d16 = this.f7431a;
            double d17 = (d16 * d9) + d3;
            double d18 = (d17 * d8) + d9;
            double dPow2 = Math.pow(2.718281828459045d, (-d16) * d8) * d18;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f7431a) * d8) * d18;
            double d19 = -this.f7431a;
            dCos = (Math.pow(2.718281828459045d, d19 * d8) * d17) + (dPow3 * d19);
            dSin = dPow2;
        } else {
            double d20 = 1.0d / this.f7438h;
            double d21 = this.f7431a;
            double d22 = ((d10 * d21 * d9) + d3) * d20;
            dSin = ((Math.sin(this.f7438h * d8) * d22) + (Math.cos(this.f7438h * d8) * d9)) * Math.pow(2.718281828459045d, (-d10) * d21 * d8);
            double d23 = this.f7431a;
            double d24 = this.f7432b;
            double d25 = (-d23) * dSin * d24;
            double dPow4 = Math.pow(2.718281828459045d, (-d24) * d23 * d8);
            double d26 = this.f7438h;
            double dSin2 = Math.sin(d26 * d8) * (-d26) * d9;
            double d27 = this.f7438h;
            dCos = (((Math.cos(d27 * d8) * d22 * d27) + dSin2) * dPow4) + d25;
        }
        float f2 = (float) (dSin + this.f7439i);
        t tVar = this.f7440j;
        tVar.f7452a = f2;
        tVar.f7453b = (float) dCos;
        return tVar;
    }
}
