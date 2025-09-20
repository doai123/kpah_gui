package defpackage;

import game.GameMidlet;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:ls.class */
public final class ls {
    public static int a;
    public static int b;
    public static int c;
    public static int d;
    private static short[] n;
    public static int[] g;
    public static int[] h;
    public static Image i;
    public static boolean m;
    public static Vector e = new Vector();
    public static Vector f = new Vector();
    public static short j = 0;
    public static byte k = -1;
    public static int l = 0;
    private static Hashtable o = new Hashtable();
    private static Vector p = new Vector();
    private static int q = 4;

    public static void a() {
        yi.e();
        yi.d();
        yi.g();
        yi.h();
        p.removeAllElements();
        acv.s.o.removeAllElements();
        acv.s.p.removeAllElements();
        acv.s.o.addElement(acv.s.t);
        if (acv.s.t.bW != null) {
            acv.s.o.addElement(acv.s.t.bW);
        }
        xe.d = new Image[10];
        l = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(int i2, byte[] bArr) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        try {
            yi.k = null;
            yi.l(i2);
            n = null;
            i = null;
            g = null;
            e.removeAllElements();
            f.removeAllElements();
            p.removeAllElements();
            j = (short) i2;
            DataInputStream dataInputStream = bArr == null ? new DataInputStream("".getClass().getResourceAsStream(new StringBuffer("/").append(i2).toString())) : new DataInputStream(new ByteArrayInputStream(bArr));
            a = dataInputStream.read();
            b = dataInputStream.read();
            c = a << 4;
            d = b << 4;
            n = new short[a * b];
            o.clear();
            g = new int[a * b];
            for (int i3 = 0; i3 < a * b; i3++) {
                n[i3] = (short) dataInputStream.read();
                if (n[i3] == 254) {
                    n[i3] = 255;
                }
                if (n[i3] != 255 && n[i3] != -1) {
                    g[i3] = h[n[i3]];
                }
            }
            while (true) {
                int i4 = dataInputStream.read();
                if (i4 == 255) {
                    break;
                }
                int i5 = dataInputStream.read();
                int i6 = dataInputStream.read();
                int i7 = dataInputStream.read();
                for (int i8 = i5; i8 < i5 + i7; i8++) {
                    for (int i9 = i4; i9 < i4 + i6; i9++) {
                        short s = (short) dataInputStream.read();
                        if (s != 255) {
                            bc bcVar = new bc();
                            bcVar.b = (short) i8;
                            bcVar.a = (short) i9;
                            bcVar.c = s;
                            o.put(new Integer((i8 * a) + i9), bcVar);
                        }
                    }
                }
            }
            while (true) {
                int i10 = dataInputStream.read();
                if (i10 == 255) {
                    break;
                }
                int i11 = dataInputStream.read();
                short s2 = (short) dataInputStream.read();
                if (s2 != 255) {
                    bc bcVar2 = new bc();
                    bcVar2.b = (short) i11;
                    bcVar2.a = (short) i10;
                    bcVar2.c = s2;
                    o.put(new Integer((i11 * a) + i10), bcVar2);
                }
            }
            Vector vector = new Vector();
            while (true) {
                int i12 = dataInputStream.read();
                int i13 = i12;
                if (i12 == 254) {
                    i13 = 255;
                }
                if (i13 == 255) {
                    break;
                } else {
                    vector.addElement(new gr(i13, dataInputStream.read(), dataInputStream.read()));
                }
            }
            for (int i14 = 0; i14 < vector.size(); i14++) {
                e.addElement(vector.elementAt(i14));
            }
            m = dataInputStream.read() == 1;
            int i15 = dataInputStream.read();
            Vector vector2 = new Vector();
            Vector vector3 = new Vector();
            boolean z = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = 0;
            int i19 = 0;
            for (int i20 = 0; i20 < i15; i20++) {
                int i21 = dataInputStream.read();
                int i22 = dataInputStream.read();
                if (z == -1) {
                    i16 = i21;
                    i17 = i22;
                    z = false;
                    vector2.addElement(new StringBuffer(String.valueOf(i21)).toString());
                    vector3.addElement(new StringBuffer(String.valueOf(i22)).toString());
                    i19 = i21;
                    i18 = i22;
                } else if (i21 == i16 && i22 != i17 && abj.c(i22 - i18) <= 1) {
                    vector2.addElement(new StringBuffer(String.valueOf(i21)).toString());
                    vector3.addElement(new StringBuffer(String.valueOf(i22)).toString());
                    i19 = i21;
                    i18 = i22;
                } else if (i22 == i17 && i21 != i16 && i21 - i19 <= 1) {
                    vector2.addElement(new StringBuffer(String.valueOf(i21)).toString());
                    vector3.addElement(new StringBuffer(String.valueOf(i22)).toString());
                    i19 = i21;
                    i18 = i22;
                } else if ((i21 != i16 && i22 != i17) || abj.c(i22 - i18) > 1 || i21 - i19 > 1) {
                    int iB = b(vector2);
                    int iB2 = b(vector3);
                    if (vector2.size() > 1) {
                        iA3 = (16 * (iB + a(vector2))) / 2;
                        iA4 = (16 * (iB2 + a(vector3))) / 2;
                    } else {
                        iA3 = iB << 4;
                        iA4 = iB2 << 4;
                    }
                    int i23 = 0;
                    if (a >= 20 && b >= 20) {
                        if (iA3 / 16 < 3) {
                            iA3 += 32;
                            iA4 -= 16;
                        } else if (iA3 / 16 >= a - 3) {
                            iA3 -= 32;
                            iA4 -= 16;
                        } else {
                            i23 = 8;
                        }
                        if (iA4 / 16 < 4) {
                            iA4 += 32;
                            i23 = 4;
                        } else if (iA4 / 16 > b - 4) {
                            iA4 -= 32;
                            i23 = -5;
                        } else {
                            iA4 += 24;
                        }
                    }
                    f.addElement(new pw("vào", iA3 + i23, iA4));
                    vector2.removeAllElements();
                    vector3.removeAllElements();
                    i16 = i21;
                    i17 = i22;
                    i19 = i21;
                    i18 = i22;
                    z = false;
                    vector2.addElement(new StringBuffer(String.valueOf(i21)).toString());
                    vector3.addElement(new StringBuffer(String.valueOf(i22)).toString());
                }
                g[(i22 * a) + i21] = i20 + 2000000000;
                int[] iArr = {dataInputStream.read(), dataInputStream.read()};
                short s3 = 0;
                for (int i24 = 1; i24 >= 0; i24--) {
                    s3 = (short) (((short) (s3 << 8)) | (255 & iArr[i24]));
                }
                p.addElement(new zo(s3, dataInputStream.read(), dataInputStream.read()));
            }
            int iB3 = b(vector2);
            int iB4 = b(vector3);
            if (vector2.size() > 1) {
                iA = (16 * (iB3 + a(vector2))) / 2;
                iA2 = (16 * (iB4 + a(vector3))) / 2;
            } else {
                iA = iB3 << 4;
                iA2 = iB4 << 4;
            }
            int i25 = 0;
            if (a >= 20 && b >= 20) {
                if (iA / 16 < 3) {
                    iA += 32;
                    iA2 -= 16;
                } else if (iA / 16 >= a - 3) {
                    iA -= 32;
                    iA2 -= 16;
                } else {
                    i25 = 8;
                }
                if (iA2 / 16 < 3) {
                    iA2 += 32;
                    i25 = 4;
                } else if (iA2 / 16 > b - 3) {
                    iA2 -= 32;
                    i25 = -5;
                } else {
                    iA2 += 24;
                }
            }
            f.addElement(new pw("vào", iA + i25, iA2));
            int i26 = dataInputStream.read();
            acf acfVar = new acf("/npc.sh", null);
            if (acv.s != null) {
                for (int i27 = 0; i27 < i26; i27++) {
                    gn gnVar = new gn(dataInputStream.read(), dataInputStream.read(), dataInputStream.read(), acfVar);
                    if (abj.P != null && abj.P.f == gnVar.a) {
                        abj.P.a = gnVar.cL;
                        abj.P.b = gnVar.cM;
                    }
                    acv.s.o.addElement(gnVar);
                }
            }
            acfVar.b();
            acf.a();
            Image imageCreateImage = Image.createImage(a, b);
            i = imageCreateImage;
            Graphics graphics = imageCreateImage.getGraphics();
            for (int i28 = 0; i28 < a; i28++) {
                for (int i29 = 0; i29 < b; i29++) {
                    if (o.get(new Integer((i29 * a) + i28)) != null) {
                        bc bcVar3 = (bc) o.get(new Integer((i29 * a) + i28));
                        graphics.drawRegion(yi.L, 0, bcVar3.c, 1, 1, 0, bcVar3.a, bcVar3.b, 0);
                    } else {
                        short s4 = n[(i29 * a) + i28];
                        if (s4 != 255) {
                            graphics.drawRegion(yi.L, 0, s4, 1, 1, 0, i28, i29, 0);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            new StringBuffer("LOAD TILE ERR ").append(i2).append(" > ").append(e2.toString()).toString();
            GameMidlet.a.notifyDestroyed();
        }
        if (acv.s != null) {
            acv.s.e();
        }
        if (acv.a.hasPointerEvents()) {
            int i30 = abj.av;
            int i31 = i30;
            if (i30 > a) {
                i31 = a;
            }
            int i32 = abj.aw;
            int i33 = i32;
            if (i32 > b) {
                i33 = b;
            }
            abj.aV = new byte[i31][i33];
        }
    }

    private static int a(Vector vector) throws NumberFormatException {
        int i2 = -10;
        for (int i3 = 0; i3 < vector.size(); i3++) {
            int i4 = Integer.parseInt((String) vector.elementAt(i3));
            if (i2 < i4) {
                i2 = i4;
            }
        }
        return i2;
    }

    private static int b(Vector vector) throws NumberFormatException {
        int i2 = 10000;
        for (int i3 = 0; i3 < vector.size(); i3++) {
            int i4 = Integer.parseInt((String) vector.elementAt(i3));
            if (i2 > i4) {
                i2 = i4;
            }
        }
        return i2;
    }

    public static void a(int i2) {
        switch (i2) {
            case 0:
                k = (byte) 0;
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                k = (byte) 1;
                break;
            case 4:
                k = (byte) 2;
                break;
            case 5:
                k = (byte) 3;
                break;
            case 6:
                k = (byte) 4;
                break;
            case 7:
                k = (byte) 5;
                break;
            case 8:
                k = (byte) 6;
                break;
            case 9:
                k = (byte) 7;
                break;
            case 10:
                k = (byte) 8;
                break;
            case 11:
                break;
            case 70:
            case 80:
                k = (byte) 0;
                break;
            case 100:
                break;
            case 101:
                break;
            case 102:
                break;
            case 110:
                break;
            case 111:
                break;
            case 112:
                break;
            case 202:
                k = (byte) 9;
                break;
        }
    }

    public static final void a(Graphics graphics) {
        if (n != null) {
            for (int i2 = acv.s.b; i2 < acv.s.d; i2++) {
                for (int i3 = acv.s.c; i3 < acv.s.e; i3++) {
                    short s = n[(i3 * a) + i2];
                    if (s != 255) {
                        graphics.drawRegion(yi.k, 0, s << q, 16, 16, 0, i2 << q, i3 << q, 0);
                    }
                }
            }
        }
    }

    public static final void b(Graphics graphics) {
        if (o.size() > 0) {
            Enumeration enumerationKeys = o.keys();
            while (enumerationKeys.hasMoreElements()) {
                bc bcVar = (bc) o.get((Integer) enumerationKeys.nextElement());
                if (bcVar.b >= acv.s.c && bcVar.b <= acv.s.e && bcVar.a >= acv.s.b - 1 && bcVar.a <= acv.s.d + 1) {
                    graphics.drawRegion(yi.k, 0, bcVar.c << 4, 16, 16, 0, bcVar.a << 4, bcVar.b << 4, 0);
                }
            }
        }
    }

    public static final boolean a(int i2, int i3, int i4) {
        int i5 = ((i3 >> q) * a) + (i2 >> q);
        return i5 < 0 || i5 >= g.length || (g[i5] & 2) == 2;
    }

    public static final zo a(int i2, int i3) {
        if (((i3 >> q) * a) + (i2 >> q) >= g.length || ((i3 >> q) * a) + (i2 >> q) < 0 || g[((i3 >> q) * a) + (i2 >> q)] < 2000000000) {
            return null;
        }
        return (zo) p.elementAt(g[((i3 >> q) * a) + (i2 >> q)] - 2000000000);
    }
}
