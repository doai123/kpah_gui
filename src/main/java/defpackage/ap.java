package defpackage;

import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:ap.class */
public abstract class ap extends vh {
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public int A;
    public int B;
    public int C;
    public short D;
    public short E;
    public short F;
    public short G;
    public short H;
    public short I;
    public int J;
    public int K;
    public int L;
    public int M;
    public byte N;
    public byte O;
    public byte P;
    public static Random W = new Random(System.currentTimeMillis());
    public byte Q = -1;
    public Vector R = new Vector();
    public boolean S = false;
    public Vector T = new Vector();
    public Vector U = new Vector();
    public Vector V = new Vector();
    public short X = 36;

    public void a(int i) {
        this.t = i;
        this.u = 20;
    }

    public final void a(acc accVar, int i) {
        for (int i2 = 0; i2 < this.T.size(); i2++) {
            if (((acc) this.T.elementAt(i2)).a == accVar.a) {
                if (i == 1) {
                    ((acc) this.T.elementAt(i2)).b = 0L;
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            this.T.addElement(accVar);
        }
    }

    public final void b(acc accVar, int i) {
        for (int i2 = 0; i2 < this.U.size(); i2++) {
            if (((acc) this.U.elementAt(i2)).a == accVar.a) {
                if (i == 1) {
                    ((acc) this.U.elementAt(i2)).b = 0L;
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            this.U.addElement(accVar);
        }
    }

    @Override // defpackage.vh
    public final void b(int i) {
        this.v = i;
    }

    public final void b_() {
        if (this.T != null) {
            for (int i = 0; i < this.T.size(); i++) {
                acc accVar = (acc) this.T.elementAt(i);
                accVar.b();
                if (accVar.i()) {
                    this.T.removeElementAt(i);
                }
            }
        }
        if (this.U != null) {
            for (int i2 = 0; i2 < this.U.size(); i2++) {
                acc accVar2 = (acc) this.U.elementAt(i2);
                accVar2.b();
                if (accVar2.i()) {
                    this.U.removeElementAt(i2);
                }
            }
        }
    }

    public void a(int i, int i2) {
    }

    public void c_() {
        if (!this.dj) {
            if ((System.currentTimeMillis() - this.dh >= ((long) (this.di * 1000))) && (this.di > 0)) {
                this.v -= this.dg;
                this.X = (short) (this.X - this.di);
                this.dh = System.currentTimeMillis();
                if (this.X == 0) {
                    this.di = (short) 0;
                    this.X = (short) 36;
                }
                if (this.v <= 0) {
                    this.v = 1;
                    this.dg = (short) 0;
                    this.di = (short) 0;
                    this.X = (short) 36;
                    return;
                }
                return;
            }
            return;
        }
        this.v = 0;
        this.dj = false;
        this.di = (short) 0;
        this.dh = 0L;
        this.X = (short) 36;
        this.dg = (short) 0;
        int i = (this.cL - 5) << 1;
        int i2 = (this.cM - 5) << 1;
        while (true) {
            int i3 = i2;
            if (i <= 10 && i3 <= 10 && i >= -10 && i3 >= -10) {
                a(i, i3);
                return;
            } else {
                i >>= 1;
                i2 = i3 >> 1;
            }
        }
    }

    public final void d_() throws NumberFormatException {
        if (this.R.size() > 0) {
            for (int i = 0; i < this.R.size(); i++) {
                ((di) this.R.elementAt(i)).a();
            }
        }
    }

    @Override // defpackage.vh
    public void b() throws NumberFormatException {
        d_();
        j();
        if (this.x < 0) {
            this.x += this.y;
            this.y++;
            if (this.x > 0) {
                this.x = 0;
            }
        }
        this.B += this.z;
        this.C += this.A;
        if (this.z > 0) {
            this.z--;
        }
        if (this.z < 0) {
            this.z++;
        }
        if (this.A > 0) {
            this.A--;
        }
        if (this.A < 0) {
            this.A++;
        }
        if (this.z == 0 && this.A == 0) {
            if (this.B > 1) {
                this.B >>= 1;
            } else {
                this.B = 0;
            }
            if (this.C > 1) {
                this.C >>= 1;
            } else {
                this.C = 0;
            }
        }
        super.b();
    }

    @Override // defpackage.vh
    public void a(Graphics graphics) {
        b(graphics);
    }

    public final void b(Graphics graphics) {
        if (this.R.size() > 0) {
            for (int i = 0; i < this.R.size(); i++) {
                ((di) this.R.elementAt(i)).a(graphics);
            }
        }
    }

    public void a_() {
        this.x = -3;
        this.y = -5;
    }

    public void a(vh vhVar) {
        this.x = -3;
        this.y = -3;
        this.z = (short) ((this.cL - vhVar.cL) << 1);
        this.A = (short) ((this.cM - vhVar.cM) << 1);
        while (true) {
            if (this.z <= 4 && this.A <= 4 && this.z >= -4 && this.A >= -4) {
                return;
            }
            this.z >>= 1;
            this.A >>= 1;
        }
    }

    public final boolean h() {
        if (this.T != null) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((acc) this.T.elementAt(i)).d == 1) {
                    return false;
                }
            }
        }
        if (this.U != null) {
            for (int i2 = 0; i2 < this.U.size(); i2++) {
                if (((acc) this.U.elementAt(i2)).d == 1) {
                    return false;
                }
            }
        }
        return (this.S || this.cX) ? false : true;
    }

    public final boolean i() {
        if (this.T != null) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((acc) this.T.elementAt(i)).d == 1) {
                    return false;
                }
            }
        }
        if (this.U != null) {
            for (int i2 = 0; i2 < this.U.size(); i2++) {
                if (((acc) this.U.elementAt(i2)).d == 1) {
                    return false;
                }
            }
        }
        return (this.S || this.cX) ? false : true;
    }

    public final void j() {
        int size = this.V.size();
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                gw gwVar = (gw) this.V.elementAt(i);
                if (gwVar != null) {
                    gwVar.a();
                    if (gwVar.b) {
                        this.V.removeElement(gwVar);
                    }
                }
            }
        }
    }

    public final void a(Graphics graphics, int i, int i2, boolean z) {
        int size = this.V.size();
        if (size > 0) {
            for (int i3 = 0; i3 < size; i3++) {
                gw gwVar = (gw) this.V.elementAt(i3);
                if (gwVar != null) {
                    gwVar.a(graphics, i, i2 + (z ? gwVar.g : (byte) 0));
                }
            }
        }
    }

    public final void b(Graphics graphics, int i, int i2, boolean z) {
        int size = this.V.size();
        if (size > 0) {
            for (int i3 = 0; i3 < size; i3++) {
                gw gwVar = (gw) this.V.elementAt(i3);
                if (gwVar != null) {
                    gwVar.b(graphics, i, i2 + (z ? gwVar.g : (byte) 0));
                }
            }
        }
    }

    @Override // defpackage.vh
    public final void a(int i, int i2, int i3, long j, boolean z, boolean z2, boolean z3, int i4, byte b, byte b2) {
        int size = this.V.size();
        if (size > 0) {
            for (int i5 = 0; i5 < size; i5++) {
                gw gwVar = (gw) this.V.elementAt(i5);
                if (gwVar != null && gwVar.c == i) {
                    gwVar.h = j;
                    return;
                }
            }
        }
        gw gwVar2 = new gw(i, j, z, z2, z3, 0, b2);
        gwVar2.a(b);
        this.V.addElement(gwVar2);
    }

    @Override // defpackage.vh
    public final void a(int i, int i2, int i3, long j) {
        int size = this.V.size();
        if (size > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                gw gwVar = (gw) this.V.elementAt(i4);
                if (gwVar != null && gwVar.c == i) {
                    gwVar.h = j;
                    return;
                }
            }
        }
        this.V.addElement(new gw(i, j));
    }

    public final boolean k() {
        for (int i = 0; i < this.V.size(); i++) {
            gw gwVar = (gw) this.V.elementAt(i);
            if (gwVar != null && gwVar.e) {
                return false;
            }
        }
        return true;
    }

    public final void l() {
        this.x = -4;
        this.y = -4;
    }

    public final void m() {
        this.x = -2;
        this.y = -2;
        if (this.v <= 0) {
            t();
        }
    }

    public byte n() {
        return (byte) 0;
    }

    @Override // defpackage.vh
    public final byte o() {
        return this.cW;
    }

    @Override // defpackage.vh
    public final short p() {
        return this.I;
    }

    @Override // defpackage.vh
    public final short q() {
        return this.D;
    }
}
