package com.sharkfin.hirechars.client;

import dev.kosmx.playerAnim.core.data.KeyframeAnimation;

/** tools/anim.py から作成。直接は編集しない (連携奥義の動き) */
final class Anims3 {

    static void a28(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 30;
        b.stopTick = 34;
        Anims.k(b.rightArm.pitch, "0,io,0 6,out,-0.5236 30,io,-0.5236");
        Anims.k(b.rightArm.yaw, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 6,out,0.3491 30,io,0.3491");
        Anims.k(b.rightArm.bend, "0,io,-0 6,out,-1.5708 30,io,-1.5708");
        Anims.k(b.leftArm.pitch, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.leftArm.yaw, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 6,out,-0.6981 30,io,-0.6981");
        Anims.k(b.leftArm.bend, "0,io,-0 6,out,-1.3963 30,io,-1.3963");
        Anims.k(b.rightLeg.pitch, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 6,out,0.2094 30,io,0.2094");
        Anims.k(b.rightLeg.bend, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 6,out,-0.2094 30,io,-0.2094");
        Anims.k(b.leftLeg.bend, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.torso.pitch, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.torso.yaw, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.torso.roll, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.torso.bend, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.head.pitch, "0,io,0 6,out,0.1396 30,io,0.1396");
        Anims.k(b.head.yaw, "0,io,0 6,out,0 30,io,0");
    }

    static void a29(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 30;
        b.stopTick = 34;
        Anims.k(b.rightArm.pitch, "0,io,0 6,out,-0.3491 30,io,-0.3491");
        Anims.k(b.rightArm.yaw, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 6,out,0.3142 30,io,0.3142");
        Anims.k(b.rightArm.bend, "0,io,-0 6,out,-0.6109 30,io,-0.6109");
        Anims.k(b.leftArm.pitch, "0,io,0 6,out,0.2618 30,io,0.2618");
        Anims.k(b.leftArm.yaw, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 6,out,-0.3142 30,io,-0.3142");
        Anims.k(b.leftArm.bend, "0,io,-0 6,out,-0.4363 30,io,-0.4363");
        Anims.k(b.rightLeg.pitch, "0,io,0 6,out,0.1745 30,io,0.1745");
        Anims.k(b.rightLeg.yaw, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 6,out,0.1745 30,io,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 6,out,-0.2094 30,io,-0.2094");
        Anims.k(b.leftLeg.yaw, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 6,out,-0.1745 30,io,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.torso.pitch, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.torso.yaw, "0,io,0 6,out,-0.2618 30,io,-0.2618");
        Anims.k(b.torso.roll, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.torso.bend, "0,io,0 6,out,0 30,io,0");
        Anims.k(b.body.y, "0,io,0 6,out,-0.08 30,io,-0.08");
    }

    static void a30(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 30;
        b.stopTick = 34;
        Anims.k(b.rightArm.pitch, "0,io,0 3,out,-1.2217 5,io,-0.7854 7,io,-1.309 9,io,-0.7854 11,out,-3.0543 12,io,-3.0543 15,exp,-1.2217 24,lin,-1.2217 30,io,0");
        Anims.k(b.rightArm.yaw, "0,io,0 3,out,-0.384 5,io,-0.384 7,io,-0.384 9,io,-0.384 11,out,0 12,io,0 15,exp,-0.5236 24,lin,-0.5236 30,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 3,out,0 5,io,0 7,io,0 9,io,0 11,out,0.3142 12,io,0.3142 15,exp,0 24,lin,0 30,io,0");
        Anims.k(b.rightArm.bend, "0,io,-0 3,out,-0.8727 5,io,-0.8727 7,io,-0.8727 9,io,-0.8727 11,out,-0.0873 12,io,-0.0873 15,exp,-0 24,lin,-0 30,io,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 3,out,-0.8727 5,io,-1.309 7,io,-0.7854 9,io,-1.309 11,out,-3.0543 12,io,-3.0543 15,exp,-1.0472 24,lin,-1.0472 30,io,0");
        Anims.k(b.leftArm.yaw, "0,io,0 3,out,0.384 5,io,0.384 7,io,0.384 9,io,0.384 11,out,0 12,io,0 15,exp,0.6981 24,lin,0.6981 30,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,out,0 5,io,0 7,io,0 9,io,0 11,out,-0.3142 12,io,-0.3142 15,exp,0 24,lin,0 30,io,0");
        Anims.k(b.leftArm.bend, "0,io,-0 3,out,-0.8727 5,io,-0.8727 7,io,-0.8727 9,io,-0.8727 11,out,-0.0873 12,io,-0.0873 15,exp,-0 24,lin,-0 30,io,-0");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,out,-1.0472 5,io,-1.0472 7,io,-1.0472 9,io,-1.0472 11,out,0 12,io,0 15,exp,0.3491 24,lin,0.3491 30,io,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,out,0 5,io,0 7,io,0 9,io,0 11,out,0 12,io,0 15,exp,0 24,lin,0 30,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,out,0.2094 5,io,0.2094 7,io,0.2094 9,io,0.2094 11,out,0 12,io,0 15,exp,0.1745 24,lin,0.1745 30,io,0");
        Anims.k(b.rightLeg.bend, "0,io,0 3,out,1.5708 5,io,1.5708 7,io,1.5708 9,io,1.5708 11,out,0 12,io,0 15,exp,0 24,lin,0 30,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,out,0.1745 5,io,0.1745 7,io,0.1745 9,io,0.1745 11,out,0 12,io,0 15,exp,-0.5236 24,lin,-0.5236 30,io,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,out,0 5,io,0 7,io,0 9,io,0 11,out,0 12,io,0 15,exp,0 24,lin,0 30,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,out,-0.2443 5,io,-0.2443 7,io,-0.2443 9,io,-0.2443 11,out,0 12,io,0 15,exp,-0.1745 24,lin,-0.1745 30,io,0");
        Anims.k(b.leftLeg.bend, "0,io,0 3,out,1.5708 5,io,1.5708 7,io,1.5708 9,io,1.5708 11,out,0 12,io,0 15,exp,0.5236 24,lin,0.5236 30,io,0");
        Anims.k(b.torso.pitch, "0,io,0 3,out,0 5,io,0 7,io,0 9,io,0 11,out,0 12,io,0 15,exp,0 24,lin,0 30,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,out,0 5,io,0 7,io,0 9,io,0 11,out,0 12,io,0 15,exp,0.6109 24,lin,0.6109 30,io,0");
        Anims.k(b.torso.roll, "0,io,0 3,out,0 5,io,0 7,io,0 9,io,0 11,out,0 12,io,0 15,exp,0 24,lin,0 30,io,0");
        Anims.k(b.torso.bend, "0,io,0 3,out,0.6632 5,io,0.6632 7,io,0.6632 9,io,0.6632 11,out,-0.2094 12,io,-0.2094 15,exp,0.384 24,lin,0.384 30,io,0");
        Anims.k(b.head.pitch, "0,io,0 3,out,0.0873 5,io,0.0873 7,io,0.0873 9,io,0.0873 11,out,-0.1745 12,io,-0.1745 15,exp,0 24,lin,0 30,io,0");
        Anims.k(b.head.yaw, "0,io,0 3,out,0 5,io,0 7,io,0 9,io,0 11,out,0 12,io,0 15,exp,0 24,lin,0 30,io,0");
        Anims.k(b.body.y, "0,io,0 3,out,-0.45 5,io,-0.45 7,io,-0.45 9,io,-0.45 11,out,0.1 12,io,0.1 15,exp,-0.2 24,lin,-0.2 30,io,0");
    }

    static void a31(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 8;
        b.stopTick = 12;
        Anims.k(b.rightArm.pitch, "0,io,0.6981 2,exp,-1.7453 8,lin,-1.7453");
        Anims.k(b.rightArm.yaw, "0,io,0 2,exp,-0.1745 8,lin,-0.1745");
        Anims.k(b.rightArm.roll, "0,io,0.5236 2,exp,0 8,lin,0");
        Anims.k(b.rightArm.bend, "0,io,-0 2,exp,-0 8,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0.7854 2,exp,1.0472 8,lin,1.0472");
        Anims.k(b.leftArm.yaw, "0,io,0 2,exp,0 8,lin,0");
        Anims.k(b.leftArm.roll, "0,io,-0.5236 2,exp,-0.6109 8,lin,-0.6109");
        Anims.k(b.leftArm.bend, "0,io,-0 2,exp,-0.1745 8,lin,-0.1745");
        Anims.k(b.rightLeg.pitch, "0,io,-0.9599 2,exp,-1.0472 8,lin,-1.0472");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,exp,0 8,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0.1047 2,exp,0.1745 8,lin,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0.5236 2,exp,0.8727 8,lin,0.8727");
        Anims.k(b.leftLeg.pitch, "0,io,0.6981 2,exp,0.7854 8,lin,0.7854");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,exp,0 8,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,-0.1047 2,exp,-0.1396 8,lin,-0.1396");
        Anims.k(b.leftLeg.bend, "0,io,1.0472 2,exp,0.6981 8,lin,0.6981");
        Anims.k(b.torso.pitch, "0,io,0 2,exp,0 8,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 2,exp,-0.6109 8,lin,-0.6109");
        Anims.k(b.torso.roll, "0,io,0 2,exp,0 8,lin,0");
        Anims.k(b.torso.bend, "0,io,0.7854 2,exp,0.6109 8,lin,0.6109");
        Anims.k(b.head.pitch, "0,io,-0.3491 2,exp,-0.2618 8,lin,-0.2618");
        Anims.k(b.head.yaw, "0,io,0 2,exp,0.4363 8,lin,0.4363");
        Anims.k(b.body.y, "0,io,-0.3 2,exp,-0.38 8,lin,-0.38");
    }

    static void a32(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 60;
        b.stopTick = 64;
        Anims.k(b.rightArm.pitch, "0,io,0 8,back,-0.9599 60,lin,-0.9599");
        Anims.k(b.rightArm.yaw, "0,io,0 8,back,-0.8378 60,lin,-0.8378");
        Anims.k(b.rightArm.roll, "0,io,0 8,back,0 60,lin,0");
        Anims.k(b.rightArm.bend, "0,io,-0 8,back,-1.6581 60,lin,-1.6581");
        Anims.k(b.leftArm.pitch, "0,io,0 8,back,-0.8378 60,lin,-0.8378");
        Anims.k(b.leftArm.yaw, "0,io,0 8,back,0.8378 60,lin,0.8378");
        Anims.k(b.leftArm.roll, "0,io,0 8,back,0 60,lin,0");
        Anims.k(b.leftArm.bend, "0,io,-0 8,back,-1.6581 60,lin,-1.6581");
        Anims.k(b.rightLeg.pitch, "0,io,0 8,back,0 60,lin,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 8,back,0 60,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 8,back,0.1745 60,lin,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 8,back,0 60,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 8,back,-0.1047 60,lin,-0.1047");
        Anims.k(b.leftLeg.yaw, "0,io,0 8,back,0 60,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 8,back,-0.1396 60,lin,-0.1396");
        Anims.k(b.leftLeg.bend, "0,io,0 8,back,0 60,lin,0");
        Anims.k(b.torso.pitch, "0,io,0 8,back,0 60,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 8,back,0.3142 60,lin,0.3142");
        Anims.k(b.torso.roll, "0,io,0 8,back,0 60,lin,0");
        Anims.k(b.torso.bend, "0,io,0 8,back,-0.1047 60,lin,-0.1047");
        Anims.k(b.head.pitch, "0,io,0 8,back,0.1745 60,lin,0.1745");
        Anims.k(b.head.yaw, "0,io,0 8,back,-0.2094 60,lin,-0.2094");
    }

    static void a33(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 34;
        b.stopTick = 38;
        Anims.k(b.rightArm.pitch, "0,io,0 6,back,-2.8798 15,io,-3.1067 18,exp,-1.6581 34,lin,-1.6581");
        Anims.k(b.rightArm.yaw, "0,io,0 6,back,0 15,io,0 18,exp,-0.1396 34,lin,-0.1396");
        Anims.k(b.rightArm.roll, "0,io,0 6,back,0.2443 15,io,0.1745 18,exp,0 34,lin,0");
        Anims.k(b.rightArm.bend, "0,io,-0 6,back,-0.2094 15,io,-0.4363 18,exp,-0 34,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 6,back,0.1745 15,io,0.1745 18,exp,0.6109 34,lin,0.6109");
        Anims.k(b.leftArm.yaw, "0,io,0 6,back,0 15,io,0 18,exp,0 34,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 6,back,-0.6109 15,io,-0.6109 18,exp,-0.5236 34,lin,-0.5236");
        Anims.k(b.leftArm.bend, "0,io,-0 6,back,-1.0472 15,io,-1.0472 18,exp,-0.6981 34,lin,-0.6981");
        Anims.k(b.rightLeg.pitch, "0,io,0 6,back,0 15,io,0 18,exp,0.3491 34,lin,0.3491");
        Anims.k(b.rightLeg.yaw, "0,io,0 6,back,0 15,io,0 18,exp,0 34,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 6,back,0.2443 15,io,0.2443 18,exp,0.2094 34,lin,0.2094");
        Anims.k(b.rightLeg.bend, "0,io,0 6,back,0 15,io,0 18,exp,0 34,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 6,back,0 15,io,0 18,exp,-0.6109 34,lin,-0.6109");
        Anims.k(b.leftLeg.yaw, "0,io,0 6,back,0 15,io,0 18,exp,0 34,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 6,back,-0.2443 15,io,-0.2443 18,exp,-0.2094 34,lin,-0.2094");
        Anims.k(b.leftLeg.bend, "0,io,0 6,back,0 15,io,0 18,exp,0.6109 34,lin,0.6109");
        Anims.k(b.torso.pitch, "0,io,0 6,back,0 15,io,0 18,exp,0 34,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 6,back,0 15,io,0 18,exp,0 34,lin,0");
        Anims.k(b.torso.roll, "0,io,0 6,back,0 15,io,0 18,exp,0 34,lin,0");
        Anims.k(b.torso.bend, "0,io,0 6,back,-0.1396 15,io,-0.2443 18,exp,0.4538 34,lin,0.4538");
        Anims.k(b.head.pitch, "0,io,0 6,back,-0.0873 15,io,-0.1396 18,exp,0 34,lin,0");
        Anims.k(b.head.yaw, "0,io,0 6,back,0 15,io,0 18,exp,0 34,lin,0");
        Anims.k(b.body.y, "0,io,0 6,back,0 15,io,0 18,exp,-0.22 34,lin,-0.22");
    }

    static void a34(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 30;
        b.stopTick = 34;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,-3.0543 8,in,-2.5307 12,out,-3.0543 16,in,-2.5307 30,io,-2.7925");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,0 8,in,0 12,out,0 16,in,0 30,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,0.6109 8,in,0.6109 12,out,0.6109 16,in,0.6109 30,io,0.6109");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-0.1745 8,in,-0.1745 12,out,-0.1745 16,in,-0.1745 30,io,-0.1745");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,-3.0543 8,in,-2.5307 12,out,-3.0543 16,in,-2.5307 30,io,-2.7925");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,0 8,in,0 12,out,0 16,in,0 30,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,-0.6109 8,in,-0.6109 12,out,-0.6109 16,in,-0.6109 30,io,-0.6109");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-0.1745 8,in,-0.1745 12,out,-0.1745 16,in,-0.1745 30,io,-0.1745");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,0 8,in,0 12,out,0 16,in,0 30,io,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0 8,in,0 12,out,0 16,in,0 30,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0.2443 8,in,0.2443 12,out,0.2443 16,in,0.2443 30,io,0.2443");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,0.3491 8,in,0.3491 12,out,0.3491 16,in,0.3491 30,io,0.3491");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,0 8,in,0 12,out,0 16,in,0 30,io,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0 8,in,0 12,out,0 16,in,0 30,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,-0.2443 8,in,-0.2443 12,out,-0.2443 16,in,-0.2443 30,io,-0.2443");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,0.3491 8,in,0.3491 12,out,0.3491 16,in,0.3491 30,io,0.3491");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0 8,in,0 12,out,0 16,in,0 30,io,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0 8,in,0 12,out,0 16,in,0 30,io,0");
        Anims.k(b.torso.roll, "0,io,0 4,out,0 8,in,0 12,out,0 16,in,0 30,io,0");
        Anims.k(b.torso.bend, "0,io,0 4,out,0 8,in,0 12,out,0 16,in,0 30,io,0");
        Anims.k(b.head.pitch, "0,io,0 4,out,-0.1396 8,in,-0.1396 12,out,-0.1396 16,in,-0.1396 30,io,-0.1396");
        Anims.k(b.head.yaw, "0,io,0 4,out,0 8,in,0 12,out,0 16,in,0 30,io,0");
        Anims.k(b.body.y, "0,io,0 4,out,0.45 8,in,0 12,out,0.45 16,in,0 30,io,0");
    }

    static void a35(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 17;
        b.stopTick = 21;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,-1.6581 8,back,-1.8326 13,io,-0.3491 17,io,-0.3491");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,-0.7854 8,back,-0.3491 13,io,0 17,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,0 8,back,0 13,io,0.5236 17,io,0.5236");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-0.6981 8,back,-0 13,io,-1.9199 17,io,-1.9199");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,-1.6581 8,back,-1.8326 13,io,-0.3491 17,io,-0.3491");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,0.7854 8,back,0.3491 13,io,0 17,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,0 8,back,0 13,io,-0.5236 17,io,-0.5236");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-0.6981 8,back,-0 13,io,-1.9199 17,io,-1.9199");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,0 8,back,0 13,io,0 17,io,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0 8,back,0 13,io,0 17,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0.1745 8,back,0.1745 13,io,0 17,io,0");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,0 8,back,0 13,io,0 17,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,0 8,back,0 13,io,0 17,io,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0 8,back,0 13,io,0 17,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,-0.1745 8,back,-0.1745 13,io,0 17,io,0");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,0 8,back,0 13,io,0 17,io,0");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0 8,back,0 13,io,0 17,io,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0 8,back,0 13,io,0 17,io,0");
        Anims.k(b.torso.roll, "0,io,0 4,out,0 8,back,0 13,io,0 17,io,0");
        Anims.k(b.torso.bend, "0,io,0 4,out,-0.1047 8,back,-0.1745 13,io,0.0698 17,io,0.0698");
        Anims.k(b.head.pitch, "0,io,0 4,out,0.1396 8,back,-0.1396 13,io,0 17,io,0");
        Anims.k(b.head.yaw, "0,io,0 4,out,0 8,back,0 13,io,0.3142 17,io,-0.3142");
        Anims.k(b.body.y, "0,io,0 4,out,0 8,back,0 13,io,-0.06 17,io,-0.06");
    }

    static void a36(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 20;
        b.stopTick = 24;
        Anims.k(b.rightArm.pitch, "0,io,0 2,exp,-0.9599 4,exp,-1.4312 6,exp,-0.9599 8,exp,-1.4312 10,exp,-0.9599 12,exp,-1.4312 14,exp,-0.9599 16,exp,-1.4312 18,exp,-0.9599 20,exp,-1.4312");
        Anims.k(b.rightArm.yaw, "0,io,0 2,exp,-0.2793 4,exp,-0.2793 6,exp,-0.2793 8,exp,-0.2793 10,exp,-0.2793 12,exp,-0.2793 14,exp,-0.2793 16,exp,-0.2793 18,exp,-0.2793 20,exp,-0.2793");
        Anims.k(b.rightArm.roll, "0,io,0 2,exp,0 4,exp,0 6,exp,0 8,exp,0 10,exp,0 12,exp,0 14,exp,0 16,exp,0 18,exp,0 20,exp,0");
        Anims.k(b.rightArm.bend, "0,io,-0 2,exp,-0.9599 4,exp,-0.9599 6,exp,-0.9599 8,exp,-0.9599 10,exp,-0.9599 12,exp,-0.9599 14,exp,-0.9599 16,exp,-0.9599 18,exp,-0.9599 20,exp,-0.9599");
        Anims.k(b.leftArm.pitch, "0,io,0 2,exp,-1.4312 4,exp,-0.9599 6,exp,-1.4312 8,exp,-0.9599 10,exp,-1.4312 12,exp,-0.9599 14,exp,-1.4312 16,exp,-0.9599 18,exp,-1.4312 20,exp,-0.9599");
        Anims.k(b.leftArm.yaw, "0,io,0 2,exp,0.2793 4,exp,0.2793 6,exp,0.2793 8,exp,0.2793 10,exp,0.2793 12,exp,0.2793 14,exp,0.2793 16,exp,0.2793 18,exp,0.2793 20,exp,0.2793");
        Anims.k(b.leftArm.roll, "0,io,0 2,exp,0 4,exp,0 6,exp,0 8,exp,0 10,exp,0 12,exp,0 14,exp,0 16,exp,0 18,exp,0 20,exp,0");
        Anims.k(b.leftArm.bend, "0,io,-0 2,exp,-0.9599 4,exp,-0.9599 6,exp,-0.9599 8,exp,-0.9599 10,exp,-0.9599 12,exp,-0.9599 14,exp,-0.9599 16,exp,-0.9599 18,exp,-0.9599 20,exp,-0.9599");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,exp,-0.384 4,exp,-0.384 6,exp,-0.384 8,exp,-0.384 10,exp,-0.384 12,exp,-0.384 14,exp,-0.384 16,exp,-0.384 18,exp,-0.384 20,exp,-0.384");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,exp,0 4,exp,0 6,exp,0 8,exp,0 10,exp,0 12,exp,0 14,exp,0 16,exp,0 18,exp,0 20,exp,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,exp,0.2443 4,exp,0.2443 6,exp,0.2443 8,exp,0.2443 10,exp,0.2443 12,exp,0.2443 14,exp,0.2443 16,exp,0.2443 18,exp,0.2443 20,exp,0.2443");
        Anims.k(b.rightLeg.bend, "0,io,0 2,exp,0.6632 4,exp,0.6632 6,exp,0.6632 8,exp,0.6632 10,exp,0.6632 12,exp,0.6632 14,exp,0.6632 16,exp,0.6632 18,exp,0.6632 20,exp,0.6632");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,exp,0.1396 4,exp,0.1396 6,exp,0.1396 8,exp,0.1396 10,exp,0.1396 12,exp,0.1396 14,exp,0.1396 16,exp,0.1396 18,exp,0.1396 20,exp,0.1396");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,exp,0 4,exp,0 6,exp,0 8,exp,0 10,exp,0 12,exp,0 14,exp,0 16,exp,0 18,exp,0 20,exp,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,exp,-0.2443 4,exp,-0.2443 6,exp,-0.2443 8,exp,-0.2443 10,exp,-0.2443 12,exp,-0.2443 14,exp,-0.2443 16,exp,-0.2443 18,exp,-0.2443 20,exp,-0.2443");
        Anims.k(b.leftLeg.bend, "0,io,0 2,exp,0.5934 4,exp,0.5934 6,exp,0.5934 8,exp,0.5934 10,exp,0.5934 12,exp,0.5934 14,exp,0.5934 16,exp,0.5934 18,exp,0.5934 20,exp,0.5934");
        Anims.k(b.torso.pitch, "0,io,0 2,exp,0 4,exp,0 6,exp,0 8,exp,0 10,exp,0 12,exp,0 14,exp,0 16,exp,0 18,exp,0 20,exp,0");
        Anims.k(b.torso.yaw, "0,io,0 2,exp,0 4,exp,0 6,exp,0 8,exp,0 10,exp,0 12,exp,0 14,exp,0 16,exp,0 18,exp,0 20,exp,0");
        Anims.k(b.torso.roll, "0,io,0 2,exp,0 4,exp,0 6,exp,0 8,exp,0 10,exp,0 12,exp,0 14,exp,0 16,exp,0 18,exp,0 20,exp,0");
        Anims.k(b.torso.bend, "0,io,0 2,exp,0.4189 4,exp,0.4189 6,exp,0.4189 8,exp,0.4189 10,exp,0.4189 12,exp,0.4189 14,exp,0.4189 16,exp,0.4189 18,exp,0.4189 20,exp,0.4189");
        Anims.k(b.head.pitch, "0,io,0 2,exp,0.2094 4,exp,0.2094 6,exp,0.2094 8,exp,0.2094 10,exp,0.2094 12,exp,0.2094 14,exp,0.2094 16,exp,0.2094 18,exp,0.2094 20,exp,0.2094");
        Anims.k(b.head.yaw, "0,io,0 2,exp,-0.1396 4,exp,0 6,exp,0.1396 8,exp,0 10,exp,-0.1396 12,exp,0 14,exp,0.1396 16,exp,0 18,exp,-0.1396 20,exp,0");
        Anims.k(b.body.y, "0,io,0 2,exp,-0.18 4,exp,-0.18 6,exp,-0.18 8,exp,-0.18 10,exp,-0.18 12,exp,-0.18 14,exp,-0.18 16,exp,-0.18 18,exp,-0.18 20,exp,-0.18");
    }

    static void a37(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 14;
        b.stopTick = 18;
        Anims.k(b.rightArm.pitch, "0,io,-1.2217 3,out,-3.3161 5,exp,-0.9599 14,lin,-0.9599");
        Anims.k(b.rightArm.yaw, "0,io,-0.2793 3,out,0 5,exp,-0.3142 14,lin,-0.3142");
        Anims.k(b.rightArm.roll, "0,io,0 3,out,0.3491 5,exp,0 14,lin,0");
        Anims.k(b.rightArm.bend, "0,io,-0.9599 3,out,-0.5236 5,exp,-0 14,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,-1.2217 3,out,-0.6981 5,exp,0.6109 14,lin,0.6109");
        Anims.k(b.leftArm.yaw, "0,io,0.2793 3,out,0 5,exp,0 14,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,out,-0.7854 5,exp,-0.6981 14,lin,-0.6981");
        Anims.k(b.leftArm.bend, "0,io,-0.9599 3,out,-0.5236 5,exp,-0.3491 14,lin,-0.3491");
        Anims.k(b.rightLeg.pitch, "0,io,-0.384 3,out,0 5,exp,-0.7854 14,lin,-0.7854");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,out,0 5,exp,0 14,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0.2443 3,out,0.2094 5,exp,0.2793 14,lin,0.2793");
        Anims.k(b.rightLeg.bend, "0,io,0.6632 3,out,0 5,exp,1.2217 14,lin,1.2217");
        Anims.k(b.leftLeg.pitch, "0,io,0.1396 3,out,0 5,exp,0.5236 14,lin,0.5236");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,out,0 5,exp,0 14,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,-0.2443 3,out,-0.2094 5,exp,-0.2793 14,lin,-0.2793");
        Anims.k(b.leftLeg.bend, "0,io,0.5934 3,out,0 5,exp,1.0472 14,lin,1.0472");
        Anims.k(b.torso.pitch, "0,io,0 3,out,0 5,exp,0 14,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 3,out,0 5,exp,0 14,lin,0");
        Anims.k(b.torso.roll, "0,io,0 3,out,0 5,exp,0 14,lin,0");
        Anims.k(b.torso.bend, "0,io,0.4189 3,out,-0.3142 5,exp,0.8029 14,lin,0.8029");
        Anims.k(b.head.pitch, "0,io,0.2094 3,out,-0.1745 5,exp,-0.3142 14,lin,-0.3142");
        Anims.k(b.head.yaw, "0,io,0 3,out,0 5,exp,0 14,lin,0");
        Anims.k(b.body.y, "0,io,-0.18 3,out,0.12 5,exp,-0.42 14,lin,-0.42");
    }

    static void a38(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 12;
        b.stopTick = 16;
        Anims.k(b.rightArm.pitch, "0,io,0 2,out,-0.6981 4,back,-1.6057 12,lin,-1.6057");
        Anims.k(b.rightArm.yaw, "0,io,0 2,out,0.7854 4,back,-0.1047 12,lin,-0.1047");
        Anims.k(b.rightArm.roll, "0,io,0 2,out,0.5236 4,back,0 12,lin,0");
        Anims.k(b.rightArm.bend, "0,io,-0 2,out,-1.7453 4,back,-0 12,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 2,out,-0.4363 4,back,-0.4363 12,lin,-0.4363");
        Anims.k(b.leftArm.yaw, "0,io,0 2,out,0 4,back,0 12,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,out,-1.2217 4,back,-1.2217 12,lin,-1.2217");
        Anims.k(b.leftArm.bend, "0,io,-0 2,out,-1.8326 4,back,-1.8326 12,lin,-1.8326");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,out,0 4,back,0.1396 12,lin,0.1396");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,out,0 4,back,0 12,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,out,0 4,back,0.2443 12,lin,0.2443");
        Anims.k(b.rightLeg.bend, "0,io,0 2,out,0 4,back,0 12,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,out,0 4,back,-0.1745 12,lin,-0.1745");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,out,0 4,back,0 12,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,out,0 4,back,-0.2443 12,lin,-0.2443");
        Anims.k(b.leftLeg.bend, "0,io,0 2,out,0 4,back,0 12,lin,0");
        Anims.k(b.torso.pitch, "0,io,0 2,out,0 4,back,0 12,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 2,out,0.5236 4,back,-0.4887 12,lin,-0.4887");
        Anims.k(b.torso.roll, "0,io,0 2,out,0 4,back,0 12,lin,0");
        Anims.k(b.torso.bend, "0,io,0 2,out,0 4,back,0 12,lin,0");
        Anims.k(b.head.pitch, "0,io,0 2,out,0 4,back,0 12,lin,0");
        Anims.k(b.head.yaw, "0,io,0 2,out,0 4,back,0.384 12,lin,0.384");
        Anims.k(b.body.y, "0,io,0 2,out,0 4,back,-0.05 12,lin,-0.05");
    }

    static void a39(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 12;
        b.stopTick = 16;
        Anims.k(b.rightArm.pitch, "0,io,0 2,out,-0.8727 4,exp,0.5236 12,lin,0.5236");
        Anims.k(b.rightArm.yaw, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.rightArm.roll, "0,io,0 2,out,0.5236 4,exp,0.9599 12,lin,0.9599");
        Anims.k(b.rightArm.bend, "0,io,-0 2,out,-1.0472 4,exp,-0.2618 12,lin,-0.2618");
        Anims.k(b.leftArm.pitch, "0,io,0 2,out,-0.8727 4,exp,-0.5236 12,lin,-0.5236");
        Anims.k(b.leftArm.yaw, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,out,-0.5236 4,exp,-1.0472 12,lin,-1.0472");
        Anims.k(b.leftArm.bend, "0,io,-0 2,out,-1.0472 4,exp,-0.2618 12,lin,-0.2618");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,out,-1.0472 4,exp,-1.9548 12,lin,-1.9548");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,out,0.1047 4,exp,0.1047 12,lin,0.1047");
        Anims.k(b.rightLeg.bend, "0,io,0 2,out,2.0071 4,exp,0 12,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,out,0.1745 4,exp,0.3491 12,lin,0.3491");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,out,-0.1396 4,exp,-0.1396 12,lin,-0.1396");
        Anims.k(b.leftLeg.bend, "0,io,0 2,out,0.6981 4,exp,0.9599 12,lin,0.9599");
        Anims.k(b.torso.pitch, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.torso.roll, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.torso.bend, "0,io,0 2,out,0.2094 4,exp,-0.4189 12,lin,-0.4189");
        Anims.k(b.head.pitch, "0,io,0 2,out,0 4,exp,0.1745 12,lin,0.1745");
        Anims.k(b.head.yaw, "0,io,0 2,out,0 4,exp,0 12,lin,0");
    }

    static void a40(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 12;
        b.stopTick = 16;
        Anims.k(b.rightArm.pitch, "0,io,0 2,out,-1.6057 5,exp,-1.6057 12,lin,-1.6057");
        Anims.k(b.rightArm.yaw, "0,io,0 2,out,-1.4835 5,exp,1.2217 12,lin,1.2217");
        Anims.k(b.rightArm.roll, "0,io,0 2,out,0 5,exp,0 12,lin,0");
        Anims.k(b.rightArm.bend, "0,io,-0 2,out,-0.1745 5,exp,-0 12,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 2,out,0.3491 5,exp,0.1745 12,lin,0.1745");
        Anims.k(b.leftArm.yaw, "0,io,0 2,out,0 5,exp,0 12,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,out,-0.7854 5,exp,-0.5236 12,lin,-0.5236");
        Anims.k(b.leftArm.bend, "0,io,-0 2,out,-0.5236 5,exp,-0.5236 12,lin,-0.5236");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,out,0 5,exp,-0.3491 12,lin,-0.3491");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,out,0 5,exp,0 12,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,out,0 5,exp,0.2443 12,lin,0.2443");
        Anims.k(b.rightLeg.bend, "0,io,0 2,out,0 5,exp,0.5236 12,lin,0.5236");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,out,0 5,exp,0.3142 12,lin,0.3142");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,out,0 5,exp,0 12,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,out,0 5,exp,-0.2443 12,lin,-0.2443");
        Anims.k(b.leftLeg.bend, "0,io,0 2,out,0 5,exp,0.4363 12,lin,0.4363");
        Anims.k(b.torso.pitch, "0,io,0 2,out,0 5,exp,0 12,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 2,out,-0.9599 5,exp,0.7854 12,lin,0.7854");
        Anims.k(b.torso.roll, "0,io,0 2,out,0 5,exp,0 12,lin,0");
        Anims.k(b.torso.bend, "0,io,0 2,out,0.1396 5,exp,0.2443 12,lin,0.2443");
        Anims.k(b.body.y, "0,io,0 2,out,0 5,exp,-0.16 12,lin,-0.16");
    }

    static void a41(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 12;
        b.stopTick = 16;
        Anims.k(b.rightArm.pitch, "0,io,0 3,out,-1.2217 7,exp,-0.3491 12,lin,-0.3491");
        Anims.k(b.rightArm.yaw, "0,io,0 3,out,-0.9599 7,exp,0 12,lin,0");
        Anims.k(b.rightArm.roll, "0,io,0 3,out,0 7,exp,2.1817 12,lin,2.1817");
        Anims.k(b.rightArm.bend, "0,io,-0 3,out,-1.3963 7,exp,-0 12,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 3,out,-1.2217 7,exp,-0.3491 12,lin,-0.3491");
        Anims.k(b.leftArm.yaw, "0,io,0 3,out,0.9599 7,exp,0 12,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,out,0 7,exp,-2.1817 12,lin,-2.1817");
        Anims.k(b.leftArm.bend, "0,io,-0 3,out,-1.3963 7,exp,-0 12,lin,-0");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,out,-1.2217 7,exp,0.3142 12,lin,0.3142");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,out,0 7,exp,0 12,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,out,0.1396 7,exp,0.4887 12,lin,0.4887");
        Anims.k(b.rightLeg.bend, "0,io,0 3,out,1.9199 7,exp,0 12,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,out,-1.0472 7,exp,0.3142 12,lin,0.3142");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,out,0 7,exp,0 12,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,out,-0.1396 7,exp,-0.4887 12,lin,-0.4887");
        Anims.k(b.leftLeg.bend, "0,io,0 3,out,1.7453 7,exp,0 12,lin,0");
        Anims.k(b.torso.pitch, "0,io,0 3,out,0 7,exp,0 12,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 3,out,0 7,exp,0 12,lin,0");
        Anims.k(b.torso.roll, "0,io,0 3,out,0 7,exp,0 12,lin,0");
        Anims.k(b.torso.bend, "0,io,0 3,out,0.4887 7,exp,-0.3491 12,lin,-0.3491");
        Anims.k(b.head.pitch, "0,io,0 3,out,0.1745 7,exp,-0.2443 12,lin,-0.2443");
        Anims.k(b.head.yaw, "0,io,0 3,out,0 7,exp,0 12,lin,0");
        Anims.k(b.body.yaw, "0,io,0 3,out,0 7,exp,6.2832 12,lin,6.2832");
    }

    static void a42(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 12;
        b.stopTick = 16;
        Anims.k(b.rightArm.pitch, "0,io,0 2,out,0.6109 4,exp,-3.1067 12,lin,-3.1067");
        Anims.k(b.rightArm.yaw, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.rightArm.roll, "0,io,0 2,out,0.3491 4,exp,0.1047 12,lin,0.1047");
        Anims.k(b.rightArm.bend, "0,io,-0 2,out,-1.6581 4,exp,-0 12,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 2,out,-1.0472 4,exp,0.5236 12,lin,0.5236");
        Anims.k(b.leftArm.yaw, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,out,-0.3491 4,exp,-0.6109 12,lin,-0.6109");
        Anims.k(b.leftArm.bend, "0,io,-0 2,out,-1.0472 4,exp,-0.5236 12,lin,-0.5236");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,out,-0.9599 4,exp,0.1745 12,lin,0.1745");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,out,0.1745 4,exp,0.1047 12,lin,0.1047");
        Anims.k(b.rightLeg.bend, "0,io,0 2,out,1.4835 4,exp,0 12,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,out,0.3491 4,exp,-1.2217 12,lin,-1.2217");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,out,-0.1745 4,exp,-0.1396 12,lin,-0.1396");
        Anims.k(b.leftLeg.bend, "0,io,0 2,out,1.0472 4,exp,1.6581 12,lin,1.6581");
        Anims.k(b.torso.pitch, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 2,out,0.5236 4,exp,-0.6109 12,lin,-0.6109");
        Anims.k(b.torso.roll, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.torso.bend, "0,io,0 2,out,0.6981 4,exp,-0.3142 12,lin,-0.3142");
        Anims.k(b.head.pitch, "0,io,0 2,out,0 4,exp,-0.3142 12,lin,-0.3142");
        Anims.k(b.head.yaw, "0,io,0 2,out,0 4,exp,0 12,lin,0");
        Anims.k(b.body.y, "0,io,0 2,out,-0.3 4,exp,0.2 12,lin,0.2");
    }

    static void a43(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 40;
        b.stopTick = 44;
        Anims.k(b.rightArm.pitch, "0,io,0 2,exp,-0.5236 9,lin,-0.5236 15,back,0 40,lin,0");
        Anims.k(b.rightArm.yaw, "0,io,0 2,exp,0 9,lin,0 15,back,0 40,lin,0");
        Anims.k(b.rightArm.roll, "0,io,0 2,exp,0.5236 9,lin,0.5236 15,back,0.2094 40,lin,0.2094");
        Anims.k(b.rightArm.bend, "0,io,-0 2,exp,-0.1745 9,lin,-0.1745 15,back,-0 40,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 2,exp,0.5236 9,lin,0.5236 15,back,0 40,lin,0");
        Anims.k(b.leftArm.yaw, "0,io,0 2,exp,0 9,lin,0 15,back,0 40,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,exp,-0.9599 9,lin,-0.9599 15,back,-0.2094 40,lin,-0.2094");
        Anims.k(b.leftArm.bend, "0,io,-0 2,exp,-0.5236 9,lin,-0.5236 15,back,-0 40,lin,-0");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,exp,-1.309 9,lin,-1.309 15,back,0 40,lin,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,exp,0 9,lin,0 15,back,0 40,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,exp,0.3142 9,lin,0.3142 15,back,0 40,lin,0");
        Anims.k(b.rightLeg.bend, "0,io,0 2,exp,1.8326 9,lin,1.8326 15,back,0 40,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,exp,0.6109 9,lin,0.6109 15,back,0 40,lin,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,exp,0 9,lin,0 15,back,0 40,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,exp,-0.2793 9,lin,-0.2793 15,back,0 40,lin,0");
        Anims.k(b.leftLeg.bend, "0,io,0 2,exp,1.8326 9,lin,1.8326 15,back,0 40,lin,0");
        Anims.k(b.torso.pitch, "0,io,0 2,exp,0 9,lin,0 15,back,0 40,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 2,exp,0 9,lin,0 15,back,0 40,lin,0");
        Anims.k(b.torso.roll, "0,io,0 2,exp,0 9,lin,0 15,back,0 40,lin,0");
        Anims.k(b.torso.bend, "0,io,0 2,exp,0.8378 9,lin,0.8378 15,back,0 40,lin,0");
        Anims.k(b.head.pitch, "0,io,0 2,exp,-0.1745 9,lin,-0.1745 15,back,0 40,lin,0");
        Anims.k(b.head.yaw, "0,io,0 2,exp,0 9,lin,0 15,back,0 40,lin,0");
        Anims.k(b.body.y, "0,io,0 2,exp,-0.62 9,lin,-0.62 15,back,0 40,lin,0");
    }

    static void a44(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 20;
        b.stopTick = 24;
        Anims.k(b.rightArm.pitch, "0,io,0 2,out,0.5236 5,exp,-3.351 9,io,-3.4907 11,exp,-0.8727 20,lin,-0.8727");
        Anims.k(b.rightArm.yaw, "0,io,0 2,out,0 5,exp,0 9,io,0 11,exp,-0.2094 20,lin,-0.2094");
        Anims.k(b.rightArm.roll, "0,io,0 2,out,0.3491 5,exp,0.2443 9,io,0.2443 11,exp,0 20,lin,0");
        Anims.k(b.rightArm.bend, "0,io,-0 2,out,-0 5,exp,-0.3491 9,io,-0.6981 11,exp,-0 20,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 2,out,0.5236 5,exp,-3.351 9,io,-3.4907 11,exp,-0.8727 20,lin,-0.8727");
        Anims.k(b.leftArm.yaw, "0,io,0 2,out,0 5,exp,0 9,io,0 11,exp,0.2094 20,lin,0.2094");
        Anims.k(b.leftArm.roll, "0,io,0 2,out,-0.3491 5,exp,-0.2443 9,io,-0.2443 11,exp,0 20,lin,0");
        Anims.k(b.leftArm.bend, "0,io,-0 2,out,-0 5,exp,-0.3491 9,io,-0.6981 11,exp,-0 20,lin,-0");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,out,-1.0472 5,exp,0.3491 9,io,0.4363 11,exp,-1.0472 20,lin,-1.0472");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,out,0 5,exp,0 9,io,0 11,exp,0 20,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,out,0.1745 5,exp,0.1745 9,io,0.1745 11,exp,0.2094 20,lin,0.2094");
        Anims.k(b.rightLeg.bend, "0,io,0 2,out,1.7453 5,exp,1.2217 9,io,1.4835 11,exp,0.6981 20,lin,0.6981");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,out,-1.0472 5,exp,0.5236 9,io,0.6109 11,exp,-0.6981 20,lin,-0.6981");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,out,0 5,exp,0 9,io,0 11,exp,0 20,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,out,-0.1745 5,exp,-0.1745 9,io,-0.1745 11,exp,-0.2094 20,lin,-0.2094");
        Anims.k(b.leftLeg.bend, "0,io,0 2,out,1.7453 5,exp,1.6581 9,io,1.8326 11,exp,0.6981 20,lin,0.6981");
        Anims.k(b.torso.pitch, "0,io,0 2,out,0 5,exp,0 9,io,0 11,exp,0 20,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 2,out,0 5,exp,0 9,io,0 11,exp,0 20,lin,0");
        Anims.k(b.torso.roll, "0,io,0 2,out,0 5,exp,0 9,io,0 11,exp,0 20,lin,0");
        Anims.k(b.torso.bend, "0,io,0 2,out,0.6632 5,exp,-0.4887 9,io,-0.5934 11,exp,0.9599 20,lin,0.9599");
        Anims.k(b.head.pitch, "0,io,0 2,out,0 5,exp,-0.2618 9,io,-0.3142 11,exp,-0.3491 20,lin,-0.3491");
        Anims.k(b.head.yaw, "0,io,0 2,out,0 5,exp,0 9,io,0 11,exp,0 20,lin,0");
        Anims.k(b.body.y, "0,io,0 2,out,-0.55 5,exp,0 9,io,0 11,exp,0 20,lin,0");
    }

    static void a45(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 80;
        b.stopTick = 84;
        Anims.k(b.rightArm.pitch, "0,io,0 6,back,-0.8378 80,lin,-0.8378");
        Anims.k(b.rightArm.yaw, "0,io,0 6,back,-0.5236 80,lin,-0.5236");
        Anims.k(b.rightArm.roll, "0,io,0 6,back,0.6109 80,lin,0.6109");
        Anims.k(b.rightArm.bend, "0,io,-0 6,back,-2.2689 80,lin,-2.2689");
        Anims.k(b.leftArm.pitch, "0,io,0 6,back,-0.2618 80,lin,-0.2618");
        Anims.k(b.leftArm.yaw, "0,io,0 6,back,0 80,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 6,back,-1.0472 80,lin,-1.0472");
        Anims.k(b.leftArm.bend, "0,io,-0 6,back,-1.7453 80,lin,-1.7453");
        Anims.k(b.rightLeg.pitch, "0,io,0 6,back,0 80,lin,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 6,back,0 80,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 6,back,0.2094 80,lin,0.2094");
        Anims.k(b.rightLeg.bend, "0,io,0 6,back,0 80,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 6,back,-0.2443 80,lin,-0.2443");
        Anims.k(b.leftLeg.yaw, "0,io,0 6,back,0 80,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 6,back,-0.1745 80,lin,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 6,back,0.4538 80,lin,0.4538");
        Anims.k(b.torso.pitch, "0,io,0 6,back,0 80,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 6,back,0.2443 80,lin,0.2443");
        Anims.k(b.torso.roll, "0,io,0 6,back,0 80,lin,0");
        Anims.k(b.torso.bend, "0,io,0 6,back,-0.1047 80,lin,-0.1047");
        Anims.k(b.head.pitch, "0,io,0 6,back,-0.0698 80,lin,-0.0698");
        Anims.k(b.head.yaw, "0,io,0 6,back,-0.2443 80,lin,-0.2443");
        Anims.k(b.body.y, "0,io,0 6,back,-0.04 80,lin,-0.04");
    }

    static void a46(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 30;
        b.stopTick = 34;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,-2.9671 30,lin,-2.9671");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,-0.5236 30,lin,-0.5236");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-0 30,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,-0.1396 30,lin,-0.1396");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-0 30,lin,-0");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.torso.roll, "0,io,0 4,out,0 30,lin,0");
        Anims.k(b.torso.bend, "0,io,0 4,out,0 30,lin,0");
    }

    static void a47(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 14;
        b.stopTick = 18;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,0.7854 14,lin,0.7854");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,0 14,lin,0");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,0.5236 14,lin,0.5236");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-0.3491 14,lin,-0.3491");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,-0.6109 14,lin,-0.6109");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,0 14,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,-0.3491 14,lin,-0.3491");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-1.2217 14,lin,-1.2217");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,-1.309 14,lin,-1.309");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0 14,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0.1745 14,lin,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,1.6581 14,lin,1.6581");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,0.7854 14,lin,0.7854");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0 14,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,-0.1745 14,lin,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,0.9599 14,lin,0.9599");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0 14,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0 14,lin,0");
        Anims.k(b.torso.roll, "0,io,0 4,out,0 14,lin,0");
        Anims.k(b.torso.bend, "0,io,0 4,out,0.8727 14,lin,0.8727");
        Anims.k(b.head.pitch, "0,io,0 4,out,-0.384 14,lin,-0.384");
        Anims.k(b.head.yaw, "0,io,0 4,out,0 14,lin,0");
        Anims.k(b.body.y, "0,io,0 4,out,-0.55 14,lin,-0.55");
    }

    static void a48(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 34;
        b.stopTick = 38;
        Anims.k(b.rightArm.pitch, "0,io,0 5,out,0.3491 9,lin,0.3491 11,exp,-1.6581 20,lin,-1.6581 34,io,0");
        Anims.k(b.rightArm.yaw, "0,io,0 5,out,0 9,lin,0 11,exp,-0.5236 20,lin,-0.5236 34,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 5,out,1.7453 9,lin,1.7453 11,exp,0 20,lin,0 34,io,0");
        Anims.k(b.rightArm.bend, "0,io,-0 5,out,-0.3491 9,lin,-0.3491 11,exp,-0 20,lin,-0 34,io,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 5,out,0.3491 9,lin,0.3491 11,exp,-1.6581 20,lin,-1.6581 34,io,0");
        Anims.k(b.leftArm.yaw, "0,io,0 5,out,0 9,lin,0 11,exp,0.5236 20,lin,0.5236 34,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 5,out,-1.7453 9,lin,-1.7453 11,exp,0 20,lin,0 34,io,0");
        Anims.k(b.leftArm.bend, "0,io,-0 5,out,-0.3491 9,lin,-0.3491 11,exp,-0 20,lin,-0 34,io,-0");
        Anims.k(b.rightLeg.pitch, "0,io,0 5,out,0.1745 9,lin,0.1745 11,exp,-0.7854 20,lin,-0.7854 34,io,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 5,out,0 9,lin,0 11,exp,0 20,lin,0 34,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 5,out,0.2443 9,lin,0.2443 11,exp,0.2094 20,lin,0.2094 34,io,0");
        Anims.k(b.rightLeg.bend, "0,io,0 5,out,0 9,lin,0 11,exp,0.9599 20,lin,0.9599 34,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 5,out,-0.3142 9,lin,-0.3142 11,exp,0.6109 20,lin,0.6109 34,io,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 5,out,0 9,lin,0 11,exp,0 20,lin,0 34,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 5,out,-0.2443 9,lin,-0.2443 11,exp,-0.2094 20,lin,-0.2094 34,io,0");
        Anims.k(b.leftLeg.bend, "0,io,0 5,out,0.3491 9,lin,0.3491 11,exp,0.3491 20,lin,0.3491 34,io,0");
        Anims.k(b.torso.pitch, "0,io,0 5,out,0 9,lin,0 11,exp,0 20,lin,0 34,io,0");
        Anims.k(b.torso.yaw, "0,io,0 5,out,0 9,lin,0 11,exp,0 20,lin,0 34,io,0");
        Anims.k(b.torso.roll, "0,io,0 5,out,0 9,lin,0 11,exp,0 20,lin,0 34,io,0");
        Anims.k(b.torso.bend, "0,io,0 5,out,-0.384 9,lin,-0.384 11,exp,0.5934 20,lin,0.5934 34,io,0");
        Anims.k(b.head.pitch, "0,io,0 5,out,-0.1745 9,lin,-0.1745 11,exp,-0.3491 20,lin,-0.3491 34,io,0");
        Anims.k(b.head.yaw, "0,io,0 5,out,0 9,lin,0 11,exp,0 20,lin,0 34,io,0");
        Anims.k(b.body.y, "0,io,0 5,out,-0.05 9,lin,-0.05 11,exp,-0.25 20,lin,-0.25 34,io,0");
    }

    static void a49(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 16;
        b.stopTick = 20;
        Anims.k(b.rightArm.pitch, "0,io,0 3,out,-0.6981 16,lin,-0.6981");
        Anims.k(b.rightArm.yaw, "0,io,0 3,out,-0.3491 16,lin,-0.3491");
        Anims.k(b.rightArm.roll, "0,io,0 3,out,0.6981 16,lin,0.6981");
        Anims.k(b.rightArm.bend, "0,io,-0 3,out,-1.6581 16,lin,-1.6581");
        Anims.k(b.leftArm.pitch, "0,io,0 3,out,-0.6981 16,lin,-0.6981");
        Anims.k(b.leftArm.yaw, "0,io,0 3,out,0.3491 16,lin,0.3491");
        Anims.k(b.leftArm.roll, "0,io,0 3,out,-0.6981 16,lin,-0.6981");
        Anims.k(b.leftArm.bend, "0,io,-0 3,out,-1.6581 16,lin,-1.6581");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,out,0 16,lin,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,out,0 16,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,out,0.2443 16,lin,0.2443");
        Anims.k(b.rightLeg.bend, "0,io,0 3,out,0 16,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,out,0 16,lin,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,out,0 16,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,out,-0.2443 16,lin,-0.2443");
        Anims.k(b.leftLeg.bend, "0,io,0 3,out,0 16,lin,0");
        Anims.k(b.torso.pitch, "0,io,0 3,out,0 16,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 3,out,0 16,lin,0");
        Anims.k(b.torso.roll, "0,io,0 3,out,0 16,lin,0");
        Anims.k(b.torso.bend, "0,io,0 3,out,-0.1396 16,lin,-0.1396");
        Anims.k(b.head.pitch, "0,io,0 3,out,-0.0873 16,lin,-0.0873");
        Anims.k(b.head.yaw, "0,io,0 3,out,0 16,lin,0");
        Anims.k(b.body.y, "0,io,0 3,out,-0.06 16,lin,-0.06");
    }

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
}
