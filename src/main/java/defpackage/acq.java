package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:acq.class */
public final class acq extends hw {
    public static Hashtable a = new Hashtable();
    private byte b = 0;
    private Vector c = new Vector();
    private byte d = 0;
    private byte e = 0;
    private short f = 0;
    private short g = 0;

    public acq() {
        this.cG = (byte) 0;
        this.I = (short) 3;
        this.cN = (short) 55;
        this.cO = (short) 40;
        this.v = 1;
        this.co = (byte) 15;
        this.t = 1;
        this.D = (short) ap.W.nextInt(4);
        this.dd = false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.DataInputStream, java.lang.Throwable] */
    public static void a(int i, byte[] bArr) {
        Object dataInputStream;
        try {
            try {
                Vector vector = new Vector();
                if (((Vector) a.get(new StringBuffer().append(i).toString())) == null) {
                    dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
                    for (int i2 = 0; i2 < 1; i2++) {
                        byte[] bArr2 = new byte[(short) dataInputStream.available()];
                        dataInputStream.read(bArr2, 0, bArr2.length);
                        vector.addElement(new zz(bArr2));
                    }
                    a.put(new StringBuffer().append(i).toString(), vector);
                    dataInputStream.close();
                }
            } catch (Exception e) {
                dataInputStream.printStackTrace();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [acq] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [acq] */
    @Override // defpackage.vh
    public final void m(int i) {
        Object r0 = this;
        r0.b = (byte) i;
        try {
            r0 = this;
            r0.c = (Vector) a.get(new StringBuffer().append(i).toString());
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    @Override // defpackage.hw, defpackage.vh
    public final void a(short s, short s2) {
        b(s, s2);
    }

    @Override // defpackage.hw
    public final void b(short s, short s2) {
        this.f = s;
        this.g = s2;
        if (this.cL != s || this.cM != s2) {
            this.cW = (byte) 2;
        } else {
            if (this.cW == 3 || this.cW == 1) {
                return;
            }
            this.cW = (byte) 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [zz] */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    @Override // defpackage.hw, defpackage.ap, defpackage.vh
    public final void a(Graphics graphics) {
        Object size;
        if (this.dd || (size = this.c.size()) == 0) {
            return;
        }
        try {
            zz zzVar = (zz) this.c.elementAt(0);
            if (zzVar != null) {
                byte b = this.cW;
                dh dhVarA = ko.a((short) (this.b + 12000));
                graphics.drawImage(yi.j, this.cL + (this.e == 2 ? (short) -10 : (short) 10), this.cM - 10, 3);
                if (dhVarA == null || dhVarA.a == null) {
                    return;
                }
                size = zzVar;
                size.a(graphics, zzVar.a(this.O, b, this.d), this.cL + this.B, this.cM + this.C, this.e, dhVarA.a);
            }
        } catch (Exception e) {
            size.printStackTrace();
        }
    }

    @Override // defpackage.hw, defpackage.vh
    public final void a(Graphics graphics, int i, int i2) {
    }

    @Override // defpackage.hw
    public final void a(ap apVar, zp zpVar, byte b, byte b2) {
        this.cW = (byte) 3;
        this.O = (byte) 0;
    }

    @Override // defpackage.hw, defpackage.ap, defpackage.vh
    public final void b() {
        if (this.c.size() > 0) {
            zz zzVar = (zz) this.c.elementAt(0);
            byte b = this.cW;
            if (this.cW == 3 && this.O >= zzVar.a(b, this.d).a.length - 1) {
                b = 0;
                this.cW = (byte) 0;
            }
            this.O = (byte) ((this.O + 1) % zzVar.a(b, this.d).a.length);
        }
        switch (this.cW) {
            case 1:
                if (this.v > 0 && this.t > 0) {
                    this.cW = (byte) 0;
                    break;
                }
                break;
            case 2:
                short s = this.f;
                short s2 = this.g;
                this.I = (short) 4;
                boolean z = false;
                boolean z2 = false;
                int iAbs = Math.abs(this.cL - s);
                int iAbs2 = Math.abs(this.cM - s2);
                if (iAbs <= this.I) {
                    this.cL = s;
                    z = true;
                }
                if (iAbs2 < this.I) {
                    this.cM = s2;
                    z2 = true;
                }
                if (z && z2) {
                    this.cW = (byte) 0;
                } else if (this.cL < s) {
                    this.cL = (short) (this.cL + this.I);
                    this.D = (short) 3;
                } else if (this.cL > s) {
                    this.cL = (short) (this.cL - this.I);
                    this.D = (short) 2;
                } else if (this.cM > s2) {
                    this.cM = (short) (this.cM - this.I);
                    this.D = (short) 1;
                } else if (this.cM < s2) {
                    this.D = (short) 0;
                    this.cM = (short) (this.cM + this.I);
                }
                this.d = (byte) (this.cM > s2 ? 1 : 0);
                this.e = (byte) (this.cL - s > 0 ? 0 : 2);
                if (this.c.size() > 0) {
                    this.e = (byte) 0;
                    if (this.D != 3) {
                        if (this.D != 2) {
                            if (this.D != 0) {
                                if (this.D == 1) {
                                    this.d = (byte) 1;
                                    break;
                                }
                            } else {
                                this.d = (byte) 0;
                                break;
                            }
                        }
                    } else {
                        this.e = (byte) 2;
                        break;
                    }
                }
                break;
        }
    }
}
