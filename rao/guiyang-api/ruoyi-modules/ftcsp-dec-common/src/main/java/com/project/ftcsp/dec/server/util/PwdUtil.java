package com.project.ftcsp.dec.server.util;//package com.project.ftcsp.dec.server.util;
//
///***
// * @Author: ftcsp-001
// * @Date: 2024/10/14 19:54
// * @Description: TODO
// * @Version 1.0
// ***/
//
//import org.jasypt.util.text.BasicTextEncryptor;
//
//public class PwdUtil {
//
//    public static void main(String[] args) {
//        doHengqiTest();
//    }
//
//    private static void doHengqiTest() {
//        String db_host = "1.95.71.213:55263";
//        String db_name = "dec_bgd";
//        String db_username = "hh_dev";
//        String db_pwd = "Hh@231226";
//        show(db_host, db_name, db_username, db_pwd);
//
//    }
//
//    private static void doHuayiErp() {
//        String db_host = "192.168.88.15";
//        String db_name = "erp42_nbhy";
//        String db_username = "sa";
//        String db_pwd = "ABCabc123";
//        show(db_host, db_name, db_username, db_pwd);
//        //-Ddb_host=ENC(JMBdpG996JplUnoI7sonqDBS1I+DIl+Z) -Ddb_name=ENC(350ElImsyzUFJuF6uJyCz4Hv7PWX5qKw) -Ddb_username=ENC(/JRx51kLJYGbniwRE+ItYQ==) -Ddb_pwd=ENC(9uc8g44Ho4SvF56+voPGeMIw2l9YDEEx)
//    }
//
//    private static void doHuayi() {
//
//        String db_host = "122.224.50.189";
//        String db_name = "hrm";
//        String db_username = "sa";
//        String db_pwd = "Hu@Y1#MsSqL%O3tk";
//        show(db_host, db_name, db_username, db_pwd);
//        //-Ddb_host=ENC(JMBdpG996JplUnoI7sonqDBS1I+DIl+Z) -Ddb_name=ENC(350ElImsyzUFJuF6uJyCz4Hv7PWX5qKw) -Ddb_username=ENC(/JRx51kLJYGbniwRE+ItYQ==) -Ddb_pwd=ENC(9uc8g44Ho4SvF56+voPGeMIw2l9YDEEx)
//    }
//
//
//    private static void doCfym() {
//
//        String db_host = "8.136.230.79";
//        String db_name = "erp42_cfym";
//        String db_username = "sa";
//        String db_pwd = "Wm@PowerNet%100";
//        show(db_host, db_name, db_username, db_pwd);
//        //-Ddb_host=ENC(JMBdpG996JplUnoI7sonqDBS1I+DIl+Z) -Ddb_name=ENC(350ElImsyzUFJuF6uJyCz4Hv7PWX5qKw) -Ddb_username=ENC(/JRx51kLJYGbniwRE+ItYQ==) -Ddb_pwd=ENC(9uc8g44Ho4SvF56+voPGeMIw2l9YDEEx)
//    }
//
//    private static void show(String db_host, String db_name, String db_username, String db_pwd) {
//        BasicTextEncryptor textEncryptor = new BasicTextEncryptor();
//        //加密所需的salt(盐)
//        textEncryptor.setPassword("wizard");
//        //要加密的数据（数据库的用户名或密码）
//        db_host = textEncryptor.encrypt(db_host);
//        db_name = textEncryptor.encrypt(db_name);
//        db_username = textEncryptor.encrypt(db_username);
//        db_pwd = textEncryptor.encrypt(db_pwd);
//        System.out.println("加密之后的对象==========================用户配置文件中");
//        String host = "db_host=ENC(" + db_host + ")";
//        System.out.println(host);
//        String name = "db_name=ENC(" + db_name + ")";
//        System.out.println(name);
//        String user = "db_username=ENC(" + db_username + ")";
//        System.out.println(user);
//        String pwd = "db_pwd=ENC(" + db_pwd + ")";
//        System.out.println(pwd);
//        System.out.println("加密之后的对象==========================用户配置文件中 end");
//        System.out.println("启动项中================》》》》》》》》》》》》》》");
//        System.out.println("-D" + host + " -D" + name + " -D" + user + " -D" + pwd);
//
//    }
//}
