package interfaceDemo03;

public class Test {
    public static void main(String[] args) {
        PingPongSporter pingPongSporter = new PingPongSporter("王楚钦", 24);
        System.out.println(pingPongSporter.getName() + "," + pingPongSporter.getAge());
        pingPongSporter.speakEnglish();
        pingPongSporter.study();
    }
}
