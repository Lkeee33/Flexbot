package com.withpersona.sdk2.camera.feed;

import android.graphics.Rect;
import android.view.View;
import com.withpersona.sdk2.camera.CameraController;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraFeed.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CameraFeedKt {
    public static final void updateViewfinderRect(CameraFeed cameraFeed, CameraController cameraController, View pointOfInterestView) {
        Intrinsics.checkNotNullParameter(cameraFeed, "<this>");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(pointOfInterestView, "pointOfInterestView");
        int[] iArr = new int[2];
        pointOfInterestView.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        Rect rect = new Rect(i2, iArr[1], pointOfInterestView.getWidth() + i2, pointOfInterestView.getHeight() + iArr[1]);
        View previewView = cameraController.getPreviewView();
        previewView.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        cameraFeed.setViewfinderRect(rect, new Rect(i3, iArr[1], previewView.getWidth() + i3, previewView.getHeight() + iArr[1]));
    }
}
