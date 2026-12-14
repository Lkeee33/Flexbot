package androidx.constraintlayout.core.dsl;

import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.TypedValues;

/* JADX INFO: loaded from: classes13.dex */
public class KeyPosition extends Keys {
    private int mFrame;
    private String mTarget;
    private String mTransitionEasing = null;
    private float mPercentWidth = Float.NaN;
    private float mPercentHeight = Float.NaN;
    private float mPercentX = Float.NaN;
    private float mPercentY = Float.NaN;
    private Type mPositionType = Type.CARTESIAN;

    public enum Type {
        CARTESIAN,
        SCREEN,
        PATH
    }

    public KeyPosition(String str, int i2) {
        this.mTarget = null;
        this.mFrame = 0;
        this.mTarget = str;
        this.mFrame = i2;
    }

    public int getFrames() {
        return this.mFrame;
    }

    public float getPercentHeight() {
        return this.mPercentHeight;
    }

    public float getPercentWidth() {
        return this.mPercentWidth;
    }

    public float getPercentX() {
        return this.mPercentX;
    }

    public float getPercentY() {
        return this.mPercentY;
    }

    public Type getPositionType() {
        return this.mPositionType;
    }

    public String getTarget() {
        return this.mTarget;
    }

    public String getTransitionEasing() {
        return this.mTransitionEasing;
    }

    public void setFrames(int i2) {
        this.mFrame = i2;
    }

    public void setPercentHeight(float f2) {
        this.mPercentHeight = f2;
    }

    public void setPercentWidth(float f2) {
        this.mPercentWidth = f2;
    }

    public void setPercentX(float f2) {
        this.mPercentX = f2;
    }

    public void setPercentY(float f2) {
        this.mPercentY = f2;
    }

    public void setPositionType(Type type) {
        this.mPositionType = type;
    }

    public void setTarget(String str) {
        this.mTarget = str;
    }

    public void setTransitionEasing(String str) {
        this.mTransitionEasing = str;
    }

    public String toString() {
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m("KeyPositions:{\n");
        append(sbM, TypedValues.AttributesType.S_TARGET, this.mTarget);
        sbM.append("frame:");
        sbM.append(this.mFrame);
        sbM.append(",\n");
        if (this.mPositionType != null) {
            sbM.append("type:'");
            sbM.append(this.mPositionType);
            sbM.append("',\n");
        }
        append(sbM, "easing", this.mTransitionEasing);
        append(sbM, "percentX", this.mPercentX);
        append(sbM, "percentY", this.mPercentY);
        append(sbM, "percentWidth", this.mPercentWidth);
        append(sbM, "percentHeight", this.mPercentHeight);
        sbM.append("},\n");
        return sbM.toString();
    }
}
