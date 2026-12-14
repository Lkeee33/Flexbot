package org.bouncycastle.pqc.crypto.bike;

import com.amazon.rabbit.android.error.ErrorCode;
import org.bouncycastle.pqc.crypto.KEMParameters;

/* JADX INFO: loaded from: classes21.dex */
public class BIKEParameters implements KEMParameters {
    public static final BIKEParameters bike128 = new BIKEParameters("bike128", 12323, 142, 134, 256, 5, 3, 128);
    public static final BIKEParameters bike192 = new BIKEParameters("bike192", 24659, 206, 199, 256, 5, 3, 192);
    public static final BIKEParameters bike256 = new BIKEParameters("bike256", 40973, 274, ErrorCode.TE_FRAT_SUBMIT_SURVEY_FEEDBACK, 256, 5, 3, 256);
    private BIKEEngine bikeEngine;
    private final int defaultKeySize;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9425l;
    private String name;
    private int nbIter;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9426r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f9427t;
    private int tau;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9428w;

    private BIKEParameters(String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.name = str;
        this.f9426r = i2;
        this.f9428w = i3;
        this.f9427t = i4;
        this.f9425l = i5;
        this.nbIter = i6;
        this.tau = i7;
        this.defaultKeySize = i8;
        this.bikeEngine = new BIKEEngine(i2, i3, i4, i5, i6, i7);
    }

    public BIKEEngine getEngine() {
        return this.bikeEngine;
    }

    public int getL() {
        return this.f9425l;
    }

    public int getLByte() {
        return this.f9425l / 8;
    }

    public String getName() {
        return this.name;
    }

    public int getNbIter() {
        return this.nbIter;
    }

    public int getR() {
        return this.f9426r;
    }

    public int getRByte() {
        return (this.f9426r + 7) / 8;
    }

    public int getSessionKeySize() {
        return this.defaultKeySize;
    }

    public int getT() {
        return this.f9427t;
    }

    public int getTau() {
        return this.tau;
    }

    public int getW() {
        return this.f9428w;
    }
}
