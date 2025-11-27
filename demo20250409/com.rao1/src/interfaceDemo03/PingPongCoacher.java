package interfaceDemo03;

public class PingPongCoacher extends Coacher implements English{
    public PingPongCoacher(String name, int age) {
        super(name, age);
    }

    public PingPongCoacher() {
    }

    @Override
    public void teach() {
        System.out.println("乒乓球教练在教乒乓球");
    }

    @Override
    public void speakEnglish() {
        System.out.println("乒乓球教练在说英语");
    }
}
