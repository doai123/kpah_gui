package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:bw.class */
public final class bw {
    public Vector a;
    public Vector b;
    public Vector c;
    public byte d;
    public byte e;

    public bw(Vector vector) {
        this.a = new Vector();
        this.b = new Vector();
        this.c = new Vector();
        this.d = (byte) 0;
        this.e = (byte) 0;
        this.a = vector;
    }

    public bw(Vector vector, Vector vector2) {
        this.a = new Vector();
        this.b = new Vector();
        this.c = new Vector();
        this.d = (byte) 0;
        this.e = (byte) 0;
        this.c = vector;
        this.b = vector2;
        this.a = vector;
    }
}
