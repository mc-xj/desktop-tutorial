// 自定义运行时异常，表示打卡时间不在允许范围内。
public class MyException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public MyException(String message) {
        super(message);
    }
}
