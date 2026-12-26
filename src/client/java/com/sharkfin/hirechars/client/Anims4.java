package com.sharkfin.hirechars.client;

import dev.kosmx.playerAnim.core.data.KeyframeAnimation;

/** tools/anim.py から作成。直接は編集しない (Anims3 の続き) */
final class Anims4 {

    static void a50(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 60;
        b.stopTick = 64;
        Anims.k(b.rightArm.pitch, "0,io,0 5,out,0.6109 8,lin,0.6109 11,exp,0.6632 60,lin,0.6632");
        Anims.k(b.rightArm.yaw, "0,io,0 5,out,0 8,lin,0 11,exp,0 60,lin,0");
        Anims.k(b.rightArm.roll, "0,io,0 5,out,0.384 8,lin,0.384 11,exp,0.5236 60,lin,0.5236");
        Anims.k(b.rightArm.bend, "0,io,-0 5,out,-0 8,lin,-0 11,exp,-0.1745 60,lin,-0.1745");
        Anims.k(b.leftArm.pitch, "0,io,0 5,out,0.6109 8,lin,0.6109 11,exp,0.6632 60,lin,0.6632");
        Anims.k(b.leftArm.yaw, "0,io,0 5,out,0 8,lin,0 11,exp,0 60,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 5,out,-0.384 8,lin,-0.384 11,exp,-0.5236 60,lin,-0.5236");
        Anims.k(b.leftArm.bend, "0,io,-0 5,out,-0 8,lin,-0 11,exp,-0.1745 60,lin,-0.1745");
        Anims.k(b.rightLeg.pitch, "0,io,0 5,out,-1.0821 8,lin,-1.0821 11,exp,0.2094 60,lin,0.2094");
        Anims.k(b.rightLeg.yaw, "0,io,0 5,out,0 8,lin,0 11,exp,0 60,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 5,out,0.1745 8,lin,0.1745 11,exp,0.1047 60,lin,0.1047");
        Anims.k(b.rightLeg.bend, "0,io,0 5,out,1.7453 8,lin,1.7453 11,exp,0.3491 60,lin,0.3491");
        Anims.k(b.leftLeg.pitch, "0,io,0 5,out,-0.3491 8,lin,-0.3491 11,exp,0.5236 60,lin,0.5236");
        Anims.k(b.leftLeg.yaw, "0,io,0 5,out,0 8,lin,0 11,exp,0 60,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 5,out,-0.1745 8,lin,-0.1745 11,exp,-0.1047 60,lin,-0.1047");
        Anims.k(b.leftLeg.bend, "0,io,0 5,out,1.5708 8,lin,1.5708 11,exp,0.9599 60,lin,0.9599");
        Anims.k(b.torso.pitch, "0,io,0 5,out,0 8,lin,0 11,exp,0 60,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 5,out,0 8,lin,0 11,exp,0 60,lin,0");
        Anims.k(b.torso.roll, "0,io,0 5,out,0 8,lin,0 11,exp,0 60,lin,0");
        Anims.k(b.torso.bend, "0,io,0 5,out,0.6981 8,lin,0.6981 11,exp,0.3491 60,lin,0.3491");
        Anims.k(b.head.pitch, "0,io,0 5,out,-0.3491 8,lin,-0.3491 11,exp,-0.4363 60,lin,-0.4363");
        Anims.k(b.head.yaw, "0,io,0 5,out,0 8,lin,0 11,exp,0 60,lin,0");
        Anims.k(b.body.y, "0,io,0 5,out,-0.55 8,lin,-0.55 11,exp,0 60,lin,0");
    }

