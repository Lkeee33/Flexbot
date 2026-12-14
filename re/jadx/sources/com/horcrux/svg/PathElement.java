package com.horcrux.svg;

/* JADX INFO: compiled from: PathParser.java */
/* JADX INFO: loaded from: classes15.dex */
public final class PathElement {
    public final Point[] points;
    public final ElementType type;

    public PathElement(ElementType elementType, Point[] pointArr) {
        this.type = elementType;
        this.points = pointArr;
    }
}
