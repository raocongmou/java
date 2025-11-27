package com.honghu.project.ftcsp.wechat.model.form;

public class GenerateQrCodeFo {
    /**
     * 过期时间
     */
    private int expire_seconds;

    /**
     * 二维码类型:QR_STR_SCENE
     */
    private String action_name;

    private ActionInfo action_info;

    /**
     * 创建一个临时二维码
     *
     * @param expire_seconds
     * @param sceneStr
     * @return
     */
    public static GenerateQrCodeFo createTempQrCode(int expire_seconds, String sceneStr) {
        GenerateQrCodeFo vo = new GenerateQrCodeFo();
        vo.setExpire_seconds(expire_seconds);
        vo.setAction_name("QR_STR_SCENE");
        ActionInfo info = new ActionInfo();
        ActionInfoScene scene = new ActionInfoScene();
        scene.setScene_str(sceneStr);
        info.setScene(scene);
        vo.setAction_info(info);
        return vo;
    }


    public int getExpire_seconds() {
        return expire_seconds;
    }

    public void setExpire_seconds(int expire_seconds) {
        this.expire_seconds = expire_seconds;
    }

    public String getAction_name() {
        return action_name;
    }

    public void setAction_name(String action_name) {
        this.action_name = action_name;
    }

    public ActionInfo getAction_info() {
        return action_info;
    }

    public void setAction_info(ActionInfo action_info) {
        this.action_info = action_info;
    }

    public static class ActionInfo {
        private ActionInfoScene scene;

        public ActionInfoScene getScene() {
            return scene;
        }

        public void setScene(ActionInfoScene scene) {
            this.scene = scene;
        }

        @Override
        public String toString() {
            return "ActionInfo{" +
                "scene=" + scene +
                '}';
        }
    }


    public static class ActionInfoScene {
        private String scene_str;

        public String getScene_str() {
            return scene_str;
        }

        public void setScene_str(String scene_str) {
            this.scene_str = scene_str;
        }

        @Override
        public String toString() {
            return "ActionInfoScene{" +
                "scene_str='" + scene_str + '\'' +
                '}';
        }

        public ActionInfoScene() {
        }
    }


}
