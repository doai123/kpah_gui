package defpackage;

import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:uv.class */
public final class uv extends bb {
    private static gk ak;
    private static Image al;
    private static Image am;
    private short[] an = new short[12];
    private short[] ao = new short[12];
    private gx ap;
    private ap aq;
    private ap ar;
    private int as;
    private int at;
    private byte[] au;
    private byte[] av;
    private byte[] aw;
    private byte[] ax;
    private byte[] ay;
    private byte[] az;
    private byte[] aA;
    private byte[] aB;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [gk] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v27, types: [byte[]] */
    static {
        Object gkVar = new gk();
        ak = gkVar;
        try {
            am = Image.createImage("/rong/shadow.png");
            al = Image.createImage("/rong/Big0.png");
            InputStream resourceAsStream = "".getClass().getResourceAsStream("/rong/dragonData");
            int i = (byte) resourceAsStream.read();
            ak.a = new byte[i];
            ak.b = new byte[i];
            ak.c = new byte[i];
            ak.d = new byte[i];
            ak.e = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                ak.a[i2] = (byte) resourceAsStream.read();
                ak.b[i2] = (byte) resourceAsStream.read();
                ak.c[i2] = (byte) resourceAsStream.read();
                ak.d[i2] = (byte) resourceAsStream.read();
                gkVar = ak.e;
                gkVar[i2] = (byte) resourceAsStream.read();
            }
        } catch (IOException e) {
            gkVar.printStackTrace();
        }
    }

    public uv() {
        new kt();
        this.au = new byte[]{5, 3, -1, -8, -8, 0, 0, 2};
        this.av = new byte[]{-5, -8, -10, -7, -2, 0, 0, -3};
        this.aw = new byte[]{-12, -6, 0, 10, 10, 7, 0, -8};
        this.ax = new byte[]{4, 8, 12, 8, -2, -8, -10, -4};
        this.ay = new byte[]{2, 3, 4, 3, 2, 1, 0, 1};
        byte[] bArr = new byte[8];
        bArr[3] = 2;
        bArr[4] = 2;
        bArr[5] = 2;
        this.az = bArr;
        this.aA = new byte[]{9, 6, 9, 6, 9, 6, 9, 6};
        this.aB = new byte[]{4, 3, 3, 1, 7, 0, 0, 2};
        this.aq = acv.s.t;
        this.cL = (short) (this.aq.cL - 80);
        this.cM = (short) (this.aq.cM - 80);
        for (int i = 0; i < this.an.length; i++) {
            this.an[i] = this.cL;
            this.ao[i] = this.cM;
        }
        this.ar = new oz(this);
        this.ap = new gx();
        this.ap.f = true;
        this.ap.a(20);
        this.ap.a(7, this.cL, this.cM, 7, this.aq);
    }

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void b() {
        b_();
        this.ap.a();
        if (this.ap.i) {
            this.ap.i = false;
            this.ap.e = 0;
            this.ar.cL = (short) ((this.aq.cL - 80) + yi.m(160));
            this.ar.cM = (short) ((this.aq.cM - 80) + yi.m(160));
            this.ap.d = this.ar;
        }
        this.cL = (short) this.ap.a;
        this.cM = (short) this.ap.b;
        this.as = this.ap.c / 2;
        this.at = vipp.b(yg.a(this.an[9] - this.an[11], -(this.ao[9] - this.ao[11]))) / 2;
        if (acv.l % 2 == 0) {
            for (int length = this.an.length - 1; length > 0; length--) {
                this.an[length] = this.an[length - 1];
                this.ao[length] = this.ao[length - 1];
            }
            this.an[0] = this.cL;
            this.ao[0] = this.cM;
        }
        if (acv.l % 20 == 10) {
            int iA = yg.a(this.aq.cL, this.aq.cM, this.an[2], this.ao[2] - 50);
            int iA2 = yg.a(this.aq.cL, this.aq.cM, this.cL + this.au[this.as], (this.cM + this.av[this.as]) - 50);
            int iA3 = yg.a(this.aq.cL - this.an[2], -(this.aq.cM - (this.ao[2] - 50)));
            int iA4 = yg.a(this.aq.cL - (this.cL + this.au[this.as]), -(this.aq.cM - ((this.cM + this.av[this.as]) - 50)));
            if (iA <= iA2 || yg.d(iA3 - iA4) >= 50) {
                return;
            }
            int iA5 = yg.a(this.an[2] - (this.cL + this.au[this.as]), -((this.ao[2] - 50) - ((this.cM + this.av[this.as]) - 50)));
            abj.a(4, this, this.aq, this.cL + this.au[this.as] + (((-10) * yg.b(iA5)) >> 10), ((this.cM + this.av[this.as]) - 50) + ((-((-10) * yg.a(iA5))) >> 10), 0, (byte) 0, iA5);
        }
    }

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void a(Graphics graphics) {
        graphics.drawImage(am, this.an[11], this.ao[11], 3);
        for (int i = 0; i < this.an.length - 1; i++) {
            graphics.drawImage(am, this.an[i], this.ao[i], 3);
        }
        graphics.drawImage(am, this.cL, this.cM, 3);
        if (this.U != null) {
            for (int i2 = 0; i2 < this.U.size(); i2++) {
                ((acc) this.U.elementAt(i2)).b(graphics, this.cL, this.cM);
            }
        }
        graphics.drawRegion(al, ak.b[this.aA[this.at]], ak.c[this.aA[this.at]], ak.d[this.aA[this.at]], ak.e[this.aA[this.at]], this.aB[this.at], this.an[11] + this.aw[this.at], (this.ao[11] + this.ax[this.at]) - 50, 3);
        if (this.as == 1 || this.as == 2 || this.as == 3) {
            d(graphics);
            c(graphics);
        } else {
            c(graphics);
            d(graphics);
        }
        if (this.T != null) {
            for (int i3 = 0; i3 < this.T.size(); i3++) {
                ((acc) this.T.elementAt(i3)).b(graphics, this.cL, this.cM);
            }
        }
    }

    private void c(Graphics graphics) {
        for (int i = 0; i < this.an.length - 1; i++) {
            graphics.drawRegion(al, ak.b[5], ak.c[5], ak.d[5], ak.e[5], 0, this.an[i], this.ao[i] - 50, 3);
        }
    }

    private void d(Graphics graphics) {
        graphics.drawRegion(al, ak.b[this.ay[this.as]], ak.c[this.ay[this.as]], ak.d[this.ay[this.as]], ak.e[this.ay[this.as]], this.az[this.as], this.cL + this.au[this.as], (this.cM + this.av[this.as]) - 50, 3);
    }
}