    static void a51(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 30;
        b.stopTick = 34;
        Anims.k(b.rightArm.pitch, "0,io,0 3,exp,-2.618 30,lin,-2.618");
        Anims.k(b.rightArm.yaw, "0,io,0 3,exp,0 30,lin,0");
        Anims.k(b.rightArm.roll, "0,io,0 3,exp,0.1396 30,lin,0.1396");
        Anims.k(b.rightArm.bend, "0,io,-0 3,exp,-0 30,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 3,exp,0.6981 30,lin,0.6981");
        Anims.k(b.leftArm.yaw, "0,io,0 3,exp,0 30,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,exp,-0.6981 30,lin,-0.6981");
        Anims.k(b.leftArm.bend, "0,io,-0 3,exp,-0.3491 30,lin,-0.3491");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,exp,0.4363 30,lin,0.4363");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,exp,0 30,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,exp,0.1047 30,lin,0.1047");
        Anims.k(b.rightLeg.bend, "0,io,0 3,exp,0.5236 30,lin,0.5236");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,exp,0.8378 30,lin,0.8378");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,exp,0 30,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,exp,-0.1047 30,lin,-0.1047");
        Anims.k(b.leftLeg.bend, "0,io,0 3,exp,0.8727 30,lin,0.8727");
        Anims.k(b.torso.pitch, "0,io,0 3,exp,0 30,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 3,exp,0 30,lin,0");
        Anims.k(b.torso.roll, "0,io,0 3,exp,0 30,lin,0");
        Anims.k(b.torso.bend, "0,io,0 3,exp,0.733 30,lin,0.733");
        Anims.k(b.head.pitch, "0,io,0 3,exp,-0.5236 30,lin,-0.5236");
        Anims.k(b.head.yaw, "0,io,0 3,exp,0 30,lin,0");
    }

    static void a52(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 50;
        b.stopTick = 54;
        Anims.k(b.rightArm.pitch, "0,io,0 2,out,-0.3491 5,back,-1.6581 50,lin,-1.6581");
        Anims.k(b.rightArm.yaw, "0,io,0 2,out,0.5236 5,back,-0.0698 50,lin,-0.0698");
        Anims.k(b.rightArm.roll, "0,io,0 2,out,0.5236 5,back,0 50,lin,0");
        Anims.k(b.rightArm.bend, "0,io,-0 2,out,-1.9199 5,back,-0 50,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 2,out,-0.1745 5,back,-0.1745 50,lin,-0.1745");
        Anims.k(b.leftArm.yaw, "0,io,0 2,out,0 5,back,0 50,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,out,-0.6109 5,back,-0.6109 50,lin,-0.6109");
        Anims.k(b.leftArm.bend, "0,io,-0 2,out,-1.6581 5,back,-1.6581 50,lin,-1.6581");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,out,0 5,back,0.1047 50,lin,0.1047");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,out,0 5,back,0 50,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,out,0 5,back,0.2443 50,lin,0.2443");
        Anims.k(b.rightLeg.bend, "0,io,0 2,out,0 5,back,0 50,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,out,0 5,back,-0.1396 50,lin,-0.1396");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,out,0 5,back,0 50,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,out,0 5,back,-0.2443 50,lin,-0.2443");
        Anims.k(b.leftLeg.bend, "0,io,0 2,out,0 5,back,0 50,lin,0");
        Anims.k(b.torso.pitch, "0,io,0 2,out,0 5,back,0 50,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 2,out,0.4189 5,back,-0.384 50,lin,-0.384");
        Anims.k(b.torso.roll, "0,io,0 2,out,0 5,back,0 50,lin,0");
        Anims.k(b.torso.bend, "0,io,0 2,out,0 5,back,0 50,lin,0");
        Anims.k(b.head.pitch, "0,io,0 2,out,0 5,back,0 50,lin,0");
        Anims.k(b.head.yaw, "0,io,0 2,out,0 5,back,0.3142 50,lin,0.3142");
    }

    static void a53(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 90;
        b.stopTick = 94;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,-0.9599 90,lin,-0.9599");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,-0.2094 90,lin,-0.2094");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,0.1396 90,lin,0.1396");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-0.9599 90,lin,-0.9599");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,-0.9599 90,lin,-0.9599");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,0.2094 90,lin,0.2094");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,-0.1396 90,lin,-0.1396");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-0.9599 90,lin,-0.9599");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,-1.4835 90,lin,-1.4835");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0 90,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0.1745 90,lin,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,1.4835 90,lin,1.4835");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,-1.4835 90,lin,-1.4835");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0 90,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,-0.1745 90,lin,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,1.4835 90,lin,1.4835");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0 90,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0 90,lin,0");
        Anims.k(b.torso.roll, "0,io,0 4,out,0 90,lin,0");
        Anims.k(b.torso.bend, "0,io,0 4,out,0.0698 90,lin,0.0698");
    }

    static void a54(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 40;
        b.stopTick = 44;
        Anims.k(b.rightArm.pitch, "0,io,-0.9599 3,exp,-1.6581 40,lin,-1.6581");
        Anims.k(b.rightArm.yaw, "0,io,-0.2094 3,exp,-0.1396 40,lin,-0.1396");
        Anims.k(b.rightArm.roll, "0,io,0.1396 3,exp,0 40,lin,0");
        Anims.k(b.rightArm.bend, "0,io,-0.9599 3,exp,-0 40,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,-0.9599 3,exp,-1.6581 40,lin,-1.6581");
        Anims.k(b.leftArm.yaw, "0,io,0.2094 3,exp,0.1396 40,lin,0.1396");
        Anims.k(b.leftArm.roll, "0,io,-0.1396 3,exp,0 40,lin,0");
        Anims.k(b.leftArm.bend, "0,io,-0.9599 3,exp,-0 40,lin,-0");
        Anims.k(b.rightLeg.pitch, "0,io,-1.4835 3,exp,-1.4835 40,lin,-1.4835");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,exp,0 40,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0.1745 3,exp,0.1745 40,lin,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,1.4835 3,exp,1.4835 40,lin,1.4835");
        Anims.k(b.leftLeg.pitch, "0,io,-1.4835 3,exp,-1.4835 40,lin,-1.4835");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,exp,0 40,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,-0.1745 3,exp,-0.1745 40,lin,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,1.4835 3,exp,1.4835 40,lin,1.4835");
        Anims.k(b.torso.pitch, "0,io,0 3,exp,0 40,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 3,exp,0 40,lin,0");
        Anims.k(b.torso.roll, "0,io,0 3,exp,0 40,lin,0");
        Anims.k(b.torso.bend, "0,io,0.0698 3,exp,0.384 40,lin,0.384");
        Anims.k(b.head.pitch, "0,io,0 3,exp,-0.1745 40,lin,-0.1745");
        Anims.k(b.head.yaw, "0,io,0 3,exp,0 40,lin,0");
    }

    static void a55(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 60;
        b.stopTick = 64;
        Anims.k(b.rightArm.pitch, "0,io,0 2,exp,-1.6581 60,lin,-1.6581");
        Anims.k(b.rightArm.yaw, "0,io,0 2,exp,-0.6109 60,lin,-0.6109");
        Anims.k(b.rightArm.roll, "0,io,0 2,exp,0 60,lin,0");
        Anims.k(b.rightArm.bend, "0,io,-0 2,exp,-0 60,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 2,exp,0.8727 60,lin,0.8727");
        Anims.k(b.leftArm.yaw, "0,io,0 2,exp,0 60,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,exp,-0.5236 60,lin,-0.5236");
        Anims.k(b.leftArm.bend, "0,io,-0 2,exp,-0.2618 60,lin,-0.2618");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,exp,-0.9076 60,lin,-0.9076");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,exp,0 60,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,exp,0.1396 60,lin,0.1396");
        Anims.k(b.rightLeg.bend, "0,io,0 2,exp,0.9599 60,lin,0.9599");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,exp,0.7679 60,lin,0.7679");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,exp,0 60,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,exp,-0.1396 60,lin,-0.1396");
        Anims.k(b.leftLeg.bend, "0,io,0 2,exp,0.5236 60,lin,0.5236");
        Anims.k(b.torso.pitch, "0,io,0 2,exp,0 60,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 2,exp,-0.4887 60,lin,-0.4887");
        Anims.k(b.torso.roll, "0,io,0 2,exp,0 60,lin,0");
        Anims.k(b.torso.bend, "0,io,0 2,exp,0.5934 60,lin,0.5934");
        Anims.k(b.head.pitch, "0,io,0 2,exp,-0.384 60,lin,-0.384");
        Anims.k(b.head.yaw, "0,io,0 2,exp,0 60,lin,0");
        Anims.k(b.body.y, "0,io,0 2,exp,-0.34 60,lin,-0.34");
    }

    static void a56(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 60;
        b.stopTick = 64;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,0.3491 60,lin,0.3491");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,0 60,lin,0");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,0.5934 60,lin,0.5934");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-1.2217 60,lin,-1.2217");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,-0.4363 60,lin,-0.4363");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,0.5236 60,lin,0.5236");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,0 60,lin,0");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-1.4835 60,lin,-1.4835");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,-0.5934 60,lin,-0.5934");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0 60,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0.1396 60,lin,0.1396");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,0.6632 60,lin,0.6632");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,0.3491 60,lin,0.3491");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0 60,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,-0.2094 60,lin,-0.2094");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,0.3491 60,lin,0.3491");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0 60,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0.5236 60,lin,0.5236");
        Anims.k(b.torso.roll, "0,io,0 4,out,0 60,lin,0");
        Anims.k(b.torso.bend, "0,io,0 4,out,0.2443 60,lin,0.2443");
        Anims.k(b.head.pitch, "0,io,0 4,out,0.1396 60,lin,0.1396");
        Anims.k(b.head.yaw, "0,io,0 4,out,-0.4189 60,lin,-0.4189");
        Anims.k(b.body.y, "0,io,0 4,out,-0.2 60,lin,-0.2");
    }

    static void a57(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 60;
        b.stopTick = 64;
        Anims.k(b.rightArm.pitch, "0,io,0 5,back,-2.0595 8,exp,-2.234 60,lin,-2.234");
        Anims.k(b.rightArm.yaw, "0,io,0 5,back,-0.3142 8,exp,-0.1396 60,lin,-0.1396");
        Anims.k(b.rightArm.roll, "0,io,0 5,back,0.1047 8,exp,0.2443 60,lin,0.2443");
        Anims.k(b.rightArm.bend, "0,io,-0 5,back,-1.309 8,exp,-0.8727 60,lin,-0.8727");
        Anims.k(b.leftArm.pitch, "0,io,0 5,back,0.1396 8,exp,0.1396 60,lin,0.1396");
        Anims.k(b.leftArm.yaw, "0,io,0 5,back,0 8,exp,0 60,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 5,back,-0.384 8,exp,-0.384 60,lin,-0.384");
        Anims.k(b.leftArm.bend, "0,io,-0 5,back,-0.5236 8,exp,-0.5236 60,lin,-0.5236");
        Anims.k(b.rightLeg.pitch, "0,io,0 5,back,0 8,exp,0 60,lin,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 5,back,0 8,exp,0 60,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 5,back,0.1396 8,exp,0.1396 60,lin,0.1396");
        Anims.k(b.rightLeg.bend, "0,io,0 5,back,0 8,exp,0 60,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 5,back,-0.1396 8,exp,-0.1396 60,lin,-0.1396");
        Anims.k(b.leftLeg.yaw, "0,io,0 5,back,0 8,exp,0 60,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 5,back,-0.1745 8,exp,-0.1745 60,lin,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 5,back,0 8,exp,0 60,lin,0");
        Anims.k(b.torso.pitch, "0,io,0 5,back,0 8,exp,0 60,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 5,back,0.2443 8,exp,0.2443 60,lin,0.2443");
        Anims.k(b.torso.roll, "0,io,0 5,back,0 8,exp,0 60,lin,0");
        Anims.k(b.torso.bend, "0,io,0 5,back,-0.1047 8,exp,-0.1396 60,lin,-0.1396");
        Anims.k(b.head.pitch, "0,io,0 5,back,0.1047 8,exp,0.1047 60,lin,0.1047");
        Anims.k(b.head.yaw, "0,io,0 5,back,-0.1745 8,exp,-0.1745 60,lin,-0.1745");
    }

    static void a58(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 60;
        b.stopTick = 64;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,-1.5708 8,exp,-1.4835 60,lin,-1.4835");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,-1.0472 8,exp,0.6109 60,lin,0.6109");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,0 8,exp,0 60,lin,0");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-1.0472 8,exp,-0 60,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,0.1745 8,exp,0.3491 60,lin,0.3491");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,0 8,exp,0 60,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,-0.5236 8,exp,-0.7854 60,lin,-0.7854");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-0 8,exp,-0.3491 60,lin,-0.3491");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,0 8,exp,-0.3142 60,lin,-0.3142");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0 8,exp,0 60,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0 8,exp,0.2094 60,lin,0.2094");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,0 8,exp,0 60,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,0 8,exp,0.3491 60,lin,0.3491");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0 8,exp,0 60,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,0 8,exp,-0.2094 60,lin,-0.2094");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,0 8,exp,0 60,lin,0");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0 8,exp,0 60,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0.5585 8,exp,-0.384 60,lin,-0.384");
        Anims.k(b.torso.roll, "0,io,0 4,out,0 8,exp,0 60,lin,0");
        Anims.k(b.torso.bend, "0,io,0 4,out,0 8,exp,0.2094 60,lin,0.2094");
        Anims.k(b.head.pitch, "0,io,0 4,out,0 8,exp,-0.0698 60,lin,-0.0698");
        Anims.k(b.head.yaw, "0,io,0 4,out,0 8,exp,0.2443 60,lin,0.2443");
        Anims.k(b.body.y, "0,io,0 4,out,0 8,exp,-0.12 60,lin,-0.12");
    }

    static void a59(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 60;
        b.stopTick = 64;
        Anims.k(b.rightArm.pitch, "0,io,0 6,back,-0.3491 60,lin,-0.3491");
        Anims.k(b.rightArm.yaw, "0,io,0 6,back,0 60,lin,0");
        Anims.k(b.rightArm.roll, "0,io,0 6,back,1.309 60,lin,1.309");
        Anims.k(b.rightArm.bend, "0,io,-0 6,back,-0.1745 60,lin,-0.1745");
        Anims.k(b.leftArm.pitch, "0,io,0 6,back,-0.3491 60,lin,-0.3491");
        Anims.k(b.leftArm.yaw, "0,io,0 6,back,0 60,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 6,back,-1.309 60,lin,-1.309");
        Anims.k(b.leftArm.bend, "0,io,-0 6,back,-0.1745 60,lin,-0.1745");
        Anims.k(b.rightLeg.pitch, "0,io,0 6,back,0 60,lin,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 6,back,0 60,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 6,back,0.1396 60,lin,0.1396");
        Anims.k(b.rightLeg.bend, "0,io,0 6,back,0 60,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 6,back,0 60,lin,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 6,back,0 60,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 6,back,-0.1396 60,lin,-0.1396");
        Anims.k(b.leftLeg.bend, "0,io,0 6,back,0 60,lin,0");
        Anims.k(b.torso.pitch, "0,io,0 6,back,0 60,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 6,back,0 60,lin,0");
        Anims.k(b.torso.roll, "0,io,0 6,back,0 60,lin,0");
        Anims.k(b.torso.bend, "0,io,0 6,back,-0.1745 60,lin,-0.1745");
        Anims.k(b.head.pitch, "0,io,0 6,back,0.1745 60,lin,0.1745");
        Anims.k(b.head.yaw, "0,io,0 6,back,0 60,lin,0");
    }

    static void a60(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 4;
        b.stopTick = 8;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,0");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,0");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,0");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,0");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,0");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,0");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-0");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,0");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,0");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0");
        Anims.k(b.torso.roll, "0,io,0 4,out,0");
        Anims.k(b.torso.bend, "0,io,0 4,out,0");
    }

    static void a61(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 60;
        b.stopTick = 64;
        Anims.k(b.rightArm.pitch, "0,io,0 6,out,-1.6057 60,lin,-1.6057");
        Anims.k(b.rightArm.yaw, "0,io,0 6,out,-0.1745 60,lin,-0.1745");
        Anims.k(b.rightArm.roll, "0,io,0 6,out,0 60,lin,0");
        Anims.k(b.rightArm.bend, "0,io,-0 6,out,-0.1396 60,lin,-0.1396");
        Anims.k(b.leftArm.pitch, "0,io,0 6,out,-1.6057 60,lin,-1.6057");
        Anims.k(b.leftArm.yaw, "0,io,0 6,out,0.1745 60,lin,0.1745");
        Anims.k(b.leftArm.roll, "0,io,0 6,out,0 60,lin,0");
        Anims.k(b.leftArm.bend, "0,io,-0 6,out,-0.1396 60,lin,-0.1396");
        Anims.k(b.rightLeg.pitch, "0,io,0 6,out,-0.1396 60,lin,-0.1396");
        Anims.k(b.rightLeg.yaw, "0,io,0 6,out,0 60,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 6,out,0.3142 60,lin,0.3142");
        Anims.k(b.rightLeg.bend, "0,io,0 6,out,0.4887 60,lin,0.4887");
        Anims.k(b.leftLeg.pitch, "0,io,0 6,out,0.1396 60,lin,0.1396");
        Anims.k(b.leftLeg.yaw, "0,io,0 6,out,0 60,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 6,out,-0.3142 60,lin,-0.3142");
        Anims.k(b.leftLeg.bend, "0,io,0 6,out,0.4887 60,lin,0.4887");
        Anims.k(b.torso.pitch, "0,io,0 6,out,0 60,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 6,out,0 60,lin,0");
        Anims.k(b.torso.roll, "0,io,0 6,out,0 60,lin,0");
        Anims.k(b.torso.bend, "0,io,0 6,out,-0.2793 60,lin,-0.2793");
        Anims.k(b.head.pitch, "0,io,0 6,out,-0.1047 60,lin,-0.1047");
        Anims.k(b.head.yaw, "0,io,0 6,out,0 60,lin,0");
        Anims.k(b.body.y, "0,io,0 6,out,-0.2 60,lin,-0.2");
    }

    static void a62(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 26;
        b.stopTick = 30;
        Anims.k(b.rightArm.pitch, "0,io,-1.6057 3,exp,-1.2915 16,lin,-1.2915 26,io,0");
        Anims.k(b.rightArm.yaw, "0,io,-0.1745 3,exp,-0.1047 16,lin,-0.1047 26,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 3,exp,0.1396 16,lin,0.1396 26,io,0");
        Anims.k(b.rightArm.bend, "0,io,-0.1396 3,exp,-0 16,lin,-0 26,io,-0");
        Anims.k(b.leftArm.pitch, "0,io,-1.6057 3,exp,-1.2915 16,lin,-1.2915 26,io,0");
        Anims.k(b.leftArm.yaw, "0,io,0.1745 3,exp,0.1047 16,lin,0.1047 26,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,exp,-0.1396 16,lin,-0.1396 26,io,0");
        Anims.k(b.leftArm.bend, "0,io,-0.1396 3,exp,-0 16,lin,-0 26,io,-0");
        Anims.k(b.rightLeg.pitch, "0,io,-0.1396 3,exp,-0.733 16,lin,-0.733 26,io,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,exp,0 16,lin,0 26,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0.3142 3,exp,0.2094 16,lin,0.2094 26,io,0");
        Anims.k(b.rightLeg.bend, "0,io,0.4887 3,exp,0.8378 16,lin,0.8378 26,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0.1396 3,exp,0.5585 16,lin,0.5585 26,io,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,exp,0 16,lin,0 26,io,0");
        Anims.k(b.leftLeg.roll, "0,io,-0.3142 3,exp,-0.2094 16,lin,-0.2094 26,io,0");
        Anims.k(b.leftLeg.bend, "0,io,0.4887 3,exp,0.2793 16,lin,0.2793 26,io,0");
        Anims.k(b.torso.pitch, "0,io,0 3,exp,0 16,lin,0 26,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,exp,0 16,lin,0 26,io,0");
        Anims.k(b.torso.roll, "0,io,0 3,exp,0 16,lin,0 26,io,0");
        Anims.k(b.torso.bend, "0,io,-0.2793 3,exp,0.5934 16,lin,0.5934 26,io,0");
        Anims.k(b.head.pitch, "0,io,-0.1047 3,exp,-0.3142 16,lin,-0.3142 26,io,0");
        Anims.k(b.head.yaw, "0,io,0 3,exp,0 16,lin,0 26,io,0");
        Anims.k(b.body.y, "0,io,-0.2 3,exp,-0.22 16,lin,-0.22 26,io,0");
    }
}
