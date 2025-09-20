package defpackage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.io.SocketConnection;

/* loaded from: KPAH_225.jar:aco.class */
public final class aco {
    private DataOutputStream m;
    public DataInputStream a;
    public bi b;
    private SocketConnection n;
    public boolean c;
    public boolean d;
    private Thread p;
    public Thread e;
    private int q;
    public int f;
    boolean g;
    private byte r;
    private byte s;
    long i;
    public static boolean j;
    private static aco l = new aco();
    public static int k = 0;
    private final mt o = new mt(this);
    public byte[] h = null;

    public static aco a() {
        return l;
    }

    public final boolean b() {
        return this.c;
    }

    public final void a(bi biVar) {
        this.b = biVar;
    }

    public final void a(String str) {
        if (this.c || this.d) {
            return;
        }
        this.g = false;
        this.n = null;
        this.p = new Thread(new gq(this, str));
        this.p.start();
    }

    public final void a(abs absVar) {
        this.o.a(absVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.DataOutputStream] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.io.DataOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v3 */
    private synchronized void b(abs absVar) throws IOException {
        Object A = absVar.a();
        try {
            if (this.g) {
                this.m.writeByte(a(absVar.a));
            } else {
                this.m.writeByte(absVar.a);
            }
            if (A != 0) {
                int length = A.length;
                if (this.g) {
                    this.m.writeByte(a((byte) (length >> 8)));
                    this.m.writeByte(a((byte) length));
                } else {
                    this.m.writeShort(length);
                }
                if (this.g) {
                    for (int i = 0; i < A.length; i++) {
                        A[i] = a(A[i] == true ? (byte) 1 : (byte) 0);
                    }
                }
                this.m.write(A);
                this.q += 5 + A.length;
            } else {
                this.m.writeShort(0);
                this.q += 5;
            }
            A = this.m;
            A.flush();
        } catch (IOException e) {
            A.printStackTrace();
        }
    }

    private byte a(byte b) {
        byte[] bArr = this.h;
        byte b2 = this.s;
        this.s = (byte) (b2 + 1);
        byte b3 = (byte) ((bArr[b2] & 255) ^ (b & 255));
        if (this.s >= this.h.length) {
            this.s = (byte) (this.s % this.h.length);
        }
        return b3;
    }

    public final void c() {
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v2, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    private void d() {
        this.h = null;
        this.r = (byte) 0;
        Object r0 = this;
        r0.s = (byte) 0;
        try {
            this.c = false;
            this.d = false;
            if (this.n != null) {
                this.n.close();
                this.n = null;
            }
            if (this.m != null) {
                this.m.close();
                this.m = null;
            }
            if (this.a != null) {
                this.a.close();
                this.a = null;
            }
            r0 = this;
            r0.e = null;
            System.gc();
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    static SocketConnection a(aco acoVar) {
        return acoVar.n;
    }

    static void a(aco acoVar, SocketConnection socketConnection) {
        acoVar.n = socketConnection;
    }

    static void a(aco acoVar, DataOutputStream dataOutputStream) {
        acoVar.m = dataOutputStream;
    }

    static mt b(aco acoVar) {
        return acoVar.o;
    }

    static void a(aco acoVar, abs absVar) throws IOException {
        acoVar.b(absVar);
    }

    static void c(aco acoVar) {
        acoVar.d();
    }

    static byte a(aco acoVar, byte b) {
        byte[] bArr = acoVar.h;
        byte b2 = acoVar.r;
        acoVar.r = (byte) (b2 + 1);
        byte b3 = (byte) ((bArr[b2] & 255) ^ (b & 255));
        if (acoVar.r >= acoVar.h.length) {
            acoVar.r = (byte) (acoVar.r % acoVar.h.length);
        }
        return b3;
    }
}
