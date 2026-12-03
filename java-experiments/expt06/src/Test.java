import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;

// 测试入口：获取时间、调用业务、捕获异常和执行结束处理。
public class Test {
    public static void main(String[] args) {
        Attendance attendance = new Attendance();
        String name = "小明";

        try {
            if (args.length > 2) {
                throw new IllegalArgumentException("参数格式：时间 姓名，例如 08:30:00 小明");
            }
            LocalTime time = LocalTime.now(ZoneId.of("Asia/Shanghai"));
            if (args.length >= 1) {
                time = LocalTime.parse(args[0]);
            }
            if (args.length == 2) {
                name = args[1];
            }
            System.out.println("允许打卡：" + attendance.getStart()
                    + "～" + attendance.getEnd() + "（含端点）");
            System.out.println("本次时间：" + time);
            attendance.checkIn(name, time);
        } catch (DateTimeParseException e) {
            System.out.println("时间格式错误，请使用 08:30:00 这样的时间。");
        } catch (MyException e) {
            System.out.println("打卡异常：" + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("输入错误：" + e.getMessage());
        } finally {
            System.out.println("本次打卡处理结束。");
        }
    }
}
